package com.example.omnitrix;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class OmnitrixMod implements ModInitializer {
    public static final String MOD_ID = "omnitrix";

    public static final RegistryKey<Item> OMNITRIX_KEY =
            RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "omnitrix"));

    public static final Item OMNITRIX = Registry.register(
            Registries.ITEM,
            OMNITRIX_KEY,
            new Item(new Item.Settings().registryKey(OMNITRIX_KEY).maxCount(1))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
                .register(entries -> entries.add(OMNITRIX));
    }
                     }
