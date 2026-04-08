package com.llamenade.mobrelics.event;

import com.llamenade.mobrelics.init.CustomMerchantMenu;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "mobrelics")
public class CustomInteractionHandler {

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        // Check if the entity is an Illager and the player is a server player
        if (event.getTarget() instanceof AbstractIllager && event.getEntity() instanceof ServerPlayer serverPlayer) {
            // Add custom trades
            MerchantOffers offers = createCustomOffers();

            // Open the trading menu with custom offers
            serverPlayer.openMenu(new CustomMerchantMenu(0, serverPlayer.getInventory(), (AbstractIllager) event.getTarget(), offers));

            // Cancel the default behavior (e.g., attacking)
            event.setCancellationResult(InteractionResult.SUCCESS);
            event.setCanceled(true);
        }
    }

    private static MerchantOffers createCustomOffers() {
        MerchantOffers offers = new MerchantOffers();
        offers.add(new MerchantOffer(new ItemStack(Items.EMERALD), new ItemStack(Items.STICK, 64), 10, 5, 0.05F));
        return offers;
    }
}
