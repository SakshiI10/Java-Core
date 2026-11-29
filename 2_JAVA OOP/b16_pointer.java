// Java does not allow programmers to directly access or manipulate memory addresses.
// Instead, Java uses object references.

class Person {
    int age = 23;
}

public class b16_pointer {
    public static void main(String[] args) {
        Person obj = new Person();
        System.out.println(obj.age);
    }
}

// Here:
// - new Person() creates an object in heap memory.
// - obj is a reference variable. It refers to the created Person class object.
// - We use obj.age to access its variable.