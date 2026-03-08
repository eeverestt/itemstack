package com.everest.itemstack.init;

import com.everest.itemstack.item.TightropeItem;
import net.acoyt.acornlib.api.registrants.ItemRegistrant;
import net.minecraft.item.Item;

import static com.everest.itemstack.ItemStack.MODID;

public interface ItemStackItems {
    ItemRegistrant ITEMS = new ItemRegistrant(MODID);

    Item TIGHTROPE = ITEMS.register("tightrope", TightropeItem::new, new Item.Settings().maxCount(1));

    static void init() {}
}
