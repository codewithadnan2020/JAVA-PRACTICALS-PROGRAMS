class MyException extends Exception {
    MyException(int age) {
        super("Error: Invalid age " + age);
    }
}

public class Mine {

    void checkAge(int age) throws MyException {
        if (age > 150)
            throw new MyException(age);
        System.out.println("Correct age: " + age);
    }

    public static void main(String args[]) {
        Mine m = new Mine();

        try {
            m.checkAge(25);
            m.checkAge(200);
        } catch (MyException e) {
            System.out.println(e);
        }
    }
}