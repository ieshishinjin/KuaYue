package cn.kycraft.kuayue.content;

import cn.kycraft.lattice.registration.Reg;
import cn.kycraft.lattice.registration.factory.FactoryRegistry;
import cn.kycraft.lattice.registration.minecraft.block.BlockReg;
import cn.kycraft.lattice.registration.minecraft.item.ItemReg;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

/** Generic data-driven factories for legacy KuaYue core blocks and items. */
public final class CoreFactories {
    public static final String SIMPLE_BLOCK = "core_block";
    public static final String SIMPLE_ITEM = "core_item";
    private static boolean registered;

    private CoreFactories() {}

    public static synchronized void install() {
        if (registered) return;
        registered = true;
        FactoryRegistry.register(SIMPLE_BLOCK, (id, params) -> {
            BlockReg<Block> reg = BlockReg.of(id, Block::new);
            reg.withDefaultBlockItem(id);
            return (Reg<BlockReg<?>, Block>) (Reg<?, ?>) reg;
        }, true);
        FactoryRegistry.registerItem(SIMPLE_ITEM, (id, params) ->
                (Reg<ItemReg<?>, Item>) (Reg<?, ?>) ItemReg.of(id, Item::new));
    }
}
