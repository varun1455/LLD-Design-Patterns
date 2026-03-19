package Calculater.CalcUsingStrategyplusFactory;

public class Context {

    private ExecuteStrategy executeStrategy;

    public void setExecuteStrategy(ExecuteStrategy executeStrategy){
        this.executeStrategy = executeStrategy;
    }

    public int executeMathematicalCalc(int a, int b){
        return executeStrategy.mathematicalCalc(a, b);
    }
}
