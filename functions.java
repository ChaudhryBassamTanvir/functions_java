package functions;

import java.util.Scanner;

public class functions {

    public static String myName(String name){
         System.out.println("My Name is " + name);
         return name;
    }


public static int addNumbers(int a, int b){
    return a+b;
}


public static int multiplyNumbers(int a, int b){
    return a*b;
}

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        myName( name);

int num1= sc.nextInt();
int num2= sc.nextInt();

System.out.println(" the sum of "+ num1 +"  + " + num2 +" is " + addNumbers(num1, num2));


int a1 = sc.nextInt();
int a2 = sc.nextInt();

System.out.println(" the multiplication of "+ a1 +"  x " + a2 +" is " + multiplyNumbers(a1, a2));

    }
}
