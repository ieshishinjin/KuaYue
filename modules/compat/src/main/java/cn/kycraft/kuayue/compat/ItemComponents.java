package cn.kycraft.kuayue.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import cn.kycraft.kuayue.compat.mc.Filterable;
import net.minecraft.world.item.ItemStack;
import cn.kycraft.kuayue.compat.mc.component.WritableBookContent;
import cn.kycraft.kuayue.compat.mc.component.WrittenBookContent;

import java.util.ArrayList;
import java.util.List;

/**
 * NBT-backed replacements for Minecraft 1.21 item component access on Forge 1.20.1.
 */
public final class ItemComponents {
    private ItemComponents() {}

    /** Returns a copy of the stack's custom NBT (an empty compound when untagged). */
    public static CompoundTag copyTag(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? new CompoundTag() : tag.copy();
    }

    /** Replaces the stack's custom NBT. */
    public static void setTag(ItemStack stack, CompoundTag tag) {
        stack.setTag(tag == null ? null : tag.copy());
    }

    /** Returns the stack's custom hover name, or {@code null} when it has none. */
    public static Component getCustomName(ItemStack stack) {
        return stack.hasCustomHoverName() ? stack.getHoverName() : null;
    }

    /** Sets the stack's custom hover name. */
    public static void setCustomName(ItemStack stack, Component name) {
        stack.setHoverName(name);
    }

    /** Reads writable book pages from the stack's NBT. */
    public static WritableBookContent getWritableBook(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null) return WritableBookContent.EMPTY;
        ListTag pages = tag.getList("pages", Tag.TAG_STRING);
        List<Filterable<String>> out = new ArrayList<>(pages.size());
        for (Tag page : pages) out.add(Filterable.passThrough(page.getAsString()));
        return out.isEmpty() ? WritableBookContent.EMPTY : new WritableBookContent(out);
    }

    /** Writes writable book pages into the stack's NBT. */
    public static void setWritableBook(ItemStack stack, WritableBookContent content) {
        ListTag pages = new ListTag();
        for (Filterable<String> page : content.pages()) pages.add(StringTag.valueOf(page.getRaw()));
        stack.getOrCreateTag().put("pages", pages);
    }

    /** Writes written book content into the stack's NBT. */
    public static void setWrittenBook(ItemStack stack, WrittenBookContent content) {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putString("title", content.title().getRaw());
        tag.putString("author", content.author());
        tag.putInt("generation", content.generation());
        tag.putBoolean("resolved", content.resolved());
        ListTag pages = new ListTag();
        for (Filterable<Component> page : content.pages()) {
            pages.add(StringTag.valueOf(Component.Serializer.toJson(page.getRaw())));
        }
        tag.put("pages", pages);
    }
}
