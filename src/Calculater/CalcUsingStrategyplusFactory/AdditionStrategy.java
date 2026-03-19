package Calculater.CalcUsingStrategyplusFactory;

public class AdditionStrategy implements ExecuteStrategy{
    @Override
    public int mathematicalCalc(int a, int b) {
        return a+b;
    }
}
