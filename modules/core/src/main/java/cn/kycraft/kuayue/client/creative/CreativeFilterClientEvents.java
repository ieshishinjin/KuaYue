package cn.kycraft.kuayue.client.creative;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TagsUpdatedEvent;

/** Registers the creative vehicle selector on client-only event paths. */
public final class CreativeFilterClientEvents {
    private static boolean installed;

    private CreativeFilterClientEvents() {
    }

    public static synchronized void install() {
        if (installed) return;
        installed = true;
        MinecraftForge.EVENT_BUS.addListener(CreativeFilterClientEvents::onScreenInit);
        MinecraftForge.EVENT_BUS.addListener(CreativeFilterClientEvents::onScreenClosing);
        MinecraftForge.EVENT_BUS.addListener(CreativeFilterClientEvents::onTagsUpdated);
        MinecraftForge.EVENT_BUS.addListener(CreativeFilterClientEvents::onLoggingOut);
    }

    private static void onScreenInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof CreativeModeInventoryScreen screen)) return;
        CreativeFilterController.refreshCatalog();
        CreativeFilterController.attach(screen, event::addListener);
    }

    private static void onScreenClosing(ScreenEvent.Closing event) {
        if (event.getScreen() instanceof CreativeModeInventoryScreen screen) {
            CreativeFilterController.detach(screen);
        }
    }

    private static void onTagsUpdated(TagsUpdatedEvent event) {
        CreativeFilterController.onTagsReady();
    }

    private static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        CreativeFilterController.disconnect();
    }
}
