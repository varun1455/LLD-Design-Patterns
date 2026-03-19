package SplitWiseApplicationDesign;

import SplitWiseApplicationDesign.Split.SplitType;

import java.util.Arrays;
import java.util.List;

public class ClientModel {


    public static void main(String[] args) {
        SplitWise manager = SplitWise.getInstance();

        User user1 = manager.createUser("Aditya", "aditya@gmail.com");
        User user2 = manager.createUser("Rohit", "rohit@gmail.com");
        User user3 = manager.createUser("Manish", "manish@gmail.com");
        User user4 = manager.createUser("Saurav", "saurav@gmail.com");

        GroupAkkaObservable hostelGroup = manager.createGroup("Hostel Expenses");
        manager.addUserToGroup(user1.userId, hostelGroup.groupId);
        manager.addUserToGroup(user2.userId, hostelGroup.groupId);
        manager.addUserToGroup(user3.userId, hostelGroup.groupId);
        manager.addUserToGroup(user4.userId, hostelGroup.groupId);

        List<String> groupMembers = Arrays.asList(user1.userId, user2.userId, user3.userId, user4.userId);
        manager.addExpenseToGroup(hostelGroup.groupId, "Lunch", 1000.0, user1.userId, groupMembers, SplitType.EQUAL);

        List<String> dinnerMembers = Arrays.asList(user1.userId, user3.userId, user4.userId);
        List<Double> dinnerAmounts = Arrays.asList(200.0, 300.0, 200.0);
        manager.addExpenseToGroup(hostelGroup.groupId, "Dinner", 700.0, user3.userId, dinnerMembers,
                SplitType.EXACT, dinnerAmounts);

        manager.showGroupBalances(hostelGroup.groupId);

        manager.settlePaymentInGroup(hostelGroup.groupId, user1.userId, user4.userId);

//        manager.showUserbalance(user1.userId);
//        manager.showUserbalance(user2.userId);
//        manager.showUserbalance(user3.userId);
//        manager.showUserbalance(user4.userId);
    }


}
