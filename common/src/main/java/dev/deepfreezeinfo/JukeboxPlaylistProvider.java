package dev.deepfreezeinfo;

import java.util.OptionalInt;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.JukeboxPlayable;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.StreamServerDataProvider;
import snownee.jade.api.config.ConfigIcon;
import snownee.jade.api.config.IPluginConfig;

/**
 * 26.4 jukebox playlists: a single chest (or copper chest) on top of a jukebox feeds it discs in slot order.
 * The server sends how many discs are in the playlist and which disc plays next.
 * Jade's own jukebox line already shows the disc playing now.
 */
public enum JukeboxPlaylistProvider implements StreamServerDataProvider<BlockAccessor, JukeboxPlaylistProvider.Data> {
    INSTANCE;

    public record Data(int discs, ItemStack next) {
        public static final StreamCodec<RegistryFriendlyByteBuf, Data> STREAM_CODEC = StreamCodec.composite(
                ByteBufCodecs.VAR_INT, Data::discs,
                ItemStack.OPTIONAL_STREAM_CODEC, Data::next,
                Data::new);
    }

    @Override
    public boolean shouldRequestData(BlockAccessor accessor) {
        return accessor.getBlockEntity() instanceof JukeboxBlockEntity
                && JukeboxBlockEntity.isInPlaylistMode(accessor.getLevel(), accessor.getPosition());
    }

    @Override
    public Data streamData(BlockAccessor accessor) {
        Level level = accessor.getLevel();
        if (!(accessor.getBlockEntity() instanceof JukeboxBlockEntity jukebox)
                || !JukeboxBlockEntity.isInPlaylistMode(level, accessor.getPosition())) {
            return null;
        }
        BlockEntity above = level.getBlockEntity(accessor.getPosition().above());
        if (!(above instanceof Container chest)) {
            return null;
        }
        int discs = jukebox.getTheItem().has(DataComponents.JUKEBOX_PLAYABLE) ? 1 : 0;
        for (int i = 0; i < chest.getContainerSize(); i++) {
            if (chest.getItem(i).has(DataComponents.JUKEBOX_PLAYABLE)) {
                discs++;
            }
        }
        int current = jukebox.dataAccess.get(JukeboxBlockEntity.DATA_PLAYLIST_POS);
        OptionalInt nextSlot = JukeboxBlockEntity.findNextPlaylistPosition(chest, current);
        ItemStack next = nextSlot.isPresent() ? chest.getItem(nextSlot.getAsInt()).copyWithCount(1) : ItemStack.EMPTY;
        return new Data(discs, next);
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, Data> streamCodec() {
        return Data.STREAM_CODEC;
    }

    @Override
    public Identifier getUid() {
        return DeepFreezeInfo.JUKEBOX_PLAYLIST;
    }

    static Component songName(ItemStack stack) {
        JukeboxPlayable playable = stack.get(DataComponents.JUKEBOX_PLAYABLE);
        if (playable != null) {
            return playable.song().value().description().copy();
        }
        return stack.getHoverName();
    }

    public enum Client implements IBlockComponentProvider {
        INSTANCE;

        @Override
        public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
            JukeboxPlaylistProvider.INSTANCE.decodeFromData(accessor).ifPresent(data -> {
                tooltip.add(Component.translatable("deepfreezeinfo.jukebox.playlist", data.discs()));
                if (!data.next().isEmpty()) {
                    tooltip.add(Component.translatable("deepfreezeinfo.jukebox.next",
                            songName(data.next()).copy().withStyle(ChatFormatting.AQUA)));
                } else if (data.discs() > 0) {
                    tooltip.add(Component.translatable("deepfreezeinfo.jukebox.repeat").withStyle(ChatFormatting.GRAY));
                }
            });
        }

        @Override
        public Identifier getUid() {
            return DeepFreezeInfo.JUKEBOX_PLAYLIST;
        }

        @Override
        public ConfigIcon getConfigIcon() {
            return ConfigIcon.item(Items.JUKEBOX);
        }
    }
}
