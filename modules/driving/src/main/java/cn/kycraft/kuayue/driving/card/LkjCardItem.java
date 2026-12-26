package cn.kycraft.kuayue.driving.card;

import cn.kycraft.kuayue.compat.mc.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import cn.kycraft.kuayue.compat.mc.component.CustomData;

import java.util.UUID;

public final class LkjCardItem extends Item implements cn.kycraft.kuayue.storage.Workstation.Card {
    public UUID initialize(ItemStack stack) { return identity(stack, true); }
    public LkjCardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    public static UUID identity(ItemStack stack, boolean create) {
        if (!(stack.getItem() instanceof LkjCardItem))
            throw new cn.kycraft.kuayue.driving.data.LkjWorkspace.Failure(
                    net.minecraft.network.chat.Component.translatable(
                            "workspace.kuayue.error.card_required"));
        var tag = CustomData.of(cn.kycraft.kuayue.compat.ItemComponents.copyTag(stack)).copyTag();
        if (tag.hasUUID("LkjCardId")) return tag.getUUID("LkjCardId");
        if (!create) throw new cn.kycraft.kuayue.driving.data.LkjWorkspace.Failure(
                    net.minecraft.network.chat.Component.translatable(
                            "workspace.kuayue.error.card_identity_invalid"));
        var id = UUID.randomUUID();
        tag.putUUID("LkjCardId", id);
        cn.kycraft.kuayue.compat.ItemComponents.setTag(stack, tag);
        return id;
    }
}
