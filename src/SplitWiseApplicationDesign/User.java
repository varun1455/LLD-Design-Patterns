package SplitWiseApplicationDesign;

import java.util.HashMap;
import java.util.Map;

public class User implements IObserver{

    public static int nextUserId = 0;
    public String name;
    public String email;
    public String userId;

    /// list of other users and their money which user have to take them from or have to pay them.
    public Map<String, Double> balances;


    public User(String name, String email){
        this.userId = "user" + (++nextUserId);
        this.name = name;
        this.email = email;
        this.balances = new HashMap<>();
    }

    public void updateBalance(String otherUserId, Double amt){
        /// balances.getOrDefault(otherUserId) -> get the existing amount and add amt with it
        ///  otherwise take default value 0 and add amt with it
        balances.put(otherUserId, balances.getOrDefault(otherUserId, 0.0) + amt);

        ///  if the pending balance becomes less than 0.01 remove that user from the list
        if(Math.abs(balances.get(otherUserId))<0.01){
            balances.remove(otherUserId);
        }

    }

    @Override
    public void update(String msg) {
        System.out.println("[NOTIFICATION to " + name + "]: " + msg);
    }


    ///  total money user have to pay to other users
    public double totalAmountDue(){

        double total = 0.0;
        for(Map.Entry<String, Double>balance: balances.entrySet()){
            if(balance.getValue()<0.01){
                total += Math.abs(balance.getValue());
            }
        }
        return total;
    }

    ///  total money which user have to collect from other users
    public double totalMoneyOwed(){
        double total = 0.0;
        for(Map.Entry<String, Double>balance: balances.entrySet()){
            if(balance.getValue()>0.01){
                total += balance.getValue();
            }
        }
        return total;
    }
}
