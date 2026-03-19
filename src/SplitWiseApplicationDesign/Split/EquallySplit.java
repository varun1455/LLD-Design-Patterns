package SplitWiseApplicationDesign.Split;

import java.util.ArrayList;
import java.util.List;

public class EquallySplit implements SplitStrategy{

    @Override
    public List<Splitter> calulateSplit(double amount, List<String> userIds, List<Double> values) {
        List<Splitter> splits = new ArrayList<>();
        int totalUsers = userIds.size();
        double splitAmt = amount/totalUsers;
        for(String userId : userIds){
            splits.add(new Splitter(userId, splitAmt));
        }
        return splits;
    }
}
