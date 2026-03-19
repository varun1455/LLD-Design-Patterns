package Calculater.CalcUsingStrategyplusFactory;

public class SubtractionStrategy implements ExecuteStrategy{
    @Override
    public int mathematicalCalc(int a, int b) {
        return (a > b) ? (a - b) : (b - a);
    }
}
