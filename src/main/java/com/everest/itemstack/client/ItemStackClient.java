package com.everest.itemstack.client;

import com.everest.itemstack.init.ItemStackEntities;
import net.fabricmc.api.ClientModInitializer;

public class ItemStackClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ItemStackEntities.initClient();
    }
}
