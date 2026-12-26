package cn.kycraft.kuayue.distribution;

import cn.kycraft.kuayue.KuaYue;
import cn.kycraft.kuayue.notice.NightlyNoticeNetwork;
import cn.kycraft.kuayue.notice.NightlyNoticeServerEvents;
import cn.kycraft.kuayue.packs.bootstrap.KuaYueContentRegistrationProvider;
import cn.kycraft.kuayue.packs.bootstrap.KuaYuePackBootstrap;
import cn.kycraft.kuayue.packs.network.PackSetConfigurationGate;

import cn.kycraft.lattice.Lattice;
import cn.kycraft.lattice.compat.network.RegisterPayloadHandlersEvent;
import cn.kycraft.lattice.core.resource.ResourceSystem;
import cn.kycraft.lattice.inject.ModApplicationContext;
import cn.kycraft.lattice.registration.data_driven.DataDrivenRegistrationProviders;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(KuaYue.MODID)
public final class KuaYueMod {
    public KuaYueMod() {
        var loading = net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext.get();
        IEventBus modEventBus = loading.getModEventBus();
        ModContainer modContainer = loading.getContainer();
        modEventBus.addListener(
                EventPriority.NORMAL, false, RegisterPayloadHandlersEvent.class, PackSetConfigurationGate::registerPayloads);
        modEventBus.addListener(
                EventPriority.NORMAL, false, RegisterPayloadHandlersEvent.class,
                cn.kycraft.kuayue.time.RailwayTimeSync::register);
        modEventBus.addListener(
                EventPriority.NORMAL, false, RegisterPayloadHandlersEvent.class, NightlyNoticeNetwork::registerPayloads);
        MinecraftForge.EVENT_BUS.addListener(
                EventPriority.NORMAL, false,
                PlayerEvent.PlayerLoggedInEvent.class,
                NightlyNoticeServerEvents::onPlayerLoggedIn);
        KuaYuePackBootstrap.initialize(FMLPaths.GAMEDIR.get(), modContainer, modEventBus);
        DataDrivenRegistrationProviders.install(
                KuaYue.MODID, KuaYueContentRegistrationProvider::build);
        // Content registration can be triggered by any eager application bean.
        // Install all definition providers before starting that context.
        cn.kycraft.kuayue.train.TrainDataDrivenModule.install();
        cn.kycraft.kuayue.parts.core.factory.BlockFactories.install();
        cn.kycraft.kuayue.content.CoreFactories.install();
        cn.kycraft.kuayue.parts.bogeys.data.BogeyDataDrivenModule.install();
        cn.kycraft.kuayue.parts.tracks.TrackDataDrivenModule.install();
        var context = Lattice.isRunning()
                ? Lattice.context
                : ModApplicationContext.create(KuaYue.class, "cn.kycraft.kuayue");
        if (!Lattice.isRunning()) ModApplicationContext.init(context, modEventBus, modContainer);
        KuaYue.setContext(context);
        KuaYue.REGISTRY.register(modEventBus);
        if (FMLEnvironment.dist == Dist.CLIENT)
            KuaYue.REGISTRY.registerClient(modEventBus);
        modEventBus.addListener(
                EventPriority.NORMAL, false,
                AddPackFindersEvent.class,
                event ->
                        KuaYuePackBootstrap.installResources(
                                Lattice.getBean(ResourceSystem.class)));
        // Keep the setup hook for launch paths that do not build a PackRepository.
        modEventBus.addListener(
                EventPriority.NORMAL, false,
                FMLCommonSetupEvent.class,
                event ->
                        event.enqueueWork(
                                () ->
                                        KuaYuePackBootstrap.installResources(
                                                Lattice.getBean(ResourceSystem.class))));
    }
}
