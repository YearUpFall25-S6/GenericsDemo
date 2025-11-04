package com.pluralsight;

import java.io.ObjectStreamException;

public class ObjectPair {
    private Object leftThing;
    private Object rightThing;


    public ObjectPair(Object leftThing, Object rightThing) {
        this.leftThing = leftThing;
        this.rightThing = rightThing;
    }

    public Object getLeftThing() {
        return leftThing;
    }

    public void setLeftThing(Object leftThing) {
        this.leftThing = leftThing;
    }

    public Object getRightThing() {
        return rightThing;
    }

    public void setRightThing(Object rightThing) {
        this.rightThing = rightThing;
    }

    @Override
    public String toString() {
        return "ObjectPair{" +
                "leftThing=" + leftThing +
                ", rightThing=" + rightThing +
                '}';
    }


    public void swap(){
        Object temp = leftThing;
        leftThing = rightThing;
        rightThing = temp;
    }
}
