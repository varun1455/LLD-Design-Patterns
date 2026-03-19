package Calculater.CalcUsingStrategy;

public class Multiplication implements Execute {
    @Override
    public int execute(int a, int b) {
        return a*b;
    }
}
