package com.willr27.blocklings.entity;

import com.willr27.blocklings.Blocklings;
import com.willr27.blocklings.entity.blockling.BlocklingEntity;
import com.willr27.blocklings.entity.BlocklingsEntityTypes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraftforge.event.level.LevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Arrays;
import java.util.List;

@Mod.EventBusSubscriber(modid = Blocklings.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class EntityGeneration
{
    /**
     * Custom entity category for blocklings.
     */
    public static final MobCategory BLOCKLING = MobCategory.create("BLOCKLING", "blockling", 64, true, false, 192);

    /**
     * Registers entities to be spawned in world.
     */
    public static void init()
    {
        // Entity spawning is now handled through data pack or ForgeSpawnTypes
        // This method is kept for compatibility but may need updates
    }

    @SubscribeEvent
    public static void onBiomeLoad(final LevelEvent event)
    {
        // Biome loading has changed in 1.20.1
        // Spawns are now handled through data pack
        addEntityToAllBiomesExceptThese(new Biome[0], BlocklingsEntityTypes.BLOCKLING.get(), 1, 1, 1);
    }

    private static void addEntityToAllBiomesExceptThese(LevelEvent event, MobCategory type, int weight, int minCount, int maxCount, Biome... biomes)
    {
        // Goes through each entry in biomes and sees if it matches the current biome we are loading
        boolean isBiomeSelected = Arrays.stream(biomes).anyMatch(s -> s.equals(event.getLevel().toString()));

        if(!isBiomeSelected)
        {
            addEntityToAllBiomes(event, type, weight, minCount, maxCount);
        }
    }

    private static void addEntityToSpecificBiomes(LevelEvent event, MobCategory type, int weight, int minCount, int maxCount, Biome... biomes)
    {
        // Goes through each entry in biomes and sees if it matches the current biome we are loading
        boolean isBiomeSelected = Arrays.stream(biomes).anyMatch(s -> s.equals(event.getLevel().toString()));

        if(isBiomeSelected)
        {
            addEntityToAllBiomes(event, type, weight, minCount, maxCount);
        }
    }

    private static void addEntityToAllBiomes(LevelEvent event, MobCategory type, int weight, int minCount, int maxCount)
    {
        // In 1.20.1, mob spawns are handled through data packs
        // This method is kept for compatibility but may need updates
    }
}
