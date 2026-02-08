public class IT25102473Lab1Q5 {

    // Method to add two integers
    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    // Method to multiply two integers
    public static int multiply(int num1, int num2) {
        return num1 * num2;
    }

    // Method to square an integer (multiply by itself)
    public static int square(int num) {
        return num * num;
    }

    public static void main(String[] args) {
        // Expression 1: (3 * 4 + 5 * 7)^2
        // Logic:
        // 1. multiply(3, 4)
        // 2. multiply(5, 7)
        // 3. add the results of step 1 and 2
        // 4. square the result of step 3
        int result1 = square(add(multiply(3, 4), multiply(5, 7)));
        
        System.out.println("Expression 1 result: " + result1);

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        // Logic:
        // 1. add(4, 7) then square() it
        // 2. add(8, 3) then square() it
        // 3. add the results of the two squares together
        int result2 = add(square(add(4, 7)), square(add(8, 3)));
        
        System.out.println("Expression 2 result: " + result2);
    }
}