package com.company;

public class STRING_HEAP {
    public static void main(String[] args) {
        String x = "ram";
        String a  = new String( "ram");
        String b  = new String( "ram");
        String c  = "ram";

        System.out.println(a == x);
        System.out.println(a == b);
        System.out.println(x == c);

    }
}
