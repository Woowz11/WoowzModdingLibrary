package org.woowz.wml.tests;

import org.woowz.wml.lib.Items;
import org.woowz.wml.lib.WoowzLib;
import org.woowz.wml.lib.objects.WMLItem;

public class Test {
    /*Выполнить определённый тест*/
    public static final boolean RunTest = true;

    public static void RunTests(){
        /*

        Фикс этой параши

         */
        WoowzLib.SelectModification("wml");

        WMLItem testitem = new WMLItem("test","hi");
        Items.AddItemToRegister(testitem);

        WoowzLib.SelectModification("wml2");

        WMLItem testitem2 = new WMLItem("test2","hi");
        Items.AddItemToRegister(testitem2);

        WoowzLib.SelectModification("minecraft");

        WMLItem testitem3 = new WMLItem("test3","hi");
        Items.AddItemToRegister(testitem3);
    }
}
