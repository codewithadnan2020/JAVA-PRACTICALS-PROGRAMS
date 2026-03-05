// Program 2
// javac typecast.java
// java typecast

class typecast {
    public static void main(String args[]) {
        byte b = 100;
        int i = 300;
        long l = 99999;
        float f = 345.89f;
        double d = 45645.78;
        
        System.out.println("byte to int = " + (int)b);
        System.out.println("int to byte = " + (byte)i);
        System.out.println("long to int = " + (int)l);
        System.out.println("float to int = " + (int)f);
        System.out.println("double to int = " + (int)d);

        System.out.println("int to float = " + (float)i);
        System.out.println("double to float = " + (float)d);
        System.out.println("float to double = " + (double)f);

        System.out.println("double to byte = " + (byte)d);
        System.out.println("double to short = " + (short)d);
    }
}