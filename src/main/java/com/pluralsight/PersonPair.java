package com.pluralsight;

public class PersonPair {
    private Person leftThing;
    private Person rightThing;

    public Person getLeftThing() {
        return leftThing;
    }

    public void setLeftThing(Person leftThing) {
        this.leftThing = leftThing;
    }

    public Person getRightThing() {
        return rightThing;
    }

    public void setRightThing(Person rightThing) {
        this.rightThing = rightThing;
    }

    public PersonPair(Person leftThing, Person rightThing) {
        this.leftThing = leftThing;
        this.rightThing = rightThing;
    }

    @Override
    public String toString() {
        return "PersonPair{" +
                "leftThing=" + leftThing +
                ", rightThing=" + rightThing +
                '}';
    }


    public void swap(){
        Person temp = leftThing;
        leftThing = rightThing;
        rightThing = temp;
    }
}
