// Program 4
// javac hcf.java
// java hcf

import java.util.*;

class hcf {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int x = a;
        int y = b;

        // Find HCF (GCD)
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        int hcf = x;

        // Find LCM
        int lcm = (a * b) / hcf;
        System.out.println("HCF = " + hcf);
        System.out.println("LCM = " + lcm);
    }
}