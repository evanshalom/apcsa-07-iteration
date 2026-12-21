public class LoopClinic {
    // A: should print 1 2 3 4 5 and stop
    public static void loopA() {
        int a = 1;
        while (a <= 5) {
            System.out.print(a + " ");
            a ++;
        }
        System.out.println();
    }

    // B: should print 1 2 3
    public static void loopB() {
        int b = 1;
        while (b <= 3) {
            System.out.print(b + " ");
            b++;
        }
        System.out.println();
    }

    // C: should print 1 to 10
    public static void loopC() {
        int c = 1;
        while (c <= 10) {
            System.out.print(c + " ");
            c++;
        }
        System.out.println();
    }

    // D: should print 10 down to 1
    public static void loopD() {
        int d = 10;
        while (d >= 1) {
            System.out.print(d + " ");
            d--;
        }
        System.out.println();
    }

    // Part 4: write loopPowers here. Print the powers of 2 below 1000: 1 2 4 8 ... 512
 public static void loopE() {
        int e = 10;
        while (e <= 1000) {
            System.out.print(e + " ");
            e = e * 2;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Loop A never stops. Run ONE loop at a time: remove the // in front of one call,
        // run it, then put the // back. (Ctrl+C stops a runaway program.)
        loopA();
        loopB();
        loopC();
        loopD();
        loopE();
    }
}
