package com.lowdragmc.lowdraglib2.gui.holder;

import com.lowdragmc.lowdraglib2.gui.ui.ModularUI;
import net.minecraft.network.chat.Component;

public class ModularUIContainerScreen extends ModularUIScreen {
    private final ModularUIContainerMenu menu;

    public ModularUIContainerScreen(ModularUIContainerMenu menu, Component title) {
        super(menu == null ? ModularUI.of(com.lowdragmc.lowdraglib2.gui.ui.UI.empty()) : menu.getModularUI(), title);
        this.menu = menu;
    }

    public ModularUIContainerMenu getMenu() { return menu; }
}
