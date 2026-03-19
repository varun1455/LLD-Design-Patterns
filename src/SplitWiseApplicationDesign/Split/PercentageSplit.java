package SplitWiseApplicationDesign.Split;

import java.util.ArrayList;
import java.util.List;

public class PercentageSplit implements SplitStrategy{
    @Override
    public List<Splitter> calulateSplit(double amount, List<String> userIds, List<Double> values) {
        List<Splitter>splits = new ArrayList<>();

        for(int i=0; i<userIds.size(); i++){
            double splitPerUser = amount * values.get(i)/100;
            splits.add(new Splitter(userIds.get(i), splitPerUser));
        }

        return splits;

    }
}

