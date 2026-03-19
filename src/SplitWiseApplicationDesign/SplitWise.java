package SplitWiseApplicationDesign;

import SplitWiseApplicationDesign.Split.SplitType;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SplitWise {
        private Map<String, User>usersMap;
        private Map<String, GroupAkkaObservable> groupsMap;
        private Map<String, Expense>expensesMap;

        private static SplitWise instance;

        private SplitWise(){
            this.usersMap = new HashMap<>();
            this.groupsMap = new HashMap<>();
            this.expensesMap = new HashMap<>();

        }

        public static SplitWise getInstance(){
            if(instance == null) return new SplitWise();
            else return instance;
        }

        /// user management
        public User createUser(String name, String email){
            User user = new User(name, email);
            usersMap.put(user.userId, user);
            System.out.println("User created: " + name + " (ID: " + user.userId + ")");
            return user;
        }

        public User getUser(String userId){
            return usersMap.get(userId);
        }

        public GroupAkkaObservable createGroup(String name){
            GroupAkkaObservable group = new GroupAkkaObservable(name);
            groupsMap.put(group.groupId, group);
            System.out.println("Group created: " + name + " (ID: " + group.groupId + ")");
            return group;
        }

        public GroupAkkaObservable getGroup(String groupId){
            return groupsMap.get(groupId);
        }

        public void addUserToGroup(String userId, String groupId){
            User user = getUser(userId);
            GroupAkkaObservable group = getGroup(groupId);

            if(user!=null && group!=null) group.addMember(user);
        }

        public boolean removeUserFromGroup(String userId, String groupId){
            GroupAkkaObservable group = getGroup(groupId);
            if(group==null) System.out.println("Group does not exist");
            User user = getUser(userId);
            if(user==null) System.out.println("User does not exist");
            assert group != null;
            boolean removeUser = group.userCanLeaveGroup(userId);
            if(removeUser) {
                assert user != null;
                System.out.println("User " + user.name + " Removed Successfully from group " + group.groupName);
            }
            return removeUser;
        }

        public void addExpenseToGroup(String groupId, String desc, double amount, String paidByUserId, List<String>involvedUsers, SplitType splitType,  List<Double>values){
            User user = getUser(paidByUserId);
            if(user==null) System.out.println("User does not exist");
            assert user != null;
            System.out.println(user.name + " having id " + paidByUserId + " has paid the bill " + amount);
            GroupAkkaObservable group = getGroup(groupId);
            if(group==null) System.out.println("Group does not exist");
            assert group != null;
            group.addExpense(desc, amount, paidByUserId, involvedUsers,splitType, values);

        }

    public void addExpenseToGroup(String groupId, String description, double amount,
                                  String paidByUserId, List<String> involvedUsers,
                                  SplitType splitType) {
        addExpenseToGroup(groupId, description, amount, paidByUserId, involvedUsers, splitType, new ArrayList<>());
    }

        public void settlePaymentInGroup(String groupId, String fromUserId, String toUserId){
            GroupAkkaObservable group = getGroup(groupId);
            if(group==null) System.out.println("Group does not exist");
            assert group != null;
            group.settlePayment(fromUserId, toUserId);
        }

        public void settleIndividualPayment(String fromUserId, String toUserId, double amt){
            User fromuser = getUser(fromUserId);
            User toUser = getUser(toUserId);
            if(fromuser!=null && toUser!=null){
                fromuser.updateBalance(toUserId, amt);
                toUser.updateBalance(fromUserId, amt);
            }
        }

        public void showUserbalance(String userId){
            User user = getUser(userId);
            if(user==null) System.out.println("User does not exist");
            assert user != null;
            System.out.println("\n=========== Balance for " + user.name +" ====================");
            System.out.println("Total Money user have to pay " + user.totalAmountDue());
            System.out.println("Total Money user owed " + user.totalMoneyOwed());

            System.out.println("Detailed balances:");
            for(Map.Entry<String, Double> map: user.balances.entrySet()){
                User otheruser = getUser(map.getKey());
                if(otheruser!=null){
                    if(map.getValue()>0){
                        System.out.println("  " + otheruser.name + " have to pay you: " + map.getValue());
                    }else{
                        System.out.println(" You have to pay  " + otheruser.name + "to " + Math.abs(map.getValue()));
                    }
                }
            }
        }


    public void showGroupBalances(String groupId) {
        GroupAkkaObservable group = getGroup(groupId);
        if (group == null) return;

        group.showGroupBalances();
    }





}
