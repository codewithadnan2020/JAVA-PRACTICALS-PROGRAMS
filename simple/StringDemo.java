// Program 8
// javac StringDemo.java
// java StringDemo

public class StringDemo {
    public static void main(String args[]) {

        String str = "This is some sample String";

        System.out.println("Original String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("Upper Case: " + str.toUpperCase());
        System.out.println("Lower Case: " + str.toLowerCase());
        System.out.println("Substring from index 8: " + str.substring(8));
        System.out.println("Substring 8 to 19: " + str.substring(8, 19));
        System.out.println("Index of 'some': " + str.indexOf("some"));
        System.out.println("Trimmed String: [" + (" " + str + " ").trim() + "]");
        System.out.println("Replace 's' with '$$##': " + str.replace("s", "$$##"));

        String sh = "parth is a good boy";
        System.out.println("Original: " + sh);
        System.out.println("Reversed: " + new StringBuffer(sh).reverse());
    }
}