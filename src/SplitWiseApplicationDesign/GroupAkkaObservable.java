package SplitWiseApplicationDesign;

import SplitWiseApplicationDesign.Split.SplitManagerFactory;
import SplitWiseApplicationDesign.Split.SplitType;
import SplitWiseApplicationDesign.Split.Splitter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupAkkaObservable {

    private User getUserbyUserId(String userId){
        User user = null;
        for(User member:members){
            if(member.userId.equals(userId)){
                user = member;
            }

        }
        return user;
    }
    public static int nextgroupId = 0;
    public String groupId;
    public String groupName;
    public List<User> members;
    public Map<String, Map<String, Double>>groupBalances;
    public Map<String, Expense> groupExpenses;

    public GroupAkkaObservable(String groupName){
        this.groupId = "group" + (++nextgroupId);
        this.groupName = groupName;
        this.members = new ArrayList<>();
        this.groupBalances = new HashMap<>();
        this.groupExpenses = new HashMap<>();
    }


    public void addMember(User user){
        members.add(user);
        groupBalances.put(user.userId, new HashMap<>());
    }
    public void removeMember(String userId){


        ///  removing user from group
        members.removeIf(member-> member.userId.equals(userId));

        ///  removing user from group balances
        groupBalances.remove(userId);

        /// removing user from other members balances of group
        for(Map.Entry<String, Map<String, Double>>memberbalance: groupBalances.entrySet() ){
            memberbalance.getValue().remove(userId);
        }

    }

    public void notifyMembers(String message){
        for(IObserver observer: members){
            observer.update(message);
        }
    }

    ///  is user part of group or not
    public boolean isMember(String userId){
        return groupBalances.containsKey(userId);
    }


    public boolean userCanLeaveGroup(String userId){
        if(!isMember(userId)){
            throw new RuntimeException("user is already not part of group");
        }
        Map<String, Double> userBalanceSheet = groupBalances.get(userId);
        for(Map.Entry<String, Double> bs: userBalanceSheet.entrySet()){
            if(Math.abs(bs.getValue())>0.01) return false;
        }
        return true;
    }




    public void updateGroupBalance(String fromUserId, String toUserId, double amt){

//        System.out.println(fromUserId + " " + toUserId + " " + amt);

        /// Adding the ToUserId ->who have to pay to -> FromUserId in map of FromUserId
        ///also check that ToUserId is existing already then add with existing amount there
        groupBalances.get(fromUserId).put(toUserId,
                groupBalances.get(fromUserId).getOrDefault(toUserId, 0.0) + amt);

        /// Adding the FromUserId -> who will receive from -> toUserId in map of ToUserId
        ///  and check that FromUserID is existing already then subtract with existing amount there
        groupBalances.get(toUserId).put(fromUserId,
                groupBalances.get(toUserId).getOrDefault(fromUserId, 0.0) - amt);


        ///  remove the user if the balance is 0
        if(Math.abs(groupBalances.get(fromUserId).get(toUserId))<0.01){
            groupBalances.get(fromUserId).remove(toUserId);
        }
        if(Math.abs(groupBalances.get(toUserId).get(fromUserId))<0.01){
            groupBalances.get(toUserId).remove(fromUserId);
        }


    }



    public boolean addExpense(String desc, double amt, String paidByUserId, List<String>involvedUsers, SplitType splitType, List<Double>splitValues){
        if(!isMember(paidByUserId)){
            throw new RuntimeException("user is not part of group");
        }

        for(String userId : involvedUsers) {
            if (!isMember((userId))) {
                throw new RuntimeException("user is not part of this group");
            }
        }


            /// Creating split amount for each member of group
            List<Splitter> splits = SplitManagerFactory.getSplitStrategy(splitType).calulateSplit(amt, involvedUsers, splitValues);

            ///  creating and adding expense in group expenses.
            Expense expense = new Expense(desc, amt, paidByUserId, splits, groupId );
            groupExpenses.put(expense.expenseId, expense);

            for(Splitter split : splits){
                if(!split.userid.equals(paidByUserId)){
                    updateGroupBalance(paidByUserId, split.userid, split.amount);
                }
            }

        System.out.println("\n=========== Sending Notifications ====================");
        String paidByName = getUserbyUserId(paidByUserId).name;
        notifyMembers("New expense added: " + desc + " " + amt + ")");
    return true;
    }

    public boolean addExpense(String description, double amount, String paidByUserId,
                              List<String> involvedUsers, SplitType splitType) {
        return addExpense(description, amount, paidByUserId, involvedUsers, splitType, new ArrayList<>());
    }


    public void settlePayment(String fromUserId, String toUserId){

            double pay = groupBalances.get(fromUserId).get(toUserId);
            if(!isMember(fromUserId) || !isMember(toUserId)){
                System.out.println("user is not part of group");
                return;
            }
            updateGroupBalance(fromUserId, toUserId, pay);
            String fromName = getUserbyUserId(fromUserId).name;
            String toName = getUserbyUserId(toUserId).name;

            notifyMembers("Settlement done in " + groupName + " " +  fromName + " settled " + pay + " with " + toName );

    }


    public void showGroupBalances() {
        System.out.println("\n=== Group Balances for " + groupName + " ===");
//        DecimalFormat df = new DecimalFormat("#.##");

        for (Map.Entry<String, Map<String, Double>> pair : groupBalances.entrySet()) {
//            System.out.println(groupBalances.size());
            String memberId = pair.getKey();
            System.out.println(memberId + " member id at each iteration");
            String memberName = getUserbyUserId(memberId).name;
            System.out.println(memberName + " user name at each iteration");

            System.out.println(memberName + "'s balances in group:");

            Map<String, Double> userBalances = pair.getValue();
            if (userBalances.isEmpty()) {
                System.out.println("  No outstanding balances");
            }
            else {
                for (Map.Entry<String, Double> userBalance : userBalances.entrySet()) {
                    String otherMemberUserId = userBalance.getKey();
                    String otherName = getUserbyUserId(otherMemberUserId).name;

                    double balance = userBalance.getValue();
                    if (balance > 0) {
                        System.out.println("  have to collect from " + otherName + " : " + balance);
                    } else {
                        System.out.println("  have to pay to " + otherName + " : " + balance);
                    }
                }
            }
        }
    }





}
