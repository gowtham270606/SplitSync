package com.gowthamX.SplitSync.controller;

import com.gowthamX.SplitSync.service.ExpenseService;
import com.gowthamX.SplitSync.util.ConsoleInput;
import com.gowthamX.SplitSync.view.CreateGroupView;
import com.gowthamX.SplitSync.view.ExpenseView;
import java.util.Scanner;
public class ExpenseController {
    private ExpenseService expenseService;
    private CreateGroupView createGroupView;
    private ExpenseView expenseView;
    public ExpenseController() {
        this.expenseService = new ExpenseService();
        this.createGroupView = new CreateGroupView();
        this.expenseView = new ExpenseView();
    }
    public void start() {
        while (true) {
            System.out.println("\n--- SplitSync Main Menu ---");
            System.out.println("1. Create Group");
            System.out.println("2. Select Group & Manage");
            System.out.println("3. Exit");
            int choice = ConsoleInput.readInt("Enter choice: ");

            switch (choice) {
                case 1:
                    String name = createGroupView.getGroupName();
                    expenseService.createGroup(name);
                    break;
                case 2:
                    manageGroup();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private void manageGroup() {
        if (expenseService.getGroups().isEmpty()) {
            System.out.println("No groups available. Create one first.");
            return;
        }

        System.out.println("Available Groups:");
        for (com.gowthamX.SplitSync.model.Group g : expenseService.getGroups()) {
            System.out.println(g.getGroupId() + ". " + g.getGroupName());
        }
        int groupId = com.gowthamX.SplitSync.util.ConsoleInput.readInt("Select Group ID: ");

        while (true) {
            expenseView.displayMenu();
            int choice = ConsoleInput.readInt("Enter choice: ");
            switch (choice) {
                case 1:
                    String memberName = createGroupView.getMemberName();
                    expenseService.addMember(groupId, memberName);
                    break;
                case 2:
                    String desc = com.gowthamX.SplitSync.util.ConsoleInput.readString("Description: ");
                    double amount = com.gowthamX.SplitSync.util.ConsoleInput.readDouble("Amount: ");
                    int memberId = com.gowthamX.SplitSync.util.ConsoleInput.readInt("Payer Member ID: ");
                    expenseService.addExpense(groupId, desc, amount, memberId);
                    break;
                case 3:
                    java.util.Map<com.gowthamX.SplitSync.model.Member, Double> balances = expenseService.calculateBalances(groupId);
                    System.out.println("Balances: " + balances);
                    break;
                case 4:
                    java.util.List<com.gowthamX.SplitSync.model.Settlement> settlements = expenseService.generateSettlements(groupId);
                    System.out.println("Settlements: " + settlements);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
