package org.woowz.wmlt;

import net.minecraftforge.fml.common.Mod;

import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.woowz.wml.lib.WoowzLib;
import org.woowz.wml.lib.objects.WMLMod;

@Mod(Wmlt.MODID)
public class Wmlt {

    public static final String MODID = "wmlt";

    public Wmlt() {
        WMLMod mod_info = new WMLMod(MODID, this, FMLJavaModLoadingContext.get());
        WoowzLib.CreateMod(mod_info);
    }
}
