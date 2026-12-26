package cn.kycraft.kuayue.compat.mc.component;

import net.minecraft.network.chat.Component;
import cn.kycraft.kuayue.compat.mc.Filterable;

import java.util.List;

/**
 * Forge 1.20.1 stand-in for Minecraft 1.21's {@code WrittenBookContent} item component.
 *
 * @param title title page text
 * @param author author name
 * @param generation copy generation
 * @param pages formatted pages
 * @param resolved whether the book has been resolved
 */
public record WrittenBookContent(Filterable<String> title, String author, int generation,
                                 List<Filterable<Component>> pages, boolean resolved) {
}
