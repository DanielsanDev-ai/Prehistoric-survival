package com.prehistoricsurvival.entity;

import javax.annotation.Nullable;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkHooks;

/**
 * Cuerpo visible de una presa abatida por un depredador. Guarda de que criatura era (tipo, edad, sexo, variante, alfa)
 * para que el cliente dibuje su modelo REAL tendido en el suelo, con la postura y el tono rojizo de la muerte.
 * Mientras el depredador come, el cuerpo se va consumiendo ("eaten" de 0 a 1) y desaparece al terminar.
 * Si nadie lo come, se desvanece solo pasados 5 minutos.
 */
public class CarcassEntity extends Entity {
    private static final EntityDataAccessor<String> DATA_TYPE =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Boolean> DATA_BABY =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_FEMALE =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_ALPHA =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_STAGE =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_VARIANT =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DATA_YAW =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Float> DATA_EATEN =
            SynchedEntityData.defineId(CarcassEntity.class, EntityDataSerializers.FLOAT);

    private static final int LIFETIME_TICKS = 6000;

    /** Modelo falso que usa el cliente para dibujar el cuerpo (se crea en el renderizador; nunca se guarda). */
    @Nullable public LivingEntity displayEntity;
    public String displayKey = "";

    public CarcassEntity(EntityType<? extends CarcassEntity> type, Level level) {
        super(type, level);
        this.noPhysics = true;
        setNoGravity(true);
    }

    /** Copia lo necesario de la presa para poder dibujarla despues. */
    public void setVictim(LivingEntity victim) {
        this.entityData.set(DATA_TYPE, EntityType.getKey(victim.getType()).toString());
        this.entityData.set(DATA_BABY, victim.isBaby());
        this.entityData.set(DATA_YAW, victim.yBodyRot);
        if (victim instanceof PrehistoricEntity dino) {
            this.entityData.set(DATA_FEMALE, dino.isFemale());
            this.entityData.set(DATA_ALPHA, dino.isAlpha());
            this.entityData.set(DATA_STAGE, dino.getStage().ordinal());
            this.entityData.set(DATA_VARIANT, dino.getVariant());
        }
    }

    public String getVictimType() { return this.entityData.get(DATA_TYPE); }
    public boolean isVictimBaby() { return this.entityData.get(DATA_BABY); }
    public boolean isVictimFemale() { return this.entityData.get(DATA_FEMALE); }
    public boolean isVictimAlpha() { return this.entityData.get(DATA_ALPHA); }
    public GrowthStage getVictimStage() {
        GrowthStage[] all = GrowthStage.values();
        return all[Mth.clamp(this.entityData.get(DATA_STAGE), 0, all.length - 1)];
    }
    public int getVictimVariant() { return this.entityData.get(DATA_VARIANT); }
    public float getVictimYaw() { return this.entityData.get(DATA_YAW); }
    public float getEaten() { return this.entityData.get(DATA_EATEN); }

    /** Fraccion ya comida (0 = entera, 1 = nada). El depredador la actualiza mientras come. */
    public void setEaten(float eaten) {
        this.entityData.set(DATA_EATEN, Mth.clamp(eaten, 0.0f, 1.0f));
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount > LIFETIME_TICKS) discard();
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(DATA_TYPE, "minecraft:pig");
        this.entityData.define(DATA_BABY, false);
        this.entityData.define(DATA_FEMALE, false);
        this.entityData.define(DATA_ALPHA, false);
        this.entityData.define(DATA_STAGE, GrowthStage.ADULT.ordinal());
        this.entityData.define(DATA_VARIANT, 0);
        this.entityData.define(DATA_YAW, 0.0f);
        this.entityData.define(DATA_EATEN, 0.0f);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("Type")) this.entityData.set(DATA_TYPE, tag.getString("Type"));
        this.entityData.set(DATA_BABY, tag.getBoolean("Baby"));
        this.entityData.set(DATA_FEMALE, tag.getBoolean("Female"));
        this.entityData.set(DATA_ALPHA, tag.getBoolean("Alpha"));
        this.entityData.set(DATA_STAGE, tag.getInt("Stage"));
        this.entityData.set(DATA_VARIANT, tag.getInt("Variant"));
        this.entityData.set(DATA_YAW, tag.getFloat("Yaw"));
        this.entityData.set(DATA_EATEN, tag.getFloat("Eaten"));
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putString("Type", getVictimType());
        tag.putBoolean("Baby", isVictimBaby());
        tag.putBoolean("Female", isVictimFemale());
        tag.putBoolean("Alpha", isVictimAlpha());
        tag.putInt("Stage", this.entityData.get(DATA_STAGE));
        tag.putInt("Variant", getVictimVariant());
        tag.putFloat("Yaw", getVictimYaw());
        tag.putFloat("Eaten", getEaten());
    }

    @Override
    public Packet<ClientGamePacketListener> getAddEntityPacket() {
        return NetworkHooks.getEntitySpawningPacket(this);
    }
}
