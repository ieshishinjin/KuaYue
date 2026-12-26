package cn.kycraft.kuayue.compat.mc.component;

import cn.kycraft.kuayue.compat.mc.Filterable;

import java.util.List;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code WritableBookContent} item component.
 *
 * @param pages book pages
 */
public record WritableBookContent(List<Filterable<String>> pages) {
    /** Empty writable book content. */
    public static final WritableBookContent EMPTY = new WritableBookContent(List.of());
}
