// Program 5
// javac si.java
// java si

import java.util.*;

class si {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        int p = sc.nextInt();

        System.out.print("Enter Rate: ");
        float r = sc.nextFloat();

        System.out.print("Enter Time: ");
        int t = sc.nextInt();

        float si = (p * r * t) / 100;

        System.out.println("Principal = Rs " + p);
        System.out.println("Rate = " + r);
        System.out.println("Time = " + t);
        System.out.println("Simple Interest = Rs " + si);
    }
}