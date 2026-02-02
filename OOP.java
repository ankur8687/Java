package com.company;

public class OOP {
      public static   class Animal{
          public  void  eat(){
              System.out.println("This animal can eat you");
          }
      };

      public static class Lion extends Animal{
          public void eat(){
              super.eat();
              System.out.println("Lion  can eat you");

          }
      };
      public static void main(String[] args){
          Animal lion = new Lion();
          lion.eat();
      }
}
