package com.SulphurPlus;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.RecipeType;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

public class SulphurArmorMaterial implements ArmorMaterial {
    // Kask, Göğüslük, Pantolon ve Bot için dayanıklılık çarpanı (Demir: 15, Elmas: 33. Biz 24 yaptık!)
    private static final int[] BASE_DURABILITY = new int[] {13, 15, 16, 11};
    private static final int DURABILITY_MULTIPLIER = 24; 

    // Koruma değerleri [Bot, Pantolon, Göğüslük, Kask]
    // Demir toplam 15 koruma verir, Elmas 20 verir. Sülfürü tam ortası olan 17 korumaya ayarladık!
    private static final int[] PROTECTION_VALUES = new int[] {2, 5, 6, 2};

    @Override
    public int getDurability(ArmorItem.Type type) {
        return BASE_DURABILITY[type.ordinal()] * DURABILITY_MULTIPLIER;
    }

    @Override
    public int getProtection(ArmorItem.Type type) {
        return PROTECTION_VALUES[type.ordinal()];
    }

    @Override
    public int getEnchantability() {
        return 12; // Demir (9) ile Elmas (10) arası büyülenme gücü
    }

    @Override
    public SoundEvent getEquipSound() {
        return SoundEvents.ITEM_ARMOR_EQUIP_IRON; // Giyildiğinde demir sesi çıkarır
    }

    @Override
    public Ingredient getRepairIngredient() {
        // Örs ile tamir ederken Sülfür Tozu kullanacağız
        return Ingredient.ofItems(SulphurPlus.SULPHUR_POWDER);
    }

    @Override
    public String getName() {
        return "sulphur"; // Doku dosyasının adı
    }

    @Override
    public float getToughness() {
        return 1.0F; // Elmasın sertliği 2.0, demirin 0.0'dır. Biz tam ortası 1.0 yaptık!
    }

    @Override
    public float getKnockbackResistance() {
        return 0.0F;
    }
}