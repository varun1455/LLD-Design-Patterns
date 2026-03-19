package Calculater.CalcUsingStrategyplusFactory;

import java.util.Scanner;

public class CalcStrategyPlusFactoryDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        String action = sc.next();
        Context context = new Context();
        ExecuteStrategy executeStrategy = CalcFactory.selectedStrategy(action);
//        executeStrategy.mathematicalCalc(a,b);
        context.setExecuteStrategy(executeStrategy);
        System.out.println(context.executeMathematicalCalc(a,b));



    }
}
