// Program 3 - (4)

// Exe:
// PS D:\adnan> java prime 14 15
// 14 is not a prime no 
// 15 is a prime no 
import java.util.*;

class prime1 {
    public static void main(String args[]) {
        int flag, x, i;
        int a[] = new int[7];
        for (x = 0; x < args.length; x++) {
            a[x] = Integer.parseInt(args[x]);
            flag = 0;
            for (i = 2; i <= a[x] / 2; i++) {
                if (a[x] % i == 0) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                System.out.println(a[x] + "is a prime number.");
            } else {
                System.out.println(a[x] + "is not prime number.");
            }
        }
    }
}
