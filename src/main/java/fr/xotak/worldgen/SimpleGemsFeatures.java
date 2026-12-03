package fr.xotak.worldgen;

import fr.xotak.SimpleGems;
import fr.xotak.items.RubyToolSet;
import fr.xotak.items.SapphireToolSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class SimpleGemsFeatures {
    public static final ResourceKey<Feature> RUBY_ORE_VEIN_FEATURE_KEY =
            ResourceKey.create(
                    Registries.FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleGems.MOD_ID, "ruby_ore_vein")
            );

    public static final ResourceKey<Feature> SAPPHIRE_ORE_VEIN_FEATURE_KEY =
            ResourceKey.create(
                    Registries.FEATURE,
                    Identifier.fromNamespaceAndPath(SimpleGems.MOD_ID, "sapphire_ore_vein")
            );

    public static void configure(BootstrapContext<Feature> context) {
        RuleTest deepslateReplacableRule = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<BlockReplacement> rubyOreConfig = List.of(
                BlockReplacement.replace(deepslateReplacableRule, RubyToolSet.RUBY_ORE.defaultBlockState())
        );

        List<BlockReplacement> sapphireOreConfig = List.of(
                BlockReplacement.replace(deepslateReplacableRule, SapphireToolSet.SAPPHIRE_ORE.defaultBlockState())
        );

        context.register(
                RUBY_ORE_VEIN_FEATURE_KEY,
                new OreFeature(rubyOreConfig, 3, 0.5f)
        );

        context.register(
                SAPPHIRE_ORE_VEIN_FEATURE_KEY,
                new OreFeature(sapphireOreConfig, 3, 0.5f)
        );

    }
}
