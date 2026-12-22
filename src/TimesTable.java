import java.util.Scanner;


public class TimesTable {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       System.out.print("What is n ");
       int n = in.nextInt();
        System.out.print("What is the limit ");
        int limit = in.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("-------");
            for (int z = 1; z <= 10; z *=n) {
                System.out.print(z + " ");
            }
            System.out.println();
        System.out.println("-------");
        for (int x = 10; x <= 10 && x > 0; x--) {
            System.out.print(x + " ");
        }
            System.out.println();
        System.out.println("-------");
        for (int j = 2; j <= limit; j+=2){
             System.out.print(j + " ");
        }
    }
}
