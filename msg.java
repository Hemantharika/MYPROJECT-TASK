public class TestProgram {
    public static void main(String[] args) {
        System.out.println("Java environment is working!");

        // Simple logic check
        int expected = 10;
        int actual = addNumbers(4, 6);

        if (actual == expected) {
            System.out.println("Test Passed: Result is " + actual);
        } else {
            System.out.println("Test Failed: Expected " + expected + " but got " + actual);
        }
    }

    public static int addNumbers(int a, int b) {
        return a + b;
    }
}

