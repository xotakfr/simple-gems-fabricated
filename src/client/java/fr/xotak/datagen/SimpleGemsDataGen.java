package fr.xotak.datagen;

import fr.xotak.worldgen.SimpleGemsFeatures;
import fr.xotak.worldgen.SimpleGemsPlacedFeatures;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class SimpleGemsDataGen implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator dataGenerator) {
        FabricDataGenerator.Pack pack = dataGenerator.createPack();

        pack.addProvider(SimpleGemsItemTagGenerator::new);
        pack.addProvider(SimpleGemsBlockTagGenerator::new);
        pack.addProvider(SimpleGemsLootTableGenerator::new);
        pack.addProvider(SimpleGemsRecipeDataGenerator::new);
        pack.addProvider(SimpleGemsModelGenerator::new);
        pack.addProvider(SimpleGemsWorldgenProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.FEATURE, SimpleGemsFeatures::configure);
        registryBuilder.add(Registries.PLACED_FEATURE, SimpleGemsPlacedFeatures::configure);
    }
}
