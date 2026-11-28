// Java Methods are blocks of code that perform a specific task. Methods are similar to functions and expose the behavior of objects. It must be declared within a class.

// <access_modifier> <static: keyword> <return_type> <method_name> ( list_of_parameters)
// {
//     //body
// }

public class b1_methods {
    // An instance method is a non-static method that belongs to an object (instance) of a class. We need to create an object of the class to call an instance method.
    public void printMessage() {
        System.out.println("Hello!");
    }

    // A static method belongs to the class and can be called without creating an
    // object of the class.
    static int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // Create an Object of the Method class
        // new b1_methods() = Creates an object.
        // obj = Variable that refers to that object.
        // So the object created by new b1_methods() is also called an instance of the b1_methods class.
        b1_methods obj = new b1_methods();

        // Calling the method
        obj.printMessage();

        // Call a method without creating object
        System.out.println(sum(4, 4));
    }
}
