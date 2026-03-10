public class marsweight {
    public static void main(String[] args) {
        // Declare all variables at the top
        float earthWeightRuramai= 80.0f;  // Example weight in kg
        float marsGravityPercentRuramai = 0.38f;
        float marsWeightFloatRuramai;
        double marsWeightDoubleRuramai;
        int marsWeightIntRuramai;
        char marsWeightCharRuramai;
        int finalIntRuramai;

        // Calculate weight on Mars (float)
        marsWeightFloatRuramai = earthWeightRuramai * marsGravityPercentRuramai;
        System.out.println("1. Weight on Mars (float): " + marsWeightFloatRuramai + " kg");

        // Assign to double variable
        marsWeightDoubleRuramai = marsWeightFloatRuramai;
        System.out.println("2. Weight on Mars (double): " + marsWeightDoubleRuramai + " kg");

        // Print double with 4 decimal places
        System.out.printf("3. Weight on Mars (double with 4 decimal places): %.4f kg%n", marsWeightDoubleRuramai);

        // Cast double to int
        marsWeightIntRuramai = (int) marsWeightDoubleRuramai;
        System.out.println("4. Weight on Mars (int - after casting from double): " + marsWeightIntRuramai + " kg");

        // Cast int to char
        marsWeightCharRuramai = (char) marsWeightIntRuramai;
        System.out.println("5. Weight on Mars as char: '" + marsWeightCharRuramai + "' (ASCII value: " + (int) marsWeightCharRuramai + ")");

        // Do math operation on char and assign to new int
        finalIntRuramai = marsWeightCharRuramai + 10;  // Adding 10 to ASCII value
        System.out.println("6. After adding 10 to char value: " + finalIntRuramai);
    }
}
