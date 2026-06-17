package me.dumb12344.bedrockbreaking;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

@Mod(Bedrockbreaking.MODID)
public class Bedrockbreaking {
    public static final String MODID = "bedrockbreaking";

    public Bedrockbreaking() {
        MinecraftForge.EVENT_BUS.register(this);
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
