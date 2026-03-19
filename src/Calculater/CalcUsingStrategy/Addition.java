package Calculater.CalcUsingStrategy;

public class Addition implements Execute {
    @Override
    public int execute(int a, int b) {
        return a+b;
    }
}
