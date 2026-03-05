// Program 3
// javac prime1.java
// java prime1

class prime1 {
    public static void main(String args[]) {
        for (int i = 0; i < args.length; i++) {
            int num = Integer.parseInt(args[i]);
            int count = 0;

            for (int j = 1; j <= num; j++) {
                if (num % j == 0) count++;
            }

            if (count == 2)
                System.out.println(num + " is prime");
            else
                System.out.println(num + " is not prime");
        }
    }
}