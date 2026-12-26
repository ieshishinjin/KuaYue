package cn.kycraft.kuayue.compat.mc.component;

import cn.kycraft.lattice.compat.component.DataComponentType;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.function.Consumer;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code CustomData} item component.
 *
 * <p>The 1.20.1 port maps custom data directly onto the item stack's NBT tag.</p>
 */
public final class CustomData {
    /** Empty custom data instance. */
    public static final CustomData EMPTY = new CustomData(new CompoundTag());

    private final CompoundTag tag;

    private CustomData(CompoundTag tag) {
        this.tag = tag;
    }

    /** Wraps a tag (copied). */
    public static CustomData of(CompoundTag tag) {
        return new CustomData(tag == null ? new CompoundTag() : tag.copy());
    }

    /** Returns the raw wrapped tag; callers must not mutate it without updating the stack. */
    public CompoundTag getUnsafe() {
        return tag;
    }

    /** Returns a copy of the wrapped tag. */
    public CompoundTag copyTag() {
        return tag.copy();
    }

    /**
     * Updates the custom data tag on a stack.
     *
     * @param type component type (only {@code CUSTOM_DATA} is meaningful in the port)
     * @param stack target stack
     * @param updater mutation applied to a copy that is written back to the stack
     */
    public static void update(DataComponentType<?> type, ItemStack stack, Consumer<CompoundTag> updater) {
        CompoundTag current = stack.getTag() == null ? new CompoundTag() : stack.getTag().copy();
        updater.accept(current);
        stack.setTag(current);
    }
}
