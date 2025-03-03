package org.woowz.wml.lib.objects;

import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class WMLMod {
    /*Айди мода*/
    public String id = "";

    /*Скрипт мода*/
    public Object mod_class;

    /*Центр мода*/
    public FMLJavaModLoadingContext mod;

    /*Центр ивентов*/
    public IEventBus bus;

    /*Ивенты*/
    public Map<String, Consumer<? extends Event>> events = new HashMap<>();

    public WMLMod(String id_, Object mod_class_, FMLJavaModLoadingContext mod_){
        this.id = id_;
        this.mod_class = mod_class_;
        this.mod = mod_;
        this.bus = this.mod.getModEventBus();
    }

    /*Добавить ивент в мод*/
    public <T extends Event> void AddEvent(String event_id,Consumer<T> event){
        events.put(event_id,event);
    }
}
