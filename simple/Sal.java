import java.util.*;

abstract class Employee {
    String name, sex;
    int age, sal;

    Employee(String name, int age, String sex, int sal) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.sal = sal;
    }

    abstract int getSalary();
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Sex: " + sex);
        System.out.println("Salary: " + getSalary());
    }
}

class Labour extends Employee {
    int hrs;

    Labour(String name, int age, String sex, int sal, int hrs) {
        super(name, age, sex, sal);
        this.hrs = hrs;
    }

    int getSalary() {
        return sal * hrs;
    }
}

class Staff extends Employee {
    int hra, da, ta;

    Staff(String name, int age, String sex, int sal, int hra, int da, int ta) {
        super(name, age, sex, sal);
        this.hra = hra;
        this.da = da;
        this.ta = ta;
    }

    int getSalary() {
        return sal + hra + da + ta;
    }
}

public class Sal {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1 - Labour");
        System.out.println("2 - Staff");
        int ch = sc.nextInt();

        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Age: ");
        int age = sc.nextInt();
        System.out.print("Sex: ");
        String sex = sc.next();
        System.out.print("Salary: ");
        int sal = sc.nextInt();

        if (ch == 1) {
            System.out.print("Hours worked: ");
            int hrs = sc.nextInt();
            Labour l = new Labour(name, age, sex, sal, hrs);
            l.display();
        } else if (ch == 2) {
            System.out.print("HRA: ");
            int hra = sc.nextInt();
            System.out.print("DA: ");
            int da = sc.nextInt();
            System.out.print("TA: ");
            int ta = sc.nextInt();
            Staff s = new Staff(name, age, sex, sal, hra, da, ta);
            s.display();
        }
    }
}