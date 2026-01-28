package com.company;
import java.util.Scanner;
public class loop {
    public static void main(String[] args) {
        int a = 5;
        Scanner sc = new Scanner(System.in);
//        outer loop control number of row to be print i=1-5;
//        inner loop control number of column to be print (important j<=i;)
        for(int i=1; i<=a; i++){
            for(int j=1; j <= (a-i); j++){
                System.out.print(" ");
            }
            for(int star = 1; star <= i; star++){
                System.out.print("*");
            }
            System.out.println();
        }

   }
}