package com.prehistoricsurvival.entity;

import com.prehistoricsurvival.entity.ai.FollowParentGoal;
import com.prehistoricsurvival.entity.ai.GrazeGoal;
import com.prehistoricsurvival.entity.ai.LayEggGoal;
import com.prehistoricsurvival.entity.ai.IntruderWarningGoal;
import com.prehistoricsurvival.entity.ai.MateGoal;
import com.prehistoricsurvival.entity.ai.SleepAtNightGoal;
import com.prehistoricsurvival.entity.ai.StayNearHerdGoal;
import com.prehistoricsurvival.entity.ai.StayNearNestGoal;
import com.prehistoricsurvival.registry.ModSounds;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.OwnerHurtTargetGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import javax.annotation.Nullable;

/**
 * Triceratops: gran herbivoro cuadrupedo. Vive en grupos, pasta y solo embiste
 * cuando debe defenderse a si mismo, a su familia o a su propietario.
 */
public class TriceratopsEntity extends PrehistoricEntity {
    public static final SpeciesData DATA = new SpeciesData(
            110.0,    // vida base
            13.0,     // dano de embestida
            0.22,     // velocidad base
            16000,    // bebe
            28000,    // juvenil
            10,       // comidas para domesticar
            35,       // hambre por comida
            90,       // 1 de cada 90 es alfa
            1.8,
            1.22f,
            0.94f,
            22.0,     // radio de alarma del grupo
            7000,     // gestacion
            15000,    // incubacion
            30000,    // descanso reproductivo
            false,    // herbivoro
            8.0,      // radio territorial de advertencia
            1400,     // da tiempo a retirarse o completar la domesticacion si se alimenta con calma
            1.65f,    // escala visual: herbivoro grande, menor que el T. rex
            0.48f
    );

    private static final Ingredient TEMPT_ITEMS = Ingredient.of(
            Items.WHEAT, Items.CARROT, Items.APPLE, Items.BEETROOT, Items.MELON_SLICE);

    public TriceratopsEntity(EntityType<? extends TriceratopsEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, DATA.baseHealth())
                .add(Attributes.MOVEMENT_SPEED, DATA.baseSpeed())
                .add(Attributes.ATTACK_DAMAGE, DATA.baseDamage())
                .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override public SpeciesData species() { return DATA; }
    @Override protected int variantCount() { return 3; }

    @Override
    protected boolean isTamingFood(ItemStack stack) {
        return stack.is(Items.WHEAT) || stack.is(Items.CARROT) || stack.is(Items.APPLE)
                || stack.is(Items.BEETROOT) || stack.is(Items.MELON_SLICE);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new SitWhenOrderedToGoal(this));
        goalSelector.addGoal(2, new LayEggGoal(this));
        goalSelector.addGoal(3, new SleepAtNightGoal(this));
        goalSelector.addGoal(4, new IntruderWarningGoal(this));
        goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.0, 8.0f, 3.0f, false));
        goalSelector.addGoal(6, new TemptGoal(this, 1.0, TEMPT_ITEMS, false));
        goalSelector.addGoal(7, new GrazeGoal(this));
        goalSelector.addGoal(8, new FollowParentGoal(this, 1.0));
        goalSelector.addGoal(9, new StayNearNestGoal(this));
        goalSelector.addGoal(10, new MateGoal(this));
        goalSelector.addGoal(11, new StayNearHerdGoal(this, 0.9, 11.0));
        goalSelector.addGoal(12, new WaterAvoidingRandomStrollGoal(this, 0.75));
        goalSelector.addGoal(13, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(14, new RandomLookAroundGoal(this));

        // No caza: solo responde a quien lo ataca o amenaza a su dueño.
        targetSelector.addGoal(1, new OwnerHurtByTargetGoal(this));
        targetSelector.addGoal(2, new OwnerHurtTargetGoal(this));
        targetSelector.addGoal(3, new HurtByTargetGoal(this).setAlertOthers());
    }

    @Override
    protected void onAttacked(LivingEntity attacker) {
        super.onAttacked(attacker);
        if (!isTame() && attacker != null && attacker.isAlive()) {
            setTarget(attacker);
        }
    }

    @Override
    public boolean doHurtTarget(Entity target) {
        playSound(isAlpha() ? ModSounds.TRIC_ATTACK_ALPHA.get() : ModSounds.TRIC_ATTACK.get(),
                1.0f, 0.94f + getRandom().nextFloat() * 0.12f);
        return super.doHurtTarget(target);
    }

    @Override
    public void playWarnSound() {
        playSound(isAlpha() ? ModSounds.TRIC_WARN_ALPHA.get() : ModSounds.TRIC_WARN.get(),
                isAlpha() ? 1.35f : 1.15f, isAlpha() ? 0.82f : 0.98f);
    }

    @Nullable
    @Override
    protected SoundEvent getStepSoundEvent() {
        return ModSounds.TRIC_STEP.get();
    }

    @Override
    protected SoundEvent getAmbientSound() {
        if (isBaby()) return ModSounds.TRIC_CHICK.get();
        return isAlpha() ? ModSounds.TRIC_AMBIENT_ALPHA.get() : ModSounds.TRIC_AMBIENT.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return isAlpha() ? ModSounds.TRIC_HURT_ALPHA.get() : ModSounds.TRIC_HURT.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return isAlpha() ? ModSounds.TRIC_DEATH_ALPHA.get() : ModSounds.TRIC_DEATH.get();
    }
}
