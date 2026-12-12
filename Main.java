public class Main {
    public static void main(String[] args) {
        System.out.print("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}public class Main {
    public static void main(String[] args) {
        System.out.println("Hello from Jenkins pipeline!");

        System.out.println("Countdown:");
        for (int i = 5; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Even numbers from 1 to 10:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

        System.out.println("Done!");
    }
}
