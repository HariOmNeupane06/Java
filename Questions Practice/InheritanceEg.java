/*
Write a Java program to create a parent class called Animal.

Requirements:
1. Create an instance variable name.
2. Create a method eat() that prints "Animal is eating".
3. Create a child class called Dog that inherits the Animal class.
4. Create a method bark() that prints "Dog is barking".
5. Create an object of Dog and call both eat() and bark() methods.
*/

// Parent class

// import Animal.Dog;

class Animal {
    String name;

    public void eat() {
        System.out.println("Animal is eating");
    }}

    class Dog extends Animal {
        public void bark() {
            System.out.println("Dog is barking.");

        }
    }


public class InheritanceEg {
    public static void main(String[] args) {

        Dog a = new Dog();
        a.name =  "Tommy";
        a.eat();
        a.bark();

    }
}
