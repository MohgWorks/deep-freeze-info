package dev.deepfreezeinfo;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.IcicleBlock;
import net.minecraft.world.level.block.SpeleothemBlock;
import net.minecraft.world.level.block.state.BlockState;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.ConfigIcon;
import snownee.jade.api.config.IPluginConfig;

/**
 * Shows an icicle's length and whether it is about to melt.
 * Mirrors IcicleBlock#wouldMelt: block light above 4, a hot dimension, or a melting block under the root.
 * A hanging icicle whose root melts falls down as a whole.
 */
public enum IcicleProvider implements IBlockComponentProvider {
    INSTANCE;

    /** Vanilla breaks icicles when block light is above this. */
    public static final int MAX_SAFE_LIGHT = 4;
    private static final int MAX_SCAN = 32;

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        Level level = accessor.getLevel();
        BlockPos pos = accessor.getPosition();
        BlockState state = accessor.getBlockState();
        if (!state.hasProperty(SpeleothemBlock.TIP_DIRECTION)) {
            return;
        }
        Direction tip = state.getValue(SpeleothemBlock.TIP_DIRECTION);
        Direction toRoot = tip.getOpposite();

        BlockPos root = pos;
        int length = 1;
        for (int i = 0; i < MAX_SCAN && isIcicle(level, root.relative(toRoot), tip); i++) {
            root = root.relative(toRoot);
            length++;
        }
        BlockPos cursor = pos;
        for (int i = 0; i < MAX_SCAN && isIcicle(level, cursor.relative(tip), tip); i++) {
            cursor = cursor.relative(tip);
            length++;
        }

        tooltip.add(Component.translatable("deepfreezeinfo.icicle.length", length));

        int light = level.getBrightness(LightLayer.BLOCK, root);
        boolean tooBright = light > MAX_SAFE_LIGHT;
        boolean hot = level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, root);
        boolean meltingBelow = level.getBlockState(root.below()).is(BlockTags.MELTS_ICICLE_ABOVE)
                || level.getBlockState(root.below(2)).is(BlockTags.MELTS_ICICLE_ABOVE);

        tooltip.add(Component.translatable("deepfreezeinfo.icicle.light",
                Component.literal(String.valueOf(light)).withStyle(tooBright ? ChatFormatting.RED : ChatFormatting.GREEN),
                MAX_SAFE_LIGHT));

        if (tooBright || hot || meltingBelow) {
            String key = tip == Direction.DOWN ? "deepfreezeinfo.icicle.will_fall" : "deepfreezeinfo.icicle.will_melt";
            tooltip.add(Component.translatable(key).withStyle(ChatFormatting.RED));
        }
    }

    private static boolean isIcicle(Level level, BlockPos pos, Direction tip) {
        BlockState s = level.getBlockState(pos);
        return s.getBlock() instanceof IcicleBlock
                && s.hasProperty(SpeleothemBlock.TIP_DIRECTION)
                && s.getValue(SpeleothemBlock.TIP_DIRECTION) == tip;
    }

    @Override
    public Identifier getUid() {
        return DeepFreezeInfo.ICICLE;
    }

    @Override
    public ConfigIcon getConfigIcon() {
        return ConfigIcon.item(Items.ICICLE);
    }
}
