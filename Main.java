public class Main {
    public static void main(String[] args) {
        int[] numbers = {7, 3, 12, 5, 9, 1};

        int sum = 0;
        int max = numbers[0];
        int min = numbers[0];

        for (int n : numbers) {
            sum += n;
            if (n > max) {
                max = n;
            }
            if (n < min) {
                min = n;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Numbers: " + java.util.Arrays.toString(numbers));
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
        System.out.println("Factorial of 5: " + factorial(5));
    }

    static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
