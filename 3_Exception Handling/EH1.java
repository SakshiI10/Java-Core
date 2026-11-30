// An exception is an unexpected event that occurs during program execution and interrupts the normal flow of the program.

// Keyword	Purpose
// 1. try	Contains code that might cause an exception
// 2. catch	Handles the exception
// 3. finally	Executes whether an exception occurs or not, in normal control flow
// 4. throw	Used to explicitly throw an exception
// 5. throws	Declares exceptions that a method may pass to its caller

// A. TRY AND CATCH
try {
    int result = 10 / 0;
} catch (ArithmeticException e) {
    System.out.println("Exception handled");
}

// B. finally
try {
    int result = 10 / 2;
} catch (ArithmeticException e) {
    System.out.println("Error occurred");
} finally {
    System.out.println("Finally block executed");
}

// C. throw
public class Main {
    public static void main(String[] args) {
        int age = 15;
        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }
    }
}

// D. throws
public static void check() throws IOException {
    // Code that may cause IOException
}

// Remember the difference:
// throw → actually throws an exception.
// throws → declares a possible exception.

// Types of Exceptions in Java
// 1. Checked Exceptions
// Checked exceptions are checked by the compiler.
// a. IOException
// b. SQLException
// c. FileNotFoundException

// 2. Unchecked Exceptions
// Unchecked exceptions occur at runtime and are subclasses of RuntimeException.
// a. ArithmeticException
// b. NullPointerException
// c. ArrayIndexOutOfBoundsException

// try-catch codes:
// Multiple catch blocks
public class Main {
    public static void main(String[] args) {
        try {
            int[] arr = {10, 20, 30};
            int result = 10 / 0;
            System.out.println(arr[5]);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error");
        }
    }
}

// 2. Nested try-catch
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Outer try");
            try {
                int result = 10 / 0;
            } catch (ArithmeticException e) {
                System.out.println("Inner catch");
            }
            System.out.println("After inner catch");
        } catch (Exception e) {
            System.out.println("Outer catch");
        }
    }
}

// 3. Custom Exception
public class Main {
    static void checkMarks(int marks) throws InvalidMarksException {
        if (marks < 0) {
            throw new InvalidMarksException("Marks cannot be negative");
        }
        System.out.println("Valid marks");
    }

    public static void main(String[] args) {
        try {
            checkMarks(-10);
        } catch (InvalidMarksException e) {
            System.out.println(e.getMessage());
        }
    }
}