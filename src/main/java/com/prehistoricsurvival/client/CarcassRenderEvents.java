package com.prehistoricsurvival.client;

import com.mojang.math.Axis;
import com.prehistoricsurvival.PrehistoricSurvival;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Hace que el clon visible de una presa repose de costado sobre el suelo. */
@Mod.EventBusSubscriber(modid = PrehistoricSurvival.MOD_ID, value = Dist.CLIENT,
        bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CarcassRenderEvents {
    private static final String CARCASS_MARKER = "ps:carcass";

    @SubscribeEvent
    public static void onRenderCarcass(RenderLivingEvent.Pre<?, ?> event) {
        LivingEntity entity = event.getEntity();
        if (entity.getCustomName() == null || !CARCASS_MARKER.equals(entity.getCustomName().getString())) return;

        // Este evento se dispara antes de la rotacion normal del renderer. Aplicamos la
        // conjugacion por el yaw interpolado para que el giro quede alineado con el eje
        // longitudinal del modelo, sin importar hacia donde miraba la presa.
        float bodyYaw = Mth.rotLerp(event.getPartialTick(), entity.yBodyRotO, entity.yBodyRot);
        float yaw = 180.0f - bodyYaw;
        // El cuerpo queda apoyado en el suelo: tras el giro, su altura es el ancho original.
        float pivot = Math.max(0.15f, entity.getBbWidth() * 0.5f);
        event.getPoseStack().translate(0.0, pivot, 0.0);
        event.getPoseStack().mulPose(Axis.YP.rotationDegrees(yaw));
        event.getPoseStack().mulPose(Axis.ZP.rotationDegrees(90.0f));
        event.getPoseStack().mulPose(Axis.YP.rotationDegrees(-yaw));
        event.getPoseStack().translate(0.0, -pivot, 0.0);
    }

    private CarcassRenderEvents() {}
}
