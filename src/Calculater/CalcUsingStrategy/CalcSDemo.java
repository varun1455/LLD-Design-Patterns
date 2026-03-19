package Calculater.CalcUsingStrategy;

import java.util.Scanner;

public class CalcSDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Context context = new Context();
        int a = sc.nextInt();
        int b = sc.nextInt();
        context.setStrategy(new Multiplication());
        context.setStrategy(new Addition());
        System.out.println(context.executeStrategy(a,b));
    }
}
