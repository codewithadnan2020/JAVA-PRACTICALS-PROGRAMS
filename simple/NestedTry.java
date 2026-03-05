// Program 10
// javac NestedTry.java
// java NestedTry

class NestedTry {
    public static void main(String args[]) {

        int a = args.length;

        try {
            int result = 42 / a; // may cause ArithmeticException

            try {
                int arr[] = {1, 2, 3};
                arr[a] = 100; // may cause ArrayIndexOutOfBoundsException
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index error: " + e);
            }

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e);
        }
    }
}