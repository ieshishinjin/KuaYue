package cn.kycraft.kuayue.coupling.attachment;

import cn.kycraft.kuayue.KuaYue;

import com.simibubi.create.api.behaviour.interaction.MovingInteractionBehaviour;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.registries.*;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.*;

public final class EndFittings {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, "kuayue");
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, "kuayue");
    public static final RegistryObject<Item> TESTER =
            ITEMS.register(
                    "vehicle_tester", () -> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CABLE =
            ITEMS.register(
                    "connector_cable", () -> new Item(new Item.Properties()));
    private static final DeferredRegister<BlockEntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, "kuayue");
    private static final List<RegistryObject<EndFittingBlock>> TYPES = new ArrayList<>();
    public static final RegistryObject<BlockEntityType<FittingEntity>> ENTITY =
            ENTITIES.register(
                    "end_fitting",
                    () ->
                            BlockEntityType.Builder.of(
                                            FittingEntity::new,
                                            TYPES.stream()
                                                    .map(RegistryObject::get)
                                                    .toArray(EndFittingBlock[]::new))
                                    .build(null));

    public static void register(IEventBus bus) {
        KuaYue.reserveClaim("minecraft:item", CABLE.getId());
        KuaYue.reserveClaim("minecraft:item", TESTER.getId());
        for (var line : TrainLine.types()) {
            if (!line.id().getNamespace().equals(KuaYue.MODID)) continue;
            String name = line.id().getPath();
            var block = BLOCKS.register(name, () -> new EndFittingBlock(line));
            TYPES.add(block);
            ITEMS.register(name, () -> new EndFittingItem(block.get(), false));
            ITEMS.register(name + "_pair", () -> new EndFittingItem(block.get(), true));
            KuaYue.reserveClaim("minecraft:block", block.getId());
            KuaYue.reserveClaim("minecraft:item", block.getId());
            KuaYue.reserveClaim("minecraft:item", block.getId().withSuffix("_pair"));
        }
        KuaYue.reserveClaim("minecraft:block_entity_type", ENTITY.getId());
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.addListener(
                (net.minecraftforge.event.entity.player.PlayerInteractEvent.RightClickBlock
                                event) -> {
                    if (event.getItemStack().getItem() instanceof EndFittingItem)
                        event.setUseBlock(net.minecraftforge.event.entity.player.PlayerInteractEvent.Result.DENY);
                });
        BLOCKS.register(bus);
        ITEMS.register(bus);
        ENTITIES.register(bus);
        bus.addListener(
                (BuildCreativeModeTabContentsEvent event) -> {
                    if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)
                        ITEMS.getEntries().forEach(holder -> event.accept(holder.get()));
                });
        bus.addListener(
                (FMLCommonSetupEvent event) ->
                        event.enqueueWork(
                                () -> {
                                    for (var block : TYPES)
                                        if (!block.get().line.mechanical())
                                            MovingInteractionBehaviour.REGISTRY.register(
                                                    block.get(), new PortInteraction());
                                }));
    }

    private EndFittings() {}
}
