package com.kiit.model;

public class Player {
    private String pName;
    private int pNo;

    public Player() {
    }

    public Player(String pName, int pNo) {
        this.pName = pName;
        this.pNo = pNo;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public int getpNo() {
        return pNo;
    }

    public void setpNo(int pNo) {
        this.pNo = pNo;
    }

    @Override
    public String toString() {
        return "Player{" +
                "pName='" + pName + '\'' +
                ", pNo=" + pNo +
                '}';
    }
}
