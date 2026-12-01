//Write a Java program to create a class called Dog with instance variables
//  name and color. Implement a parameterized constructor that takes name and 
// color as parameters and initializes the instance variables.
//  Print the values of the variables.

public class Dog{

    String name, color;

    // parameterized constructor

    public  Dog(String name, String color) {
        this.name = name;
        this.color = color;

    }

    public static void main(String[] args) {
        Dog d = new Dog("Oscar", "White");
        System.out.println("dog name:- " + d.name);
        System.out.println("dog color:- " + d.color);

    }

}