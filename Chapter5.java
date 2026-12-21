public class Chepter5 {
    public class RecursionExamples {

        // 1. Sum of Natural Numbers
        public static int sum(int n) {
            if (n == 0) {
                return 0;
            }
            return n + sum(n - 1);
        }

        // 2. Factorial
        public static int factorial(int n) {
            if (n == 0 || n == 1) {
                return 1;
            }
            return n * factorial(n - 1);
        }

        // 3. Total IP Addresses
        public static long power(int n) {
            if (n == 0) {
                return 1;
            }
            return 2 * power(n - 1);
        }

        // 4. Sum of Array Elements
        public static int sumArray(int[] arr, int n) {
            if (n == 0) {
                return 0;
            }
            return arr[n - 1] + sumArray(arr, n - 1);
        }

        // 5. Direct Recursion
        public static void countdown(int n) {
            if (n == 0) {
                return;
            }
            System.out.println(n);
            countdown(n - 1);
        }

        // 6. Indirect Recursion
        public static void methodA(int n) {
            if (n <= 0) {
                return;
            }
            System.out.println("A: " + n);
            methodB(n - 1);
        }

        public static void methodB(int n) {
            if (n <= 0) {
                return;
            }
            System.out.println("B: " + n);
            methodA(n - 1);
        }

        // 7. Fibonacci
        public static int fibonacci(int n) {
            if (n == 0) {
                return 0;
            }
            if (n == 1) {
                return 1;
            }
            return fibonacci(n - 1) + fibonacci(n - 2);
        }

        // Main Method
        public static void main(String[] args) {

            System.out.println("Sum = " + sum(4));

            System.out.println("Factorial = " + factorial(5));

            System.out.println("IP Addresses = " + power(8));

            int[] numbers = {10, 20, 30, 40, 50};

            System.out.println("Array Sum = "
                    + sumArray(numbers, numbers.length));

            System.out.println("Countdown:");
            countdown(5);

            System.out.println("Indirect Recursion:");
            methodA(4);

            System.out.println("Fibonacci = " + fibonacci(5));
        }
    }

}
