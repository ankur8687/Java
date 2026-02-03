package com.company;

public class Method {

    public static void main(String[] args) {
        int[] arr = {2,6,9,6};
        sumofarray(arr);

        int a ,b,c;
        a=1;
        b=2;
        c=3;
        sum(a,b);
        sum(a,b,c);
        sum(b,c);
    }
    public static void  sumofarray(int[] arr){
        int res = 0;
        for( int i : arr){
            res+=i;
        }
        System.out.println(res);
    }
    public static void sum(int a , int b){
        int res = a+b;
        System.out.println(res);
    }
    public static void sum(int a,int b, int c){
        int res = a+b+c;
        System.out.println(res);
    }

    //same name of method but different signature
    public static void sum(float b, float c){
        float res = b+c;
        System.out.println(res);
    }
}
