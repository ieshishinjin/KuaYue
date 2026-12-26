package com.lowdragmc.lowdraglib2.gui.factory;

import com.lowdragmc.lowdraglib2.gui.holder.ModularUIContainerMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

public final class LDMenuTypes {
    private LDMenuTypes() {}

    public static final Holder PLAYER_UI = new Holder();

    public static final class Holder {
        private MenuType<ModularUIContainerMenu> type;

        public MenuType<ModularUIContainerMenu> get() {
            if (type == null) {
                type = new MenuType<>(
                        (containerId, inventory) -> new ModularUIContainerMenu(
                                this.get(), containerId, inventory, null),
                        FeatureFlags.DEFAULT_FLAGS);
            }
            return type;
        }
    }
}
