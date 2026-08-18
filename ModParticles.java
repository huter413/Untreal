package com.watermod.particle;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.watermod.WaterMod;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = 
        DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, WaterMod.MOD_ID);

    public static final RegistryObject<SimpleParticleType> WATER_SPLASH = 
        PARTICLE_TYPES.register("water_splash", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> WATER_SPLASH_GREY = 
        PARTICLE_TYPES.register("water_splash_grey", () -> new SimpleParticleType(true));

    public static final RegistryObject<SimpleParticleType> WAVE_SPRAY = 
        PARTICLE_TYPES.register("wave_spray", () -> new SimpleParticleType(true));
}
