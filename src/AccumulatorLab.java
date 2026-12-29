public class AccumulatorLab {
    public static void main(String[] args) {
        int sum = 0;         
        int product = 0;
        int count = 0;
        int i = 0;
         // 1. In src/AccumulatorLab.java add 1 to 100 with a for loop and a sum. Expect 5050.
            for (i = 1; i <= 100; i++) {
                sum += i;
            }
            System.out.println("The sum of 1 to 100 is: " + sum);
         // 2. Compute 10 factorial with a product accumulator that starts at 1. Expect 3628800.
            for (i = 1; i <= 10; i++) {
                product *= i;
            }
            System.out.println("The product of 10 factorial is: " + product);
        
         // 3. Use a while loop to find the first n where n factorial passes 1,000,000. Expect 10.
            i = 1;
            product = 0;
            while (product < 1000000) {
                if (product == 0)  product = i;
                product *= i;
                i++;
            }
            System.out.println("The first n where n factorial passes 1,000,000 is: " + (i - 1));
         // 4. Count how many numbers from 1 to 500 are divisible by both 3 and 7. Expect 23.
         for (i = 1; i <= 500; i++) {
                if (i % 3 == 0 && i % 7 == 0) {
                    count++;
                }
            }
            System.out.println("The count of numbers from 1 to 500 that are divisible by both 3 and 7 is: " + count);
         // 5. Build the String 123456789 with a String accumulator, then commit and push.
         for (i = 1; i <= 9; i++) {
                System.out.print(i);
            }
    }
}
