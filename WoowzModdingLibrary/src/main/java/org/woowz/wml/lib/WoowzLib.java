package org.woowz.wml.lib;

public class WoowzLib {
    /*Выбрать модификацию*/
    public static void SelectModification(String modid){
        Info.SelectedMod = modid;
        Items.AddItemsModification(modid);
    }
    /*Зарегестрировать предмет в мод*/

}
