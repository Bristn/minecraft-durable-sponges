package net.bristn.durable_sponges.poi_types;

import java.util.HashSet;
import java.util.Set;

import com.google.common.collect.ImmutableSet;

import net.bristn.durable_sponges.CommonModInitializer;
import net.bristn.durable_sponges.block_states.ModBlockStates;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class ModPoiTypes {
    public static final PoiType SPONGE_POI = register("sponge", Blocks.SPONGE);
    public static final PoiType WET_SPONGE_POI = register("wet_sponge", Blocks.WET_SPONGE);

    public static void registerModPoiTypes() {
        CommonModInitializer.LOGGER.info("Initialized ModPoiTypes for " + CommonModInitializer.MOD_ID);
    }

    public static boolean isSpongePoiType(Holder<PoiType> holder) {
        var value = holder.value();
        return value.equals(ModPoiTypes.SPONGE_POI) || value.equals(ModPoiTypes.WET_SPONGE_POI);
    }

    private static Set<BlockState> getBlockStates(final Block block) {
        return ImmutableSet.copyOf(block.getStateDefinition().getPossibleStates());
    }

    private static PoiType register(String name, Block... blocks) {
        var identifier = Identifier.fromNamespaceAndPath(CommonModInitializer.MOD_ID, name);
        var resourceKey = ResourceKey.create(Registries.POINT_OF_INTEREST_TYPE, identifier);

        var blockSet = new HashSet<BlockState>();
        for (Block block : blocks) {
            blockSet.addAll(getBlockStates(block));
        }

        return PoiTypes.register(resourceKey, blockSet, 0, ModBlockStates.RANGE_MAX + 1).value();
    }
}
