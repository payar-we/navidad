package com.navidad;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.projectile.AbstractArrow;
import org.joml.Vector3f;

/**
 * Las flechas que dispara un esqueleto son "navideñas": dejan una estela roja y verde
 * y, si te pegan (o las bloqueas), la pantalla tiembla un poco.
 */
public final class XmasArrows {
    private static final String TAG = "navidad_xmas";
    private static final List<AbstractArrow> EN_VUELO = new ArrayList<>();
    private static final DustParticleOptions ROJO = new DustParticleOptions(new Vector3f(0.9f, 0.1f, 0.15f), 0.8f);
    private static final DustParticleOptions VERDE = new DustParticleOptions(new Vector3f(0.1f, 0.8f, 0.2f), 0.8f);

    public static void init() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity instanceof AbstractArrow arrow) {
                if (arrow.getOwner() instanceof Skeleton) {
                    arrow.addTag(TAG);
                }
                if (arrow.getTags().contains(TAG)) {
                    EN_VUELO.add(arrow);
                }
            }
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Iterator<AbstractArrow> it = EN_VUELO.iterator();
            while (it.hasNext()) {
                AbstractArrow flecha = it.next();
                if (flecha.isRemoved()) {
                    it.remove();
                    continue;
                }
                if (flecha.level() instanceof ServerLevel nivel && flecha.getDeltaMovement().lengthSqr() > 0.01) {
                    nivel.sendParticles((flecha.tickCount % 2 == 0) ? ROJO : VERDE,
                            flecha.getX(), flecha.getY(), flecha.getZ(), 1, 0.04, 0.04, 0.04, 0.0);
                }
            }
        });

        ServerLivingEntityEvents.AFTER_DAMAGE.register((entity, source, baseDamageTaken, damageTaken, blocked) -> {
            if (entity instanceof ServerPlayer jugador
                    && source.getDirectEntity() instanceof AbstractArrow flecha
                    && flecha.getTags().contains(TAG)) {
                ServerPlayNetworking.send(jugador, new ShakePayload(blocked ? 6 : 10, blocked ? 0.8f : 1.4f));
            }
        });
    }

    private XmasArrows() {
    }
}
