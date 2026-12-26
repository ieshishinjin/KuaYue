package net.neoforged.neoforge.client.extensions.common;

import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.eventbus.api.Event;

import java.lang.reflect.Field;

/**
 * Forge 1.20.1 compatibility event mirroring NeoForge's item client-extension registration.
 *
 * <p>Forge 1.20.1 has no such event; the extension object is written into
 * {@code Item.renderProperties} through reflection so {@link IClientItemExtensions#of(Item)}
 * resolves it exactly like a value passed to {@code Item#initializeClient}.</p>
 */
public final class RegisterClientExtensionsEvent extends Event {
    private static final Field RENDER_PROPERTIES = findField();

    private static Field findField() {
        try {
            Field field = Item.class.getDeclaredField("renderProperties");
            field.setAccessible(true);
            return field;
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    @Override
    public boolean isCancelable() {
        return false;
    }

    public void registerItem(IClientItemExtensions extension, Item... items) {
        for (Item item : items) {
            if (item == null) continue;
            try {
                RENDER_PROPERTIES.set(item, extension);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Unable to attach client item extensions to " + item, e);
            }
        }
    }
}
