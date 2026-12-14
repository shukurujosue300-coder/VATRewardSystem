package rw.rra.vatreward.application.console;

import java.util.HashMap;
import java.util.Map;
public class Messages {
    static Map <String, String[]> msg = new HashMap<>() ;
    private static void add(String key, String rw, String en, String fr) {
    msg.put(key, new String[]{rw, en, fr});
}

        public static String get(String key, int lang) {
        return msg.get(key)[lang];
    }
    static{
        add("lang","kinyarwanda","english","french");
        add("greeting","Muraho","Hello","Bonjour");
    }


    
}
