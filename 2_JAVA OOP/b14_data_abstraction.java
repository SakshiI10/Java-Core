// Abstraction means hiding implementation details and showing only the essential features to the user.

// An abstract method is a method declared without a body. It allows a child class to provide its own implementation.

// Java provides two main ways to achieve abstraction:
// Abstract Class: Achieved using the abstract keyword.
// Interface: Achieved using the interface keyword.

// An abstract class can contain:
// 1. Abstract methods (methods without a body)
// 2. Concrete methods (methods with a body)
// 3. Variables
// 4. Constructors

abstract class Person {
    abstract void show();

    Person() {
        System.out.println("Parent Constructor");
    }
}

// You must define all the abstract method in the child class compulsorily so as
// to call the method.
class Student extends Person {
    Student() {
        super(); // To call the constructor of the abstract class you must call the super().
        System.out.println("Child Constructor");
    }

    public void show() {
        System.out.println("Child class");
    }
}

public class b14_data_abstraction {
    // Person obj=new Person(); // Can't create object of abstract class
    public static void main(String[] args) {
        Student obj = new Student();
        obj.show();
    }
}
