package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        IntegerPair pair1 = new IntegerPair(50,23);

        System.out.println(pair1);


        pair1.swap();

        System.out.println(pair1);

        System.out.println("----------------------------");
        //----------------------

        Person p1 = new Person("Matt", "C", 43);
        Person p2 = new Person("Jane", "D", 35);

        ObjectPair opair = new ObjectPair(p1, p2);

        System.out.println(opair);
        opair.swap();
        System.out.println(opair);

        Person leftP = (Person)opair.getLeftThing();
        leftP.HaveABirthday();


        //---------------------

        PersonPair pp = new PersonPair(p1, p2);
        pp.swap();
        System.out.println(pp.getLeftThing().getAge());


        Pair<Person> pp2 = new Pair<>(p1, p2);
        pp2.getLeftThing().HaveABirthday();

    }
}