package com.everest.itemstack.init;

import com.everest.itemstack.client.render.RopeEntityRenderer;
import com.everest.itemstack.entity.RopeEntity;
import net.acoyt.acornlib.api.registrants.EntityTypeRegistrant;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;

import static com.everest.itemstack.ItemStack.MODID;

@SuppressWarnings("all")
public interface ItemStackEntities {
    EntityTypeRegistrant<Entity> ENTITIES = new EntityTypeRegistrant(MODID);

    EntityType ROPE = ENTITIES.register("rope", EntityType.Builder.create(RopeEntity::new, SpawnGroup.MISC).dimensions(1.0f, 1.0f).build());

    static void init() {}
    static void initClient() {
        EntityRendererRegistry.register(ROPE, RopeEntityRenderer::new);
    }
}
