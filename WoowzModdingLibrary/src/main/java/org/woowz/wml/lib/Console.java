package org.woowz.wml.lib;

import com.mojang.logging.LogUtils;

import org.slf4j.Logger;

public class Console {
    public static Logger LOGGER =  LogUtils.getLogger();

    public static void Print(String text,String type){
        String resulttext = "[WML] "+text;
        switch (type) {
            case "info":
                LOGGER.info(resulttext);
                break;
            case "warn":
                LOGGER.warn(resulttext);
                break;
            case "error":
                LOGGER.error(resulttext);
                break;
        }
    }
}
