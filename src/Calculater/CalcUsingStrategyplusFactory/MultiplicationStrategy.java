package Calculater.CalcUsingStrategyplusFactory;

public class MultiplicationStrategy implements ExecuteStrategy{
    @Override
    public int mathematicalCalc(int a, int b) {
        return a*b;
    }
}
