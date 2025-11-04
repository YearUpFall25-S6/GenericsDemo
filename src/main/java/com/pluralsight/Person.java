package com.pluralsight;

public class Person implements Comparable<Person> {

    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                '}';
    }

    public void HaveABirthday(){
        this.age++;
    }

    @Override
    public int compareTo(Person o) {
       if( this.lastName.compareTo(o.lastName) == 0){
           return this.firstName.compareTo(o.firstName);
       }
       else {
           return this.lastName.compareTo(o.lastName);
       }
    }
}
