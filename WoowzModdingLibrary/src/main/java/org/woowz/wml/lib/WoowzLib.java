package org.woowz.wml.lib;

import net.minecraft.network.chat.Component;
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
    public static void Print(Component text){Print(text.toString());}

    /*Написать предупреждение в консоль*/
    public static void Warn(String text, String id ){
        if(text.trim()==""){
            WoowzLib.Error("Отправляемое сообщение не может быть пустым! Warn(\""+text+"\")");
        }else {
            Console.Print(text + (id == "" ? "" : " | " + id), "warn");
        }
    }
    public static void Warn(String text){Warn(text,"");}
    public static void Warn(Component text, String id){Warn(text.toString(),id);}
    public static void Warn(Component text){Warn(text.toString());}

    /*Написать ошибку в консоль*/
    public static void Error(String text, String id){
        if(text.trim()==""){
            WoowzLib.Error("Отправляемое сообщение не может быть пустым! Error(\""+text+"\")");
        }else {
            Console.Print(text + (id == "" ? "" : " | " + id), "error");
        }
    }
    public static void Error(String text){Error(text,"");}
    public static void Error(Component text, String id){Error(text.toString(),id);}
    public static void Error(Component text){Error(text.toString());}

    /*Создать мод используя WoowzLib*/
    public static void CreateMod(WMLMod mod_info){
        String mod_id = mod_info.id.toLowerCase();
        Info.Mods.put(mod_id,mod_info);

        Events.InstallEvents(mod_info);

        Print("Модификация ["+mod_id+"] создана!");
    }
}
