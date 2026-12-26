package cn.kycraft.kuayue.compat.mc.component;

import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code ItemContainerContents} item component.
 *
 * <p>Stores a bounded list of non-empty item stacks and serializes them as NBT compounds.</p>
 */
public final class ItemContainerContents {
    /** Maximum number of stored stacks (one player inventory row without hotbar). */
    public static final int MAX_SLOTS = 27;
    /** Empty container. */
    public static final ItemContainerContents EMPTY = new ItemContainerContents(List.of());

    private static final Codec<ItemContainerContents> RAW_CODEC =
            CompoundTag.CODEC.listOf().xmap(ItemContainerContents::fromCompoundTags,
                    ItemContainerContents::toCompoundTags);

    /** Codec for container contents. */
    public static final Codec<ItemContainerContents> CODEC = new Codec<>() {
        @Override
        public <T> DataResult<Pair<ItemContainerContents, T>> decode(DynamicOps<T> ops, T input) {
            return RAW_CODEC.decode(ops, input);
        }

        @Override
        public <T> DataResult<T> encode(ItemContainerContents value, DynamicOps<T> ops, T prefix) {
            return RAW_CODEC.encode(value, ops, prefix);
        }
    };

    private final List<ItemStack> items;

    private ItemContainerContents(List<ItemStack> items) {
        this.items = List.copyOf(items);
    }

    /** Copies non-empty stacks from {@code stacks}, up to {@link #MAX_SLOTS}. */
    public static ItemContainerContents fromItems(List<ItemStack> stacks) {
        List<ItemStack> out = new ArrayList<>(Math.min(MAX_SLOTS, stacks.size()));
        for (ItemStack stack : stacks) {
            if (stack == null || stack.isEmpty()) continue;
            out.add(stack.copyWithCount(1));
            if (out.size() >= MAX_SLOTS) break;
        }
        return out.isEmpty() ? EMPTY : new ItemContainerContents(out);
    }

    /** Returns the number of stored stacks. */
    public int getSlots() {
        return items.size();
    }

    /** Returns the stack at the given index. */
    public ItemStack getStackInSlot(int index) {
        return items.get(index);
    }

    /** Returns all stored stacks in order. */
    public Stream<ItemStack> stream() {
        return items.stream();
    }

    /** Returns all stored (non-empty) stacks in order. */
    public Stream<ItemStack> nonEmptyStream() {
        return items.stream();
    }

    /** Returns all stored (non-empty) stacks in order. */
    public List<ItemStack> nonEmptyItems() {
        return items;
    }

    private static ItemContainerContents fromCompoundTags(List<CompoundTag> tags) {
        List<ItemStack> stacks = new ArrayList<>();
        for (CompoundTag tag : tags) {
            ItemStack stack = ItemStack.of(tag);
            if (!stack.isEmpty()) stacks.add(stack);
            if (stacks.size() >= MAX_SLOTS) break;
        }
        return stacks.isEmpty() ? EMPTY : new ItemContainerContents(stacks);
    }

    private List<CompoundTag> toCompoundTags() {
        List<CompoundTag> tags = new ArrayList<>(items.size());
        for (ItemStack stack : items) {
            tags.add(stack.save(new CompoundTag()));
        }
        return tags;
    }
}
