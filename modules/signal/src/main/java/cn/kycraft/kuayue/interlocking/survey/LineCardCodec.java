package cn.kycraft.kuayue.interlocking.survey;

import cn.kycraft.kuayue.compat.mc.DataComponents;
import net.minecraft.world.item.ItemStack;
import cn.kycraft.kuayue.compat.mc.component.CustomData;

import java.util.UUID;

/** Item-component serialization for issued and pending line cards. */
final class LineCardCodec {
    private LineCardCodec() {}

    static LineApproval.Card read(ItemStack item) {
        var t = CustomData.of(cn.kycraft.kuayue.compat.ItemComponents.copyTag(item)).copyTag();
        return new LineApproval.Card(
                t.hasUUID("LineId") ? t.getUUID("LineId") : null,
                t.getString("LineName"),
                t.hasUUID("ApprovalId") ? t.getUUID("ApprovalId") : null,
                t.getString("ApprovalName"));
    }

    static void name(ItemStack item, String name) {
        CustomData.update(DataComponents.CUSTOM_DATA, item, t -> t.putString("LineName", name));
    }

    static void approval(ItemStack item, UUID id, String name) {
        CustomData.update(
                DataComponents.CUSTOM_DATA,
                item,
                t -> {
                    if (id != null) t.putUUID("ApprovalId", id);
                    if (name != null && !name.isBlank()) t.putString("ApprovalName", name);
                });
    }

    static void issue(ItemStack item, UUID id) {
        CustomData.update(DataComponents.CUSTOM_DATA, item, t -> t.putUUID("LineId", id));
    }
}
