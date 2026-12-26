package net.minecraft.core.component;

import cn.kycraft.lattice.compat.component.DataComponentType;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code DataComponents} holder.
 *
 * <p>The 1.20.1 port stores these values in item stack NBT through helper methods rather than
 * item data components; the constants keep the 1.21 call sites compiling.</p>
 */
public final class DataComponents {
    public static final DataComponentType<?> CUSTOM_DATA = DataComponentType.builder().build();
    public static final DataComponentType<?> CUSTOM_NAME = DataComponentType.builder().build();
    public static final DataComponentType<?> FOOD = DataComponentType.builder().build();
    public static final DataComponentType<?> WRITABLE_BOOK_CONTENT = DataComponentType.builder().build();
    public static final DataComponentType<?> WRITTEN_BOOK_CONTENT = DataComponentType.builder().build();

    private DataComponents() {}
}
