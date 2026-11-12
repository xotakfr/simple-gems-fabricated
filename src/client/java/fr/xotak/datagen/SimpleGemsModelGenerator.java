package fr.xotak.datagen;

import fr.xotak.items.AmethystToolSet;
import fr.xotak.items.EmeraldToolSet;
import fr.xotak.items.equipment.GemsArmorMaterial;
import fr.xotak.items.RubyToolSet;
import fr.xotak.items.SapphireToolSet;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.trim.TrimMaterials;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class SimpleGemsModelGenerator extends FabricModelProvider {
    private final Map<TrimMaterials.Palette, TrimMaterials.Palette> trimPaletteReplacement = Map.ofEntries(
            Map.entry(TrimMaterials.Palette.QUARTZ, TrimMaterials.Palette.QUARTZ),
            Map.entry(TrimMaterials.Palette.IRON, TrimMaterials.Palette.IRON),
            Map.entry(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE),
            Map.entry(TrimMaterials.Palette.REDSTONE, TrimMaterials.Palette.REDSTONE),
            Map.entry(TrimMaterials.Palette.COPPER, TrimMaterials.Palette.COPPER),
            Map.entry(TrimMaterials.Palette.GOLD, TrimMaterials.Palette.GOLD),
            Map.entry(TrimMaterials.Palette.EMERALD, TrimMaterials.Palette.EMERALD),
            Map.entry(TrimMaterials.Palette.DIAMOND, TrimMaterials.Palette.DIAMOND),
            Map.entry(TrimMaterials.Palette.LAPIS, TrimMaterials.Palette.LAPIS),
            Map.entry(TrimMaterials.Palette.AMETHYST, TrimMaterials.Palette.AMETHYST),
            Map.entry(TrimMaterials.Palette.RESIN, TrimMaterials.Palette.RESIN)
    );

    public SimpleGemsModelGenerator(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(RubyToolSet.RUBY_ORE);
        blockStateModelGenerator.createTrivialCube(RubyToolSet.RUBY_BLOCK);
        blockStateModelGenerator.createTrivialCube(SapphireToolSet.SAPPHIRE_ORE);
        blockStateModelGenerator.createTrivialCube(SapphireToolSet.SAPPHIRE_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        // Ruby
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_ITEM, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(RubyToolSet.RUBY_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateSpear(RubyToolSet.RUBY_SPEAR);
        itemModelGenerator.generateTrimmableItem(RubyToolSet.RUBY_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(RubyToolSet.RUBY_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(RubyToolSet.RUBY_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(RubyToolSet.RUBY_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, trimPaletteReplacement);

        // Amethyst
        itemModelGenerator.generateFlatItem(AmethystToolSet.AMETHYST_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(AmethystToolSet.AMETHYST_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(AmethystToolSet.AMETHYST_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(AmethystToolSet.AMETHYST_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(AmethystToolSet.AMETHYST_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateSpear(AmethystToolSet.AMETHYST_SPEAR);
        itemModelGenerator.generateTrimmableItem(AmethystToolSet.AMETHYST_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(AmethystToolSet.AMETHYST_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(AmethystToolSet.AMETHYST_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(AmethystToolSet.AMETHYST_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, trimPaletteReplacement);

        // Sapphire
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_ITEM, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SapphireToolSet.SAPPHIRE_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateSpear(SapphireToolSet.SAPPHIRE_SPEAR);
        itemModelGenerator.generateTrimmableItem(SapphireToolSet.SAPPHIRE_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(SapphireToolSet.SAPPHIRE_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(SapphireToolSet.SAPPHIRE_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(SapphireToolSet.SAPPHIRE_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, trimPaletteReplacement);

        // Emerald
        itemModelGenerator.generateFlatItem(EmeraldToolSet.EMERALD_SHOVEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EmeraldToolSet.EMERALD_PICKAXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EmeraldToolSet.EMERALD_AXE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EmeraldToolSet.EMERALD_HOE, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(EmeraldToolSet.EMERALD_SWORD, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateSpear(EmeraldToolSet.EMERALD_SPEAR);
        itemModelGenerator.generateTrimmableItem(EmeraldToolSet.EMERALD_HELMET, ItemModelGenerators.TRIM_PREFIX_HELMET, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(EmeraldToolSet.EMERALD_CHESTPLATE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(EmeraldToolSet.EMERALD_LEGGINGS, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false, trimPaletteReplacement);
        itemModelGenerator.generateTrimmableItem(EmeraldToolSet.EMERALD_BOOTS, ItemModelGenerators.TRIM_PREFIX_BOOTS, false, trimPaletteReplacement);

    }


}
