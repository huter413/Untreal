package com.watermod;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import com.watermod.particle.ModParticles;
import com.watermod.event.WaterEventHandler;

@Mod(WaterMod.MOD_ID)
public class WaterMod {
    public static final String MOD_ID = "watermod";

    public WaterMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModParticles.PARTICLE_TYPES.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);

        MinecraftForge.EVENT_BUS.register(new WaterEventHandler());
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Common setup
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        // Client setup - particle renderers
    }
}
