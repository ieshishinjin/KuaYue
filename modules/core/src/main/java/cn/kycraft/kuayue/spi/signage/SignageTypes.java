package cn.kycraft.kuayue.spi.signage;

import cn.kycraft.kuayue.KuaYue;
import net.minecraft.resources.ResourceLocation;

/**
 * Well-known signage document type IDs shared across hosts and signage implementations.
 */
public final class SignageTypes {

    public static final ResourceLocation LAQUERED_BOARD =
            new ResourceLocation(KuaYue.MODID, "laquered_board");
    public static final ResourceLocation CARRIAGE_TYPE =
            new ResourceLocation(KuaYue.MODID, "carriage_type");
    public static final ResourceLocation SPEED_SIGN =
            new ResourceLocation(KuaYue.MODID, "speed_sign");
    public static final ResourceLocation CARRIAGE_NUMBER =
            new ResourceLocation(KuaYue.MODID, "carriage_number");

    private SignageTypes() {
    }
}
