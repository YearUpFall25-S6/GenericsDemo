package com.pluralsight;

public class IntegerPair {
    private int leftThing;
    private int rightThing;


    public IntegerPair(int leftThing, int rightThing) {
        this.leftThing = leftThing;
        this.rightThing = rightThing;
    }

    @Override
    public String toString() {
        return "IntegerPair{" +
                "leftThing=" + leftThing +
                ", rightThing=" + rightThing +
                '}';
    }


    public void swap(){
        int temp = leftThing;
        leftThing = rightThing;
        rightThing = temp;
    }
}
