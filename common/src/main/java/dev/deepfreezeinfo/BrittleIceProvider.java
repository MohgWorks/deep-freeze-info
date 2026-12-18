package dev.deepfreezeinfo;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.CrackingIceBlock;
import net.minecraft.world.level.block.state.BlockState;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.ConfigIcon;
import snownee.jade.api.config.IPluginConfig;

/** Shows how many times brittle ice has cracked. It breaks on the crack after the last stage. */
public enum BrittleIceProvider implements IBlockComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        BlockState state = accessor.getBlockState();
        if (!state.hasProperty(CrackingIceBlock.AGE)) {
            return;
        }
        int cracks = state.getValue(CrackingIceBlock.AGE);
        int max = CrackingIceBlock.MAX_AGE;
        ChatFormatting color = cracks == 0 ? ChatFormatting.GREEN : cracks < max ? ChatFormatting.YELLOW : ChatFormatting.RED;
        tooltip.add(Component.translatable("deepfreezeinfo.brittle_ice.cracks",
                Component.literal(cracks + "/" + max).withStyle(color)));
        if (cracks >= max) {
            tooltip.add(Component.translatable("deepfreezeinfo.brittle_ice.breaks_next").withStyle(ChatFormatting.RED));
        }
    }

    @Override
    public Identifier getUid() {
        return DeepFreezeInfo.BRITTLE_ICE;
    }

    @Override
    public ConfigIcon getConfigIcon() {
        return ConfigIcon.item(Items.BRITTLE_ICE);
    }
}
