package SplitWiseApplicationDesign.Split;

import java.util.List;

public interface SplitStrategy {
    //Total Amount have to split in among users, values define percentage have to pay or exact value have to pay
    public List<Splitter> calulateSplit(double amount, List<String>userIds, List<Double>values);

}
