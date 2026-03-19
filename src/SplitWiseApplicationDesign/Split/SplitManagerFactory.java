package SplitWiseApplicationDesign.Split;

public class SplitManagerFactory {

    public static SplitStrategy getSplitStrategy(SplitType type){
        switch(type){
            case EQUALLY -> {
                return new EquallySplit();
            }
            case EXACT -> {
                return new ExactSplit();
            }
            case PERCENTAGE -> {
                return new PercentageSplit();
            }
            default -> {
                return new EquallySplit();
            }
        }
    }
}
