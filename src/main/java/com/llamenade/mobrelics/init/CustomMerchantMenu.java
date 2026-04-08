package com.llamenade.mobrelics.init;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.monster.AbstractIllager;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

public class CustomMerchantMenu extends AbstractContainerMenu implements Merchant, MenuProvider {

    private final AbstractIllager illager;
    private final MerchantOffers offers;

    // Use ContainerData to sync data between server and client
    private final ContainerData data;

    public CustomMerchantMenu(int containerId, Inventory playerInventory, AbstractIllager illager, MerchantOffers offers) {
        super(MenuType.GENERIC_9x3, containerId);
        this.illager = illager;
        this.offers = offers;

        this.data = new ContainerData() {
            @Override
            public int get(int index) {
                return 0;  // You can store additional data here
            }

            @Override
            public void set(int index, int value) {
                // You can modify data based on player actions
            }

            @Override
            public int getCount() {
                return 1;  // The amount of data being synchronized
            }
        };


        // Send the offers to the client
        this.syncOffersToClient();
    }

    // Sync the merchant's offers to the client
    private void syncOffersToClient() {
        // Example of syncing offers
        // You can sync the merchant's offers or other related data
        for (MerchantOffer offer : offers) {
            // Sync data for each offer
        }
    }

    @Override
    public ItemStack quickMoveStack(Player pPlayer, int pIndex) {
        return null;
    }

    @Override
    public boolean stillValid(Player player) {
        // Ensure the player is within range and the illager is still alive
        return illager.isAlive() && player.distanceToSqr(illager) < 64.0D;
    }

    public Component getDisplayName() {
        return Component.literal("Custom Merchant");
    }

    @Override
    public void setTradingPlayer(@Nullable Player pTradingPlayer) {

    }

    @Override
    public @Nullable Player getTradingPlayer() {
        return null;
    }

    public MerchantOffers getOffers() {
        return offers;
    }

    @Override
    public void overrideOffers(MerchantOffers pOffers) {

    }

    @Override
    public void notifyTrade(MerchantOffer pOffer) {

    }

    @Override
    public void notifyTradeUpdated(ItemStack pStack) {

    }

    @Override
    public int getVillagerXp() {
        return 0;
    }

    @Override
    public void overrideXp(int pXp) {

    }

    @Override
    public boolean showProgressBar() {
        return false;
    }

    @Override
    public SoundEvent getNotifyTradeSound() {
        return null;
    }

    @Override
    public boolean isClientSide() {
        return false;
    }

    public ContainerData getData() {
        return data;
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int pContainerId, Inventory pPlayerInventory, Player pPlayer) {
        return new MerchantMenu(containerId, pPlayerInventory, this);
    }
}
