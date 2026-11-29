// Access Modifiers: Public, private and protected.
// a. Public
// - Accessible from anywhere in the application.
// - Can be accessed from the same class, different classes, and different packages.
// b. Private
// - Accessible only within the same class.
// - Used to protect data from direct access outside the class.
// - Commonly used in data encapsulation.
// c. Protected
// - Accessible within the same package.
// - Also accessible in subclasses, even if those subclasses belong to different packages.

// Data Encapsulation: It means wrapping variables and methods into a single unit (class) and restricting direct access to the data.
// We can use get and set methods to access and update the value of the private methods.

// In Java, we achieve data encapsulation mainly by:
// 1. Declaring class variables as private.
// 2. Providing public getter and setter methods to access and update those variables.

class Person{
    //	Public:
	//public int age;
    //void output(){
	//System.out.println("Age: "+age);
	//}
	
    // Private: Used for data encapsulation
	private int age;
	void setAge(int age){   // Updated the value
		this.age=age;       // first age is an instance variable of the current object and second age is the parameter of the setAge method.
	}
	int getAge(){			// Retrieves the value
		return age;
	}
}

public class b7_data_encapsulation {
    public static void main(String[] args) {
        Person obj = new Person();
        obj.setAge(23);
        System.out.println(obj.getAge());
    }
    
}
