package br.com.safezap.util;

import java.util.regex.*;

public class LinkExtractor {

    public static String extract(String message){
        Pattern pattern = Pattern.compile("(https?://\\S+)");
        Matcher matcher = pattern.matcher(message);

        if (matcher.find()) {
            return matcher.group(1);
        }

        return null;
    }
}
