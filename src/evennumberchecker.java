public class evennumberchecker {
    public static void main(String[] args) {
        // Generate random number between 50 and 100
        int randomNumber = (int) (Math.random() * 100) + 1;
        System.out.println("1. Generated random number: " + randomNumber);

        // Check if number is even or odd using modulo operator
        if (randomNumber % 2 == 0) {
            System.out.println("2. The number " + randomNumber + " is EVEN (modulo 2 = 0)");
        } else {
            System.out.println("2. The number " + randomNumber + " is ODD (modulo 2 = 1)");
        }

        // Additional information about modulo operation
        System.out.println("3. Modulo operation result: " + randomNumber + " % 2 = " + (randomNumber % 2));
    }
}
