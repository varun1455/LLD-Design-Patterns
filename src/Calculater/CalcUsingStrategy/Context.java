package Calculater.CalcUsingStrategy;


public class Context {
    private Execute ex;

    public void setStrategy(Execute ex){
        this.ex = ex;
    }

    public int executeStrategy(int a, int b){
        return ex.execute(a, b);
    }
}
