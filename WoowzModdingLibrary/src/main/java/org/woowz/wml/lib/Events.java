package org.woowz.wml.lib;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import org.woowz.wml.lib.objects.WMLMod;

import java.util.Map;
import java.util.function.Consumer;

public class Events {
    /*Установка ивентов в моде*/
    public static void InstallEvents(WMLMod mod_info){
        MinecraftForge.EVENT_BUS.register(mod_info.mod_class);
        for (Map.Entry<String, Consumer<? extends Event>> entry : mod_info.events.entrySet()) {
            WoowzLib.Print("Ивент ["+entry.getKey()+":"+mod_info.id+"] добавлен!");
            mod_info.bus.addListener(entry.getValue());
        }
    }
}
