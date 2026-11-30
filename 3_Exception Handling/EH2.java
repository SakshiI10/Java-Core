// One-line rule: When an exception is not handled by a catch block, the remaining statements in that try block are skipped, and the exception propagates to the next matching handler.\

try {
    System.out.println("Outer try");
    try {
        int result = 10 / 0;
    } catch (NullPointerException e) {
        System.out.println("Inner catch");
    }
    System.out.println("After inner catch");
} catch (Exception e) {
    System.out.println("Outer catch");
}
