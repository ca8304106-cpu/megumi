package com.divinedogs.mod;

import com.divinedogs.mod.item.DivineDogsTalismanItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DivineDogsMod.MODID);

    public static final RegistryObject<Item> DIVINE_DOGS_TALISMAN = ITEMS.register("divine_dogs_talisman",
            () -> new DivineDogsTalismanItem(new Item.Properties().stacksTo(1)));
}
