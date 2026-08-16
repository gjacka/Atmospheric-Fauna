package nms.atmosphericfauna.spawning;

import nms.atmosphericfauna.AtmosphericFauna;
import nms.atmosphericfauna.config.ConfigHandler;
import nms.atmosphericfauna.particle.BlueJayParticle;
import nms.atmosphericfauna.particle.CommonSwiftParticle;
import nms.atmosphericfauna.particle.CrowParticle;
import nms.atmosphericfauna.particle.NorthernCardinalParticle;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import java.util.List;
import java.util.function.IntSupplier;

public final class SpawnData {

    private final String name;
    private final SimpleParticleType particleType;
    private final int weight;
    private final int minPackSize;
    private final int maxPackSize;
    private final int minLightLevel;
    private final int maxLightLevel;
    private final boolean spawnInBadWeather;
    private final boolean spawnDuringDay;
    private final boolean spawnDuringNight;
    private boolean spawnAllowed;
    private boolean checkSpawnBlocks;
    private final List<TagKey<Biome>> defaultBiomeTags;
    private List<String> spawnBiomes;
    private final List<TagKey<Block>> validSpawnBlocks;
    private final IntSupplier availableSpots;

    public SpawnData(
            String name,
            SimpleParticleType particleType,
            int weight,
            int minPackSize,
            int maxPackSize,
            int minLightLevel,
            int maxLightLevel,
            boolean spawnInBadWeather,
            boolean spawnDuringDay,
            boolean spawnDuringNight,
            boolean spawnAllowed,
            boolean checkSpawnBlocks,
            List<TagKey<Biome>> defaultBiomeTags,
            List<String> spawnBiomes,
            List<TagKey<Block>> validSpawnBlocks,
            IntSupplier availableSpots) {
        this.name = name;
        this.particleType = particleType;
        this.weight = weight;
        this.minPackSize = minPackSize;
        this.maxPackSize = maxPackSize;
        this.minLightLevel = minLightLevel;
        this.maxLightLevel = maxLightLevel;
        this.spawnInBadWeather = spawnInBadWeather;
        this.spawnDuringDay = spawnDuringDay;
        this.spawnDuringNight = spawnDuringNight;
        this.spawnAllowed = spawnAllowed;
        this.checkSpawnBlocks = checkSpawnBlocks;
        this.defaultBiomeTags = defaultBiomeTags;
        this.spawnBiomes = spawnBiomes;
        this.validSpawnBlocks = validSpawnBlocks;
        this.availableSpots = availableSpots;
    }

    public String name() {
        return name;
    }

    public SimpleParticleType particleType() {
        return particleType;
    }

    public int weight() {
        return weight;
    }

    public int minPackSize() {
        return minPackSize;
    }

    public int maxPackSize() {
        return maxPackSize;
    }

    public int minLightLevel() {
        return minLightLevel;
    }

    public int maxLightLevel() {
        return maxLightLevel;
    }

    public boolean spawnInBadWeather() {
        return spawnInBadWeather;
    }

    public boolean spawnDuringDay() {
        return spawnDuringDay;
    }

    public boolean spawnDuringNight() {
        return spawnDuringNight;
    }

    public boolean spawnAllowed() {
        return spawnAllowed;
    }

    public void setSpawnAllowed(boolean spawnAllowed) {
        this.spawnAllowed = spawnAllowed;
    }

    public boolean checkSpawnBlocks() {
        return checkSpawnBlocks;
    }

    public void setCheckSpawnBlocks(boolean checkSpawnBlocks) {
        this.checkSpawnBlocks = checkSpawnBlocks;
    }

    // Hardcoded per-species default biome categories, used whenever spawnBiomes() is null (unconfigured)
    public List<TagKey<Biome>> defaultBiomeTags() {
        return defaultBiomeTags;
    }

    // Explicit, user-configured biome ID list; null means "not configured, fall back to defaultBiomeTags"
    public List<String> spawnBiomes() {
        return spawnBiomes;
    }

    public void setSpawnBiomes(List<String> spawnBiomes) {
        this.spawnBiomes = spawnBiomes;
    }

    public List<TagKey<Block>> validSpawnBlocks() {
        return validSpawnBlocks;
    }

    public IntSupplier availableSpots() {
        return availableSpots;
    }

    public static void syncFromConfig() {
        BLUE_JAY.setSpawnAllowed(ConfigHandler.enableBlueJaySpawning);
        BLUE_JAY.setCheckSpawnBlocks(!ConfigHandler.disableBlueJaySpawnBlockChecks);
        BLUE_JAY.setSpawnBiomes(ConfigHandler.spawnBiomesBlueJay);
        COMMON_SWIFT.setSpawnAllowed(ConfigHandler.enableCommonSwiftSpawning);
        COMMON_SWIFT.setCheckSpawnBlocks(!ConfigHandler.disableCommonSwiftSpawnBlockChecks);
        COMMON_SWIFT.setSpawnBiomes(ConfigHandler.spawnBiomesCommonSwift);
        CROW.setSpawnAllowed(ConfigHandler.enableCrowSpawning);
        CROW.setCheckSpawnBlocks(!ConfigHandler.disableCrowSpawnBlockChecks);
        CROW.setSpawnBiomes(ConfigHandler.spawnBiomesCrow);
        NORTHERN_CARDINAL.setSpawnAllowed(ConfigHandler.enableNorthernCardinalSpawning);
        NORTHERN_CARDINAL.setCheckSpawnBlocks(!ConfigHandler.disableNorthernCardinalSpawnBlockChecks);
        NORTHERN_CARDINAL.setSpawnBiomes(ConfigHandler.spawnBiomesNorthernCardinal);
    }

