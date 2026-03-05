
// Program 12 - (14)
import java.util.*;

interface salary {
    int getsal();
}

abstract class employee {
    String name;
    int age;
    String sex;
    int sal;

    employee(String name, int age, String sex, int sal) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.sal = sal;
    }

    abstract void display();
}

class labour extends employee implements salary {
    int wage;
    int hrs;

    labour(String name, int age, String sex, int sal, int hrs) {
        super(name, age, sex, sal);
        this.hrs = hrs;
    }

    public int getsal() {
        wage = sal * hrs;
        return wage;
    }

    void display() {
        System.out.println("name:" + name);
        System.out.println("age:" + age);
        System.out.println("sex:" + sex);
        System.out.println("salary :" + sal);
        System.out.println("hrs worked:" + hrs);
        System.out.println("wage of the daily labour :rs " + getsal());
    }
}

class staff extends employee implements salary {
    int hra, da, ta;

    staff(String name, int age, String sex, int sal, int hra, int da, int ta) {
        super(name, age, sex, sal);
        this.da = da;
        this.ta = ta;
        this.hra = hra;
    }

    public int getsal() {
        int wage = sal + ta + da + hra;
        return wage;
    }

    void display() {
        System.out.println("name:" + name);
        System.out.println("age:" + age);
        System.out.println("sex:" + sex);
        System.out.println("basic salary :" + sal);
        System.out.println("daily allowance:rs " + da);
        System.out.println("travel allowance:rs " + ta);
        System.out.println(" household allowance:rs " + hra);
        System.out.println(" total salary:rs " + getsal());
    }
}

class sal {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int ch, da, ta, hra, sal, hrs, age;
        String name;
        String sex;
        System.out.println("Enter ur choice for salary calculation");
        System.out.println("1-LABOUR ");
        System.out.println("2-STAFF");
        ch = sc.nextInt();
        switch (ch) {
            case 1:
                System.out.println("enter the following for a labour");
                System.out.println("name:");
                name = sc.next();
                System.out.println("age:");
                age = sc.nextInt();
                System.out.println("sex:");
                sex = sc.next();
                System.out.println("salary:");
                sal = sc.nextInt();
                System.out.println("daily worked hrs:");
                hrs = sc.nextInt();
                labour l = new labour(name, age, sex, sal, hrs);
                l.display();
                break;
            case 2:
                System.out.println("enter the following for a staff");
                System.out.println("name:");
                name = sc.next();
                System.out.println("age:");
                age = sc.nextInt();
                System.out.println("sex:");
                sex = sc.next();
                System.out.println("salary:");
                sal = sc.nextInt();
                System.out.println("daily allowance:");
                da = sc.nextInt();
                System.out.println("travel allowance:");
                ta = sc.nextInt();
                System.out.println("household allowances:");
                hra = sc.nextInt();
                staff s = new staff(name, age, sex, sal, hra, da, ta);
                s.display();
                break;
        }
    }
}