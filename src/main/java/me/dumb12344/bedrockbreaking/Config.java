package me.dumb12344.bedrockbreaking;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = Bedrockbreaking.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    private static final ForgeConfigSpec.IntValue DESTROY_TIME = BUILDER.comment("New destroy time for bedrock\n-1 for unbreakable, 50 for obsidian").defineInRange("destroyTime", 100, -2, Integer.MAX_VALUE);
    private static final ForgeConfigSpec.IntValue EXPLOSION_RESISTANCE = BUILDER.comment("New explosion resistance for bedrock\n3600000 for the old value, 1200 for obsidian").defineInRange("explosionResistance", 1200, -1, Integer.MAX_VALUE);

    static final ForgeConfigSpec SPEC = BUILDER.build();
    public static int destroyTime;
    public static int explosionResistance;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        destroyTime = DESTROY_TIME.get();
        explosionResistance = EXPLOSION_RESISTANCE.get();
    }
}
