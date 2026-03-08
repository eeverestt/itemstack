package com.everest.itemstack;

import com.everest.itemstack.init.ItemStackEntities;
import com.everest.itemstack.init.ItemStackItems;
import net.fabricmc.api.ModInitializer;

public class ItemStack implements ModInitializer {
    public static final String MODID = "itemstack";

    @Override
    public void onInitialize() {
        ItemStackItems.init();
        ItemStackEntities.init();
    }
}
