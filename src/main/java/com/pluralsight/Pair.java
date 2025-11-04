package com.pluralsight;

public class Pair<T> {
    private T leftThing;
    private T rightThing;

    public T getLeftThing() {
        return leftThing;
    }

    public void setLeftThing(T leftThing) {
        this.leftThing = leftThing;
    }

    public T getRightThing() {
        return rightThing;
    }

    public void setRightThing(T rightThing) {
        this.rightThing = rightThing;
    }

    public Pair(T leftThing, T rightThing) {
        this.leftThing = leftThing;
        this.rightThing = rightThing;
    }

    @Override
    public String toString() {
        return "Pair{" +
                "leftThing=" + leftThing +
                ", rightThing=" + rightThing +
                '}';
    }


    public void swap(){
        T temp = leftThing;
        leftThing = rightThing;
        rightThing = temp;
    }
}
