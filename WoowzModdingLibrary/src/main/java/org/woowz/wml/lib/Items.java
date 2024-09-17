package org.woowz.wml.lib;

import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import org.woowz.wml.lib.objects.WMLItem;

import java.util.HashMap;
import java.util.Map;

public class Items {
    public static Map<String, DeferredRegister<Item>> MOD_ITEMS = new HashMap<>();

    public static void AddItemsModification(String modid){
        MOD_ITEMS.put(modid,DeferredRegister.create(ForgeRegistries.ITEMS, Info.ModID));
    }

    public static void AddItemToRegister(WMLItem item){
        MOD_ITEMS.get(Info.SelectedMod).register(item.id, () -> new Item(new Item.Properties()));
    }

    public static void Install(IEventBus event){
        for(Map.Entry<String,DeferredRegister<Item>> entry : MOD_ITEMS.entrySet()){
            entry.getValue().register(event);
        }
    }
}
