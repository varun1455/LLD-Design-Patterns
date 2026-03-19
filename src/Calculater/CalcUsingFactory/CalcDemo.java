package Calculater.CalcUsingFactory;

import java.util.Scanner;

public class CalcDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        Execute obj1 = CalculaterFactory.createCalc("add");
        obj1 = CalculaterFactory.createCalc("multiply");
        System.out.println(obj1.execute(a,b));


    }
}
