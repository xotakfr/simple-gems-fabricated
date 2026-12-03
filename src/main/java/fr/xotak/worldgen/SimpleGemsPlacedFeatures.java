package fr.xotak.worldgen;

import fr.xotak.SimpleGems;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.heightproviders.TrapezoidHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class SimpleGemsPlacedFeatures {
    public static ResourceKey<PlacedFeature> RUBY_ORE_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleGems.MOD_ID, "ruby_ore_placed")
                    );

    public static ResourceKey<PlacedFeature> SAPPHIRE_ORE_PLACED_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleGems.MOD_ID, "sapphire_ore_placed")
            );

    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);

        List<PlacementModifier> rubyOreVeinModifier = List.of(
                CountPlacement.of(10),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(TrapezoidHeight.of(VerticalAnchor.BOTTOM, VerticalAnchor.absolute(0)))
                );

        List<PlacementModifier> sapphireOreVeinModifier = List.of(
                CountPlacement.of(6),
                BiomeFilter.biome(),
                InSquarePlacement.spread(),
                HeightRangePlacement.of(TrapezoidHeight.of(VerticalAnchor.BOTTOM, VerticalAnchor.absolute(-10)))
        );

        context.register(
                RUBY_ORE_PLACED_KEY,
                new PlacedFeature(
                        features.getOrThrow(SimpleGemsFeatures.RUBY_ORE_VEIN_FEATURE_KEY),
                        rubyOreVeinModifier
                )
        );

        context.register(
                SAPPHIRE_ORE_PLACED_KEY,
                new PlacedFeature(
                        features.getOrThrow(SimpleGemsFeatures.SAPPHIRE_ORE_VEIN_FEATURE_KEY),
                        sapphireOreVeinModifier
                )
        );
    }
}
