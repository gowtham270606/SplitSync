package com.gowthamX.SplitSync.model;

public class Settlement {
    private Member fromMember;
    private Member toMember;
    private double amount;

    public Settlement(Member fromMember, Member toMember, double amount) {
        this.fromMember = fromMember;
        this.toMember = toMember;
        this.amount = amount;
    }

    public Member getFromMember() {
        return fromMember;
    }

    public void setFromMember(Member fromMember) {
        this.fromMember = fromMember;
    }

    public Member getToMember() {
        return toMember;
    }

    public void setToMember(Member toMember) {
        this.toMember = toMember;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Settlement{" +
                "fromMember=" + fromMember.getMemberName() +
                ", toMember=" + toMember.getMemberName() +
                ", amount=" + amount +
                '}';
    }
}
