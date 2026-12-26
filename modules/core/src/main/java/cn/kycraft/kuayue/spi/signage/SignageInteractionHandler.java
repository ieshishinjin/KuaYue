package cn.kycraft.kuayue.spi.signage;

import net.minecraft.world.InteractionResult;

/**
 * Signage modules register this in {@code core} to handle tools and open editors
 * for any {@link SignageHost}.
 */
public interface SignageInteractionHandler {

    InteractionResult handleUse(SignageUseContext context);
}
