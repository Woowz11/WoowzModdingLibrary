package org.woowz.wml.lib;

import net.minecraftforge.common.MinecraftForge;
import org.woowz.wml.Wml;
import org.woowz.wml.lib.objects.WMLMod;

public class WoowzLib {

    /*Написать сообщение в консоль*/
    public static void Print(String text){
        if(text.trim()==""){
            WoowzLib.Error("Отправляемое сообщение не может быть пустым! Print(\""+text+"\")");
        }else {
            Console.Print(text, "info");
        }
    }

    /*Написать предупреждение в консоль*/
    public static void Warn(String text, String id ){
        if(text.trim()==""){
            WoowzLib.Error("Отправляемое сообщение не может быть пустым! Warn(\""+text+"\")");
        }else {
            Console.Print(text + (id == "" ? "" : " | " + id), "warn");
        }
    }
    public static void Warn(String text){Warn(text,"");}

    /*Написать ошибку в консоль*/
    public static void Error(String text, String id){
        if(text.trim()==""){
            WoowzLib.Error("Отправляемое сообщение не может быть пустым! Error(\""+text+"\")");
        }else {
            Console.Print(text + (id == "" ? "" : " | " + id), "error");
        }
    }
    public static void Error(String text){Error(text,"");}

    /*Создать мод используя WoowzLib*/
    public static void CreateMod(WMLMod mod_info){
        String mod_id = mod_info.id.toLowerCase();
        Info.Mods.put(mod_id,mod_info);

        MinecraftForge.EVENT_BUS.register(mod_info.mod_class);

        Print("Модификация ["+mod_id+"] создана!");
    }
}
