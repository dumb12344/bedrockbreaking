package me.dumb12344.bedrockbreaking.mixin;

import me.dumb12344.bedrockbreaking.Config;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Blocks.class)
public class BlocksMixin {
    @ModifyArg(
            method = "<clinit>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;strength(FF)Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;",
                    ordinal = 18
            ),
            index = 0
    )
    private static float destroyTime(float p_60914_) {return Config.destroyTime;}

    @ModifyArg(
            method = "<clinit>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;strength(FF)Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;",
                    ordinal = 18
            ),
            index = 1
    )
    private static float explosionResistance(float p_60915_) {return Config.explosionResistance;}

    @Redirect(
            method = "<clinit>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;noLootTable()Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;",
                    ordinal = 1
            )
    )
    private static BlockBehaviour.Properties drops(BlockBehaviour.Properties properties) {return properties.requiresCorrectToolForDrops();}
}