    public static SpawnData byName(String name) {
        for (SpawnData spawnData : ALL_SPAWNS) {
            if (spawnData.name.equalsIgnoreCase(name)) {
                return spawnData;
            }
        }
        return null;
    }

    public static List<String> names() {
        return ALL_SPAWNS.stream().map(SpawnData::name).toList();
    }

    public static final SpawnData BLUE_JAY = new SpawnData(
            "blue_jay",
            AtmosphericFauna.BLUE_JAY,
            25, 1, 2, 8, 15, false, true, false,
            ConfigHandler.enableBlueJaySpawning,
            !ConfigHandler.disableBlueJaySpawnBlockChecks,
            // No IS_PLAINS -- open plains get crowded fast with every species able to spawn there;
            // Common Swift (fast, sparse, aerial) is the only one that keeps it
            List.of(ConventionalBiomeTags.IS_FOREST, ConventionalBiomeTags.IS_SNOWY,
                    ConventionalBiomeTags.IS_OLD_GROWTH, ConventionalBiomeTags.IS_FLORAL),
            ConfigHandler.spawnBiomesBlueJay,
            List.of(BlockTags.ANIMALS_SPAWNABLE_ON, BlockTags.BASE_STONE_OVERWORLD, BlockTags.DIRT, BlockTags.LEAVES,
                    BlockTags.LOGS, BlockTags.SNOW),
            () -> Math.max(0, BlueJayParticle.getMaxActiveBirds() - BlueJayParticle.getCount()));

    public static final SpawnData COMMON_SWIFT = new SpawnData(
            "common_swift",
            AtmosphericFauna.COMMON_SWIFT,
            20, 4, 12, 8, 15, false, true, false,
            ConfigHandler.enableCommonSwiftSpawning,
            !ConfigHandler.disableCommonSwiftSpawnBlockChecks,
            List.of(ConventionalBiomeTags.IS_PLAINS, ConventionalBiomeTags.IS_FOREST,
                    ConventionalBiomeTags.IS_SAVANNA, ConventionalBiomeTags.IS_OLD_GROWTH,
                    ConventionalBiomeTags.IS_FLORAL, ConventionalBiomeTags.IS_WINDSWEPT),
            ConfigHandler.spawnBiomesCommonSwift,
            List.of(BlockTags.ANIMALS_SPAWNABLE_ON, BlockTags.BASE_STONE_OVERWORLD, BlockTags.DIRT, BlockTags.LEAVES,
                    BlockTags.LOGS),
            () -> Math.max(0, CommonSwiftParticle.getMaxActiveBirds() - CommonSwiftParticle.getCount()));

    public static final SpawnData CROW = new SpawnData(
            "crow",
            AtmosphericFauna.CROW,
            30, 3, 9, 8, 15, true, true, true,
            ConfigHandler.enableCrowSpawning,
            !ConfigHandler.disableCrowSpawnBlockChecks,
            // No IS_PLAINS -- see Blue Jay
            List.of(ConventionalBiomeTags.IS_FOREST, ConventionalBiomeTags.IS_SWAMP,
                    ConventionalBiomeTags.IS_DESERT, ConventionalBiomeTags.IS_OLD_GROWTH,
                    ConventionalBiomeTags.IS_FLORAL, ConventionalBiomeTags.IS_WINDSWEPT),
            ConfigHandler.spawnBiomesCrow,
            List.of(BlockTags.ANIMALS_SPAWNABLE_ON, BlockTags.BASE_STONE_OVERWORLD, BlockTags.DIRT, BlockTags.LEAVES,
                    BlockTags.LOGS, BlockTags.SAND,
                    BlockTags.SNOW, BlockTags.TERRACOTTA),
            () -> Math.max(0, CrowParticle.getMaxActiveBirds() - CrowParticle.getCount()));

    public static final SpawnData NORTHERN_CARDINAL = new SpawnData(
            "northern_cardinal",
            AtmosphericFauna.NORTHERN_CARDINAL,
            30, 1, 3, 8, 15, false, true, false,
            ConfigHandler.enableNorthernCardinalSpawning,
            !ConfigHandler.disableNorthernCardinalSpawnBlockChecks,
            // No IS_PLAINS -- see Blue Jay
            List.of(ConventionalBiomeTags.IS_FOREST,
                    ConventionalBiomeTags.IS_SNOWY, ConventionalBiomeTags.IS_OLD_GROWTH,
                    ConventionalBiomeTags.IS_FLORAL),
            ConfigHandler.spawnBiomesNorthernCardinal,
            List.of(BlockTags.ANIMALS_SPAWNABLE_ON, BlockTags.DIRT, BlockTags.LEAVES, BlockTags.LOGS, BlockTags.SNOW,
                    BlockTags.BASE_STONE_OVERWORLD),
            () -> Math.max(0, NorthernCardinalParticle.getMaxActiveBirds() - NorthernCardinalParticle.getCount()));

    public static final List<SpawnData> ALL_SPAWNS = List.of(
            BLUE_JAY,
            COMMON_SWIFT,
            CROW,
            NORTHERN_CARDINAL
    );
}
