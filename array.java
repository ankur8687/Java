package com.company;
import java.util.Scanner;
public class array {
    public static void main(String[] args){
//        int [] arry= {2,5,1,9,7,6,5};
////        for(int i=0; i<arry.length; i++){
////            System.out.println(arry[i]);
////        }
//        for(int element: arry){
//            System.out.println(element);
//        }
//        int [][] array = {{100,125,256},{456,479,985}};
//for(int i=0; i<array.length; i++){
//    for(int j=0; j<array[i].length; j++){
//        System.out.print(array[i][j] + " ");
//    }
//    System.out.println();
int [] arr = { 4,6,8,10};
int target = 18;
for (int i =0; i<arr.length; i++ ){
    for(int j =i+1; j<arr.length; j++){
        if(arr[i]+arr[j]== target){
            System.out.println( arr[i]+ arr[j]);
        }
        else{
            System.out.println("no match");
        }
    }
    }

}

    }

