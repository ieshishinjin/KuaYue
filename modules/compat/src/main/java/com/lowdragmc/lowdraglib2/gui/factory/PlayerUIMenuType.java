package com.lowdragmc.lowdraglib2.gui.factory;

import com.lowdragmc.lowdraglib2.gui.holder.ModularUIContainerMenu;
import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class PlayerUIMenuType {
    private static final Map<ResourceLocation, Function<Player, PlayerUIHolder>> FACTORIES = new ConcurrentHashMap<>();

    private PlayerUIMenuType() {}

    public interface PlayerUIHolder {
        ModularUI createUI(Player player);
        boolean isStillValid(Player player);
    }

    public static void register(ResourceLocation id, Function<Player, ? extends PlayerUIHolder> factory) {
        if (id != null && factory != null) FACTORIES.put(id, player -> factory.apply(player));
    }

    public static PlayerUIHolder createHolder(ResourceLocation id, Player player) {
        Function<Player, PlayerUIHolder> factory = FACTORIES.get(id);
        return factory == null ? null : factory.apply(player);
    }

    public static void openUI(ServerPlayer player, ResourceLocation id) {
        PlayerUIHolder holder = createHolder(id, player);
        if (holder == null) return;
        player.openMenu(new SimpleMenuProvider(
                (containerId, inventory, p) ->
                        new ModularUIContainerMenu(LDMenuTypes.PLAYER_UI.get(), containerId, inventory, holder),
                Component.empty()));
    }
}
