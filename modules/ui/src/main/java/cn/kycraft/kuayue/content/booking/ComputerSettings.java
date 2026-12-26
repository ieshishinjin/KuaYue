package cn.kycraft.kuayue.content.booking;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ComputerSettings {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    private static final ForgeConfigSpec.BooleanValue WORLD =
            BUILDER.comment("Draw the desktop on the physical CRT. Railway design tools always open fullscreen.")
                    .define("enableWorldComputerUI", true);
    static final ForgeConfigSpec SPEC = BUILDER.build();
    public static boolean world() { return !SPEC.isLoaded() || WORLD.get(); }
}
