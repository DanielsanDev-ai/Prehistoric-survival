package com.prehistoricsurvival.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.prehistoricsurvival.entity.CarcassEntity;
import com.prehistoricsurvival.entity.PrehistoricEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

/**
 * Dibuja el cuerpo de la presa abatida: crea un modelo "falso" de la criatura muerta (su tipo, edad, sexo, color y alfa)
 * con el contador de muerte al maximo, de modo que el renderizador de vanilla la tiende en el suelo con el tono rojizo.
 * Los primeros 20 ticks no se dibuja: ahi la presa real aun hace su propia animacion de caida (sin duplicados).
 * Mientras el depredador come, el cuerpo se encoge progresivamente.
 */
public class CarcassRenderer extends EntityRenderer<CarcassEntity> {
    public CarcassRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.shadowRadius = 0.0f;
    }

    @Override
    public ResourceLocation getTextureLocation(CarcassEntity entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }

    @Override
    public void render(CarcassEntity carcass, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        if (carcass.tickCount < 20) return;
        LivingEntity dummy = displayFor(carcass);
        if (dummy == null) return;

        dummy.setPos(carcass.getX(), carcass.getY(), carcass.getZ());
        dummy.xOld = dummy.xo = carcass.getX();
        dummy.yOld = dummy.yo = carcass.getY();
        dummy.zOld = dummy.zo = carcass.getZ();
        dummy.tickCount = carcass.tickCount;
        dummy.deathTime = 20;
        dummy.hurtTime = 0;

        float scale = 1.0f - 0.7f * carcass.getEaten();
        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);
        Minecraft.getInstance().getEntityRenderDispatcher()
                .render(dummy, 0.0, 0.0, 0.0, 0.0f, partialTick, poseStack, buffer, packedLight);
        poseStack.popPose();
    }

    private static LivingEntity displayFor(CarcassEntity c) {
        String key = c.getVictimType() + "|" + c.isVictimBaby() + c.isVictimFemale() + c.isVictimAlpha()
                + c.getVictimStage() + c.getVictimVariant();
        if (c.displayEntity != null && key.equals(c.displayKey)) return c.displayEntity;

        Level level = Minecraft.getInstance().level;
        if (level == null) return null;
        EntityType<?> type = EntityType.byString(c.getVictimType()).orElse(null);
        if (type == null) return null;
        Entity created = type.create(level);
        if (!(created instanceof LivingEntity living)) return null;

        float yaw = c.getVictimYaw();
        living.setYRot(yaw);
        living.yRotO = yaw;
        living.yBodyRot = yaw;
        living.yBodyRotO = yaw;
        living.yHeadRot = yaw;
        living.yHeadRotO = yaw;
        if (living instanceof PrehistoricEntity dino) {
            dino.hideNameTag = true;
            dino.setFemale(c.isVictimFemale());
            dino.setVariant(c.getVictimVariant());
            dino.previewStage(c.getVictimStage(), c.isVictimAlpha());
        } else if (living instanceof Mob mob) {
            mob.setBaby(c.isVictimBaby());
        }
        c.displayEntity = living;
        c.displayKey = key;
        return living;
    }
}
