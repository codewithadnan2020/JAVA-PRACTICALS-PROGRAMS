// Program 1
// javac Average.java
// java Average

import java.util.*;

class Average {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int sum = 0, min = 0, max = 0;
        for (int i = 1; i <= 2; i++) {
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            sum = sum + num;
            if (i == 1) {
                min = num;
                max = num;
            } else {
                if (num < min) min = num;
                if (num > max) max = num;
            }
        }

        System.out.println("1 - Sum");
        System.out.println("2 - Average");
        System.out.println("3 - Minimum");
        System.out.println("4 - Maximum");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        if (choice == 1)
            System.out.println("Sum = " + sum);
        else if (choice == 2)
            System.out.println("Average = " + (sum / 2));
        else if (choice == 3)
            System.out.println("Minimum = " + min);
        else if (choice == 4)
            System.out.println("Maximum = " + max);
        else
            System.out.println("Wrong choice");
    }
}