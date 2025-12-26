package com.chickenboom;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

@Mod(ChickenExplosionMod.MOD_ID)
public class ChickenExplosionMod {
    public static final String MOD_ID = "chickenexplosion";
    
    public static Item EXPLOSIVE_DIAMOND;
    
    public ChickenExplosionMod() {
        System.out.println("[ChickenExplosionMod] Mod constructor called");
    }
    
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEvents {
        
        @SubscribeEvent
        public static void onRegisterItems(RegisterEvent event) {
            event.register(ForgeRegistries.Keys.ITEMS, helper -> {
                System.out.println("[ChickenExplosionMod] Registering explosive_diamond");
                EXPLOSIVE_DIAMOND = new ExplosiveDiamondItem(new Item.Properties());
                helper.register("explosive_diamond", EXPLOSIVE_DIAMOND);
                System.out.println("[ChickenExplosionMod] Item registered successfully");
            });
        }
        
        @SubscribeEvent
        public static void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
            System.out.println("[ChickenExplosionMod] BuildCreativeModeTabContentsEvent fired");
            // Add to all tabs
            if (EXPLOSIVE_DIAMOND != null) {
                event.getEntries().put(
                    new ItemStack(EXPLOSIVE_DIAMOND),
                    net.minecraft.world.item.CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
                );
                System.out.println("[ChickenExplosionMod] Added Explosive Diamond to tab");
            }
        }
    }
}
