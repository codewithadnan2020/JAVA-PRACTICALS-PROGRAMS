// Program 6
// javac rect.java
// java Box

class Rect {
    int l, b;

    Rect(int l, int b) {
        this.l = l;
        this.b = b;
    }

    int area() {
        return l * b;
    }
}

class Box extends Rect {
    int h;

    Box(int l, int b, int h) {
        super(l, b);
        this.h = h;
    }
    int volume() {
        return area() * h;
    }

    public static void main(String args[]) {
        Rect r = new Rect(10, 20);
        System.out.println("Area of rectangle = " + r.area());
        Box b = new Box(10, 20, 30);
        System.out.println("Area of box base = " + b.area());
        System.out.println("Volume of box = " + b.volume());
        // Upcasting
        Rect r2 = b;
        System.out.println("Area using base reference = " + r2.area());
    }
}