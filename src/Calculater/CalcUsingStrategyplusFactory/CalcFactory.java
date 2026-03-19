package Calculater.CalcUsingStrategyplusFactory;

public class CalcFactory {
    public static ExecuteStrategy selectedStrategy(String type){
        CalcOperation calcOperation = CalcOperation.valueOf(type.toUpperCase());
        switch (calcOperation){
            case ADD: return new AdditionStrategy();
            case SUBTRACT: return new SubtractionStrategy();
            case MULTIPLY: return new MultiplicationStrategy();
            default: throw new IllegalArgumentException("Invalid input");
        }
    }
}
