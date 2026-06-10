package com.gowthamX.SplitSync.view;

import com.gowthamX.SplitSync.util.ConsoleInput;

public class CreateGroupView {
    public String getGroupName() {
        return ConsoleInput.readString("Enter Group Name: ");
    }

    public String getMemberName() {
        return ConsoleInput.readString("Enter Member Name (or 'done' to finish): ");
    }
}
