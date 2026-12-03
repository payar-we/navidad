package com.navidad;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;

public final class ModItems {
    /** Daño total de la espada: 14 (1 base del jugador + 13 de la espada). */
    private static final double DANO_ESPADA_MODIFICADOR = 13.0;

    public static final Item REGALO_ESCUDO = register("regalo_escudo",
            new RegaloShieldItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));

    public static final Item CARAMELO_ESPADA = register("caramelo_espada",
            new CaramelSwordItem(new Item.Properties().rarity(Rarity.RARE).attributes(
                    SwordItem.createAttributes(Tiers.DIAMOND,
                            (int) (DANO_ESPADA_MODIFICADOR - Tiers.DIAMOND.getAttackDamageBonus()), -2.4f))));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(NavidadMod.MOD_ID, name), item);
    }

    public static void init() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(REGALO_ESCUDO);
            entries.accept(CARAMELO_ESPADA);
        });
    }

    private ModItems() {
    }
}
