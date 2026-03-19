package Calculater.CalcUsingFactory;


public class CalculaterFactory {
    public static Execute createCalc(String action){
        Operation o = Operation.valueOf(action.toUpperCase());
        switch (o){
            case ADD : return new Addition();
            case MULTIPLY: return new Mulitplication();
            case SUBTRACT: return new Subtraction();
            default: throw new IllegalArgumentException("Invalid input");
        }
    }
}
