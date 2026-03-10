public class legocontainercalculator {
    public static void main(String[] args) {
        // Choose odd number between 50 and 100
        int amountOfBricksRuramai = 73;  // odd number
        System.out.println("1. Number of Lego bricks: " + amountOfBricksRuramai);

        // Choose even number between 5 and 10
        int containerCapacityRuramai = 8;  // even number
        System.out.println("2. Container capacity: " + containerCapacityRuramai + " bricks");

        // Calculate full containers
        int fullContainersRuramai = amountOfBricksRuramai / containerCapacityRuramai;
        System.out.println("3. Number of FULL containers: " + fullContainersRuramai);

        // Calculate remaining bricks (modulo)
        int remainingBricksRuramai = amountOfBricksRuramai % containerCapacityRuramai;
        System.out.println("4. Remaining bricks (not in full container): " + remainingBricksRuramai);

        // Calculate total containers needed (full + partial)
        int totalContainersRuramai = (remainingBricksRuramai > 0) ?
                fullContainersRuramai + 1 :
                fullContainersRuramai;
        System.out.println("5. Total containers needed (full + partial): " + totalContainersRuramai);

        // Additional calculation
        if (remainingBricksRuramai > 0) {
            System.out.println("6. The partially filled container has " + remainingBricksRuramai +
                    " bricks (needs " + (containerCapacityRuramai - remainingBricksRuramai) +
                    " more to be full)");
        }
    }
}
