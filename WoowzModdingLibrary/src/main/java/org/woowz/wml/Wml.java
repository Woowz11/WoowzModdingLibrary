package org.woowz.wml;

import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.woowz.wml.lib.Info;
import org.woowz.wml.lib.WoowzLib;
import org.woowz.wml.lib.objects.WMLMod;

@Mod(Wml.MODID)
public class Wml {

    public static final String MODID = Info.ModID;

    @SuppressWarnings("all") /*Игнорирование ошибки .get()*/
    public Wml() {
        WMLMod WmlMod = new WMLMod(MODID,this,FMLJavaModLoadingContext.get());

        WmlMod.AddEvent("test", this::Event_CreativeTabAdd);

        WoowzLib.CreateMod(WmlMod);
    }

    @SubscribeEvent
    public void Event_CreativeTabAdd(Event event){
        if (event instanceof CreativeModeTabEvent.BuildContents) {
            CreativeModeTabEvent.BuildContents event_info = (CreativeModeTabEvent.BuildContents) event;
            WoowzLib.Print(event_info.getTab().getDisplayName());
        }
    }
}
