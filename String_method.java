package com.company;

import java.util.Locale;

public class String_method {
    public static void main(String[] args) {
        String a = "ram";  // can not modify
        String b = "vikas";
        String c  = "Ram";
        String d = "Ram";
        String e = "ram kumar    ";
        int f = 5;
         String g = "10";
        System.out.println(a.length());
        System.out.println( b.charAt(1));
        System.out.println(b.toUpperCase());  // get new string .
        System.out.println(b.equals(c));
        System.out.println(c.equalsIgnoreCase(d)); //space not ignore
        System.out.println(a.compareTo(b));
        System.out.println(e.substring(2,7));
        System.out.println(e.trim()); //remove space from front or back not in between.
        System.out.println(e.replace("kumar", "verma"));
        System.out.println(e.contains("kum"));
        System.out.println(String.valueOf(f));
        System.out.println(Integer.valueOf(g));

    }
}
