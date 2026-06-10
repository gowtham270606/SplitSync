package com.gowthamX.SplitSync.service;

import com.gowthamX.SplitSync.model.Expense;
import com.gowthamX.SplitSync.model.Group;
import com.gowthamX.SplitSync.model.Member;
import com.gowthamX.SplitSync.model.Settlement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExpenseService {
    private List<Group> groups = new ArrayList<>();
    private int nextGroupId = 1;
    private int nextMemberId = 1;
    private int nextExpenseId = 1;

    public void createGroup(String groupName) {
        for (Group group : groups) {
            if (group.getGroupName().equalsIgnoreCase(groupName)) {
                System.out.println("Error: Group with name '" + groupName + "' already exists.");
                return;
            }
        }
        groups.add(new Group(nextGroupId++, groupName));
        System.out.println("Group '" + groupName + "' created successfully.");
    }

    public void addMember(int groupId, String memberName) {
        Group group = findGroupById(groupId);
        if (group == null) return;

        for (Member member : group.getMembers()) {
            if (member.getMemberName().equalsIgnoreCase(memberName)) {
                System.out.println("Error: Member '" + memberName + "' already in group.");
                return;
            }
        }
        group.addMember(new Member(nextMemberId++, memberName));
    }

    public void addExpense(int groupId, String description, double amount, int memberId) {
        Group group = findGroupById(groupId);
        if (group == null) return;

        Member payer = null;
        for (Member member : group.getMembers()) {
            if (member.getMemberId() == memberId) {
                payer = member;
                break;
            }
        }

        if (payer == null) {
            System.out.println("Error: Member not found.");
            return;
        }

        group.addExpense(new Expense(nextExpenseId++, description, amount, payer));
    }

    private Group findGroupById(int groupId) {
        for (Group group : groups) {
            if (group.getGroupId() == groupId) return group;
        }
        System.out.println("Error: Group not found.");
        return null;
    }

    public Map<Member, Double> calculateBalances(int groupId) {
        Group group = findGroupById(groupId);
        if (group == null || group.getMembers().isEmpty()) return new java.util.HashMap<>();

        Map<Member, Double> balances = new java.util.HashMap<>();
        for (Member m : group.getMembers()) {
            balances.put(m, 0.0);
        }

        double totalExpense = 0;
        for (Expense e : group.getExpenses()) {
            totalExpense += e.getAmount();
            Member paidBy = e.getPaidBy();
            balances.put(paidBy, balances.get(paidBy) + e.getAmount());
        }

        double share = totalExpense / group.getMembers().size();
        for (Member m : group.getMembers()) {
            balances.put(m, balances.get(m) - share);
        }
        return balances;
    }

    public List<Settlement> generateSettlements(int groupId) {
        Map<Member, Double> balances = calculateBalances(groupId);
        List<Settlement> settlements = new ArrayList<>();

        List<Member> debtors = new ArrayList<>();
        List<Member> creditors = new ArrayList<>();

        for (Member m : balances.keySet()) {
            double bal = balances.get(m);
            if (bal < -0.01) debtors.add(m);
            else if (bal > 0.01) creditors.add(m);
        }

        int d = 0, c = 0;
        while (d < debtors.size() && c < creditors.size()) {
            Member debtor = debtors.get(d);
            Member creditor = creditors.get(c);
            double amountToPay = Math.min(-balances.get(debtor), balances.get(creditor));

            settlements.add(new Settlement(debtor, creditor, amountToPay));

            balances.put(debtor, balances.get(debtor) + amountToPay);
            balances.put(creditor, balances.get(creditor) - amountToPay);

            if (Math.abs(balances.get(debtor)) < 0.01) d++;
            if (Math.abs(balances.get(creditor)) < 0.01) c++;
        }
        return settlements;
    }

    public List<Group> getGroups() {
        return groups;
    }
}
