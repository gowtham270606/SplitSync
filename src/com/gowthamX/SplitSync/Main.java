package com.gowthamX.SplitSync;

import com.gowthamX.SplitSync.controller.ExpenseController;

public class Main {
    public static void main(String[] args) {
        ExpenseController controller = new ExpenseController();
        controller.start();
    }
}
