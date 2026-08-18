package com.watermod.event;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import com.watermod.particle.ModParticles;

@Mod.EventBusSubscriber(modid = "watermod")
public class WaterEventHandler {

    // TEKNE FIRLATMA - Yüksek dalgalardan tekneyi fırlat
    @SubscribeEvent
    public void onBoatMount(EntityMountEvent event) {
        Entity entity = event.getEntityBeingMounted();
        if (entity instanceof Boat boat) {
            Level level = boat.level();
            if (level.isClientSide) return;

            // Tekne su üzerindeyse dalga efekti
            if (boat.isInWater()) {
                double y = boat.getY();
                BlockPos pos = boat.blockPosition();

                // Yüksek dalga simülasyonu - tekneyi yukarı fırlat
                if (level.random.nextFloat() < 0.3f) {
                    boat.setDeltaMovement(
                        boat.getDeltaMovement().x,
                        0.8 + level.random.nextDouble() * 0.5,
                        boat.getDeltaMovement().z
                    );

                    // Beyaz sıçrama partikülleri
                    ((ServerLevel) level).sendParticles(
                        ModParticles.WATER_SPLASH.get(),
                        pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                        20, 0.5, 0.3, 0.5, 0.1
                    );
                }
            }
        }
    }

    // TNT PATLAMASI - Kuyuda patlayınca su çıksın
    @SubscribeEvent
    public void onExplosion(ExplosionEvent.Detonate event) {
        Level level = event.getLevel();
        if (level.isClientSide) return;

        BlockPos center = new BlockPos(
            (int) event.getExplosion().getPosition().x,
            (int) event.getExplosion().getPosition().y,
            (int) event.getExplosion().getPosition().z
        );

        // Kuyu kontrolü - etrafı bloklarla çevrili mi
        boolean isPit = true;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (dx == 0 && dz == 0) continue;
                BlockState state = level.getBlockState(center.offset(dx, -1, dz));
                if (state.isAir()) {
                    isPit = false;
                    break;
                }
            }
        }

        if (isPit) {
            // Su doldur
            for (int dx = -3; dx <= 3; dx++) {
                for (int dy = -2; dy <= 3; dy++) {
                    for (int dz = -3; dz <= 3; dz++) {
                        BlockPos target = center.offset(dx, dy, dz);
                        BlockState current = level.getBlockState(target);
                        if (current.isAir() || current.getFluidState().isEmpty()) {
                            if (level.random.nextFloat() < 0.7f) {
                                level.setBlock(target, Blocks.WATER.defaultBlockState(), 3);
                            }
                        }
                    }
                }
            }

            // Islanma efekti - etraftaki bloklar ıslansın
            for (int dx = -4; dx <= 4; dx++) {
                for (int dy = -2; dy <= 4; dy++) {
                    for (int dz = -4; dz <= 4; dz++) {
                        BlockPos wetPos = center.offset(dx, dy, dz);
                        BlockState wetState = level.getBlockState(wetPos);
                        // TODO: Blok ıslanma mantığı
                    }
                }
            }

            // Su partikülleri
            ((ServerLevel) level).sendParticles(
                ParticleTypes.SPLASH,
                center.getX() + 0.5, center.getY() + 1, center.getZ() + 0.5,
                100, 2.0, 1.0, 2.0, 0.5
            );
        }
    }

    // TODO: Su aktarınca blok/item ıslanma
    // TODO: Dalga yükselme/düşme döngüsü
    // TODO: Gri su versiyonu desteği
}
