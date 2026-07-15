package com.SulphurPlus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.TntBlock;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterials;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SulphurPlus implements ModInitializer {
    public static final String MOD_ID = "sulphurplus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    // 1. EŞYALAR VE MALZEMELER
    public static final Item SULPHUR_POWDER = new Item(new FabricItemSettings());

    // 2. SÜLFÜR CEVHERİ (Kırılması için demir kazma gerekir, taş gibi ses çıkarır)
    public static final Block SULPHUR_ORE = new Block(FabricBlockSettings.copyOf(Blocks.IRON_ORE).strength(3.0f, 3.0f).requiresTool());

    // 3. SÜLFÜR TNT (Normal TNT özelliklerinde ama kükürt kokulu!)
    public static final Block SULPHUR_TNT = new TntBlock(FabricBlockSettings.copyOf(Blocks.TNT));

    // 4. SÜLFÜR ZIRHLAR (Burada örnek olması için Elmas Zırh değerlerini şablon aldık)
    public static final Item SULPHUR_HELMET = new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.HELMET, new FabricItemSettings());
    public static final Item SULPHUR_CHESTPLATE = new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.CHESTPLATE, new FabricItemSettings());
    public static final Item SULPHUR_LEGGINGS = new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.LEGGINGS, new FabricItemSettings());
    public static final Item SULPHUR_BOOTS = new ArmorItem(ArmorMaterials.DIAMOND, ArmorItem.Type.BOOTS, new FabricItemSettings());

    @Override
    public void onInitialize() {
        LOGGER.info("Sulphur+ modu yukleniyor! Sülfür dünyası hazır hale geliyor...");

        // Eşyaları ve Blokları Kaydediyoruz
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_powder"), SULPHUR_POWDER);

        // Blokları ve onların elde edilebilmesi için Blok Eşyalarını (BlockItem) kaydediyoruz
        Registry.register(Registries.BLOCK, new Identifier(MOD_ID, "sulphur_ore"), SULPHUR_ORE);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_ore"), new BlockItem(SULPHUR_ORE, new FabricItemSettings()));

        Registry.register(Registries.BLOCK, new Identifier(MOD_ID, "sulphur_tnt"), SULPHUR_TNT);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_tnt"), new BlockItem(SULPHUR_TNT, new FabricItemSettings()));

        // Zırhları Kaydediyoruz
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_helmet"), SULPHUR_HELMET);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_chestplate"), SULPHUR_CHESTPLATE);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_leggings"), SULPHUR_LEGGINGS);
        Registry.register(Registries.ITEM, new Identifier(MOD_ID, "sulphur_boots"), SULPHUR_BOOTS);
    }
}