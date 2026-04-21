package br.com.safezap.util;

import java.util.HashMap;
import java.util.Map;

public class LinkAnalyzer {

    public static Map<String, Object> toAnalyze(String link) {
        Map<String, Object> result = new HashMap<>();
        int risk = 0;

        if(link.contains("bit.ly") ||  link.contains("tinyurl")){
            risk += 3;
            result.put("encurtado", true);
        }

        if(!link.startsWith("https"))   {
            risk += 2;
            result.put("encurtado", false);
        }

        if(link.contains("login") || link.contains("verify"))  {
            risk += 2;
            result.put("suspeito", true);
        }

        result.put("risco", risk);

        return result;
    }
}
