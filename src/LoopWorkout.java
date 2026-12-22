public class LoopWorkout {
    public static void main(String[] args) {
        // 1. Print 1 through 20, then 20 through 1.
        // This loop runs 20 times.
        for (int number = 1; number <= 20; number++) {
            System.out.print(number + " ");
        }
        System.out.println();

        // This loop runs 20 times.
        for (int number = 20; number >= 1; number--) {
            System.out.print(number + " ");
        }
        System.out.println();

        // 2. Print multiples of 5 from 5 through 100.
        // This loop runs 20 times.
        for (int multiple = 5; multiple <= 100; multiple += 5) {
            System.out.print(multiple + " ");
        }
        System.out.println();

        // Print odd numbers from 1 through 19.
        // This loop runs 10 times.
        for (int odd = 1; odd <= 19; odd += 2) {
            System.out.print(odd + " ");
        }
        System.out.println();

        // 3. Print a Celsius-to-Fahrenheit table using a for loop.
        System.out.println("Celsius\tFahrenheit");
        // This loop runs 11 times.
        for (int celsius = 0; celsius <= 100; celsius += 10) {
            int fahrenheit = celsius * 9 / 5 + 32;
            System.out.println(celsius + "\t" + fahrenheit);
        }

        // 4. Rewrite the Celsius loop as a while loop.
        System.out.println("Celsius\tFahrenheit");
        int celsius = 0;
        // This loop runs 11 times.
        while (celsius <= 100) {
            int fahrenheit = celsius * 9 / 5 + 32;
            System.out.println(celsius + "\t" + fahrenheit);
            celsius += 10;
        }

        // The for loop reads better because initialize, test, and update are together.
    }
}
