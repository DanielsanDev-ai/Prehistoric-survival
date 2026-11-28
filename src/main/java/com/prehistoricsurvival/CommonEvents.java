package com.prehistoricsurvival;

import java.util.List;
import java.util.UUID;

import com.prehistoricsurvival.entity.EntityAction;
import com.prehistoricsurvival.entity.PrehistoricEntity;
import com.prehistoricsurvival.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Eventos de juego que conectan a las criaturas con el resto del mundo. */
@Mod.EventBusSubscriber(modid = PrehistoricSurvival.MOD_ID)
public final class CommonEvents {

    /**
     * Cuando un carnivoro del mod abate una presa, conserva el botin, crea un cuerpo visible
     * con el tipo original y va a alimentarse; despues deja restos (ver EatCarcassGoal).
     */
    @SubscribeEvent
    public static void onLivingDrops(LivingDropsEvent event) {
        LivingEntity dead = event.getEntity();
        if (dead.level().isClientSide || dead instanceof Player
                || dead.getPersistentData().getBoolean("psCarcass")) return;
        if (!(event.getSource().getEntity() instanceof PrehistoricEntity hunter)
                || !hunter.isCarnivore() || hunter.hasCarcass()) return;

        // Se conserva una copia REAL de la entidad muerta. Asi el renderizador original
        // muestra su modelo/textura, en vez de representar la presa con una posicion vacia.
        Entity copy = createVisibleCarcass(dead);
        if (!(copy instanceof LivingEntity corpse)) return;
        if (!dead.level().addFreshEntity(copy)) return;

        List<ItemStack> stacks = event.getDrops().stream().map(ItemEntity::getItem).map(ItemStack::copy).toList();
        hunter.setCarcass(dead.position(), (int) Mth.clamp(dead.getMaxHealth() * 3.0f, 10.0f, 80.0f),
                stacks, corpse.getUUID());
        // Libera el objetivo muerto para que el objetivo de alimentacion pueda arrancar
        // en el siguiente ciclo de IA, sin que la presa anterior bloquee el comportamiento.
        hunter.setTarget(null);
        hunter.setAggressive(false);
        hunter.getNavigation().stop();
        event.setCanceled(true);
    }

    /** Crea un clon visual inmovil de la victima; la entidad original conserva su animacion de muerte. */
    private static Entity createVisibleCarcass(LivingEntity dead) {
        Entity copy;
        try {
            copy = dead.getType().create(dead.level());
            if (!(copy instanceof LivingEntity corpse)) return null;

            CompoundTag snapshot = dead.saveWithoutId(new CompoundTag());
            snapshot.remove("UUID");
            snapshot.remove("UUIDMost");
            snapshot.remove("UUIDLeast");
            snapshot.remove("Passengers");
            snapshot.remove("Leash");
            // El cuerpo nuevo no hereda una presa que la criatura original estuviera comiendo.
            snapshot.remove("Carcass");
            // El clon no debe heredar la animacion/temporizador de muerte del original.
            snapshot.remove("DeathTime");
            snapshot.remove("HurtTime");
            corpse.load(snapshot);
            corpse.setUUID(UUID.randomUUID());
            corpse.setPos(dead.getX(), dead.getY(), dead.getZ());
            corpse.setYRot(dead.getYRot());
            corpse.setYBodyRot(dead.yBodyRot);
            corpse.yBodyRotO = dead.yBodyRot;
            corpse.setYHeadRot(dead.yHeadRot);
            corpse.yHeadRotO = dead.yHeadRot;
            corpse.setXRot(0.0f);
            corpse.setDeltaMovement(Vec3.ZERO);
            corpse.setHealth(Math.max(1.0f, corpse.getMaxHealth()));
            corpse.setNoGravity(true);
            corpse.setInvulnerable(true);
            corpse.setInvisible(true); // espera a que termine la animacion de muerte del cuerpo original
            if (corpse instanceof PrehistoricEntity prehistoric) {
                prehistoric.setAction(EntityAction.SLEEPING);
            } else {
                corpse.setPose(net.minecraft.world.entity.Pose.STANDING);
            }
            corpse.setCustomName(Component.literal("ps:carcass"));
            corpse.setCustomNameVisible(false);
            corpse.getPersistentData().putBoolean("psCarcass", true);
            corpse.getPersistentData().putInt("psCarcassAge", 0);
            corpse.getPersistentData().putInt("psCarcassDelay", 20);
            if (corpse instanceof Mob mob) {
                mob.setNoAi(true);
                mob.setPersistenceRequired();
            }
            return corpse;
        } catch (RuntimeException exception) {
            // Algunas entidades de otros mods no permiten reconstruirse desde NBT.
            // En ese caso se mantienen sus drops normales en vez de perderlos.
            return null;
        }
    }

    /** Mantiene el cuerpo quieto y elimina los restos despues de 60 segundos. */
    @SubscribeEvent
    public static void onCarcassTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide || !entity.getPersistentData().getBoolean("psCarcass")) return;
        entity.setNoGravity(true);
        entity.setDeltaMovement(Vec3.ZERO);
        if (entity instanceof PrehistoricEntity prehistoric) {
            prehistoric.setAction(EntityAction.SLEEPING);
        } else {
            entity.setPose(net.minecraft.world.entity.Pose.STANDING);
        }
        if (entity instanceof Mob mob) mob.setNoAi(true);
        CompoundTag data = entity.getPersistentData();
        int delay = data.getInt("psCarcassDelay");
        if (delay > 0) {
            delay--;
            data.putInt("psCarcassDelay", delay);
            if (delay == 0) entity.setInvisible(false);
        }
        int age = data.getInt("psCarcassAge") + 1;
        data.putInt("psCarcassAge", age);
        if (age >= 1200) entity.discard();
    }

    /** Los combates hacen ruido: las criaturas curiosas (T. rex) cercanas acuden a investigar. */
    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        LivingEntity hurt = event.getEntity();
        if (hurt.level().isClientSide) return;
        for (PrehistoricEntity listener : hurt.level().getEntitiesOfClass(PrehistoricEntity.class,
                hurt.getBoundingBox().inflate(48.0, 16.0, 48.0),
                e -> e != hurt && e.investigatesNoise())) {
            listener.hearNoise(hurt.position());
        }
    }

    /**
     * Cada jugador recibe el libro-guia UNA vez, la primera vez que entra a un mundo con el mod
     * (mundo nuevo o ya existente). La marca se guarda en los datos persistentes del jugador,
     * asi que no se repite aunque muera o cambie de sesion.
     */
    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        Player player = event.getEntity();
        if (player.level().isClientSide) return;
        CompoundTag persisted = player.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
        if (persisted.getBoolean("psGuideGiven")) return;
        persisted.putBoolean("psGuideGiven", true);
        player.getPersistentData().put(Player.PERSISTED_NBT_TAG, persisted);

        ItemStack book = new ItemStack(ModItems.EXPLORER_GUIDE.get());
        if (!player.getInventory().add(book)) player.drop(book, false);
        player.displayClientMessage(Component.translatable("prehistoricsurvival.guide.received"), false);
    }

    private CommonEvents() {}
}
