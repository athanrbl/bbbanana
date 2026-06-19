package rinkky.bbbanana;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.GlassBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.function.Function;

public class BananaItem {
    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Bbbanana.MOD_ID, name)); // Create the item key.
        Item item = itemFactory.apply(settings.registryKey(itemKey)); // Create the item instance.
        Registry.register(Registries.ITEM, itemKey, item); // Register the item.
        return item;
    }

    public static final ConsumableComponent HASTE_CONSUMABLE_COMPONENT = ConsumableComponents.food()
            // The duration is in ticks, 20 ticks = 1 second
            .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.HASTE, 60 * 20, 1), 1.0f))
            .build();
    public static final FoodComponent HASTE_COMPONENT = new FoodComponent.Builder().alwaysEdible().saturationModifier(0.6f).nutrition(2).build();

    public static final Item BANANA = register("banana", Item::new, new Item.Settings().rarity(Rarity.UNCOMMON).fireproof().food(new FoodComponent.Builder().saturationModifier(1.2f).nutrition(6).build()));
    public static final Item BANANA_SHAKE = register("banana_shake", Item::new, new Item.Settings().rarity(Rarity.UNCOMMON).fireproof().food(HASTE_COMPONENT, HASTE_CONSUMABLE_COMPONENT));
    public static final Item BANANA_BREAD = register("banana_bread", Item::new, new Item.Settings().rarity(Rarity.UNCOMMON).fireproof().food(new FoodComponent.Builder().saturationModifier(1.2f).nutrition(6).build()));

    public static final RegistryKey<ItemGroup> CUSTOM_ITEM_GROUP_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(Bbbanana.MOD_ID, "item_group"));
    public static final ItemGroup CUSTOM_ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(BananaItem.BANANA))
            .displayName(Text.translatable("itemGroup.bbbanana"))
            .build();


    public static void initialize() {

        // Register the group.
        Registry.register(Registries.ITEM_GROUP, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);

        // Register items to the custom item group.
        ItemGroupEvents.modifyEntriesEvent(CUSTOM_ITEM_GROUP_KEY).register(itemGroup -> {
            itemGroup.add(BananaItem.BANANA);
            itemGroup.add(BananaItem.BANANA_SHAKE);
            itemGroup.add(BananaItem.BANANA_BREAD);
        });
    }

}
