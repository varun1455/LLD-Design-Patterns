package Calculater.CalcUsingStrategy;

public class Subtraction implements Execute {
    @Override
    public int execute(int a, int b) {
        if(a>b) return a-b;
        else return b-a;
    }
}
