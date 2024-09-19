package org.woowz.wml.lib.objects;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public class WMLMod {
    /*Айди мода*/
    public String id = "";

    /*Скрипт мода*/
    public Object mod_class;

    /*Центр мода*/
    public FMLJavaModLoadingContext mod;

    /*Центр ивентов*/
    public IEventBus bus;

    public WMLMod(String id_, Object mod_class_, FMLJavaModLoadingContext mod_){
        this.id = id_;
        this.mod_class = mod_class_;
        this.mod = mod_;
        this.bus = this.mod.getModEventBus();
    }
}
