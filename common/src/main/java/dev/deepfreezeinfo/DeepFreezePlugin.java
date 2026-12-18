package dev.deepfreezeinfo;

import net.minecraft.world.level.block.BrittleIceBlock;
import net.minecraft.world.level.block.IcicleBlock;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/** Jade entry point. Fabric finds it through the "jade" entrypoint, NeoForge through the annotation. */
@WailaPlugin
public class DeepFreezePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(JukeboxPlaylistProvider.INSTANCE, JukeboxBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(BrittleIceProvider.INSTANCE, BrittleIceBlock.class);
        registration.registerBlockComponent(IcicleProvider.INSTANCE, IcicleBlock.class);
        registration.registerBlockComponent(JukeboxPlaylistProvider.Client.INSTANCE, JukeboxBlock.class);
    }
}
