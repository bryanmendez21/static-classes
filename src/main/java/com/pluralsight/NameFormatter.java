package com.pluralsight;

import java.util.regex.Pattern;

public class NameFormatter {

    public static String format(String firstName, String lastName){
        return String.format("%s, %s",lastName,firstName);
    }
    public static String format(String prefix, String firstName, String middleName, String lastName, String suffix){
        return String.format("%s, %s %s %s, %s",prefix,firstName,middleName,lastName,suffix);

    }
    public static String format(String fullName){
        return "";
    }
}
