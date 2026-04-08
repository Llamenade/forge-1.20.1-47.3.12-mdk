package com.llamenade.mobrelics.item.client;

import com.llamenade.mobrelics.item.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

import static com.llamenade.mobrelics.item.ModItems.WITCHSTAFF;

public class ClientSetup {
    public static void registerItemProperties() {
        // Use the item instance (WITCHSTAFF) instead of the class name (WitchStaffItem)
        ItemProperties.register(ModItems.WITCHSTAFF.get(), new ResourceLocation("witchstaff1"),
                (stack, level, entity, seed) -> {
                    // Check for the NBT tag "WitchStaff1" and return the appropriate value
                    return stack.hasTag() && stack.getTag().getBoolean("WitchStaff1") ? 1.0F : 0.0F;
                }
        );
    }
}
