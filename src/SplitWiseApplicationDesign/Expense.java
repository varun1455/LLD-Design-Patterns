package SplitWiseApplicationDesign;

import SplitWiseApplicationDesign.Split.Splitter;

import java.util.ArrayList;
import java.util.List;

public class Expense {

    public static int nextExpenseId = 0;
    public String expenseId;
    public String desc;
    public double amount;
    public String expensePaidByUserId;
    public List<Splitter> splits;
    public String groupId;

    public Expense(String desc, double amt, String paidByUserId,List<Splitter>splits, String groupId){
        this.expenseId = "expense" + (++nextExpenseId);
        this.desc = desc;
        this.amount = amt;
        this.expensePaidByUserId = paidByUserId;
        this.splits = splits;
        this.groupId = groupId;
    }



}


