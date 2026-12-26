package cn.kycraft.kuayue.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Forge 1.20.1 bridge for the 1.21 {@code BlockState#useWithoutItem} helper. */
public final class BlockCompat {
    private BlockCompat() {}

    public static InteractionResult useWithoutItem(BlockState state, Level level, Player player, BlockHitResult hit) {
        return state.getBlock().use(state, level, hit.getBlockPos(), player, InteractionHand.MAIN_HAND, hit);
    }

    public static InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return state.getBlock().use(state, level, pos, player, InteractionHand.MAIN_HAND, hit);
    }
}
