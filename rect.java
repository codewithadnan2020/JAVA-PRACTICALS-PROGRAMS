// Program 6 - (7)

//Exe:
/*
PS D:\adnan> javac rect.java
PS D:\adnan> java box       
derived object in derived reference
area is 200

base object in base reference
area is 200
volume is6000

derived object in base reference
area is 900
200
6000
PS D:\adnan>    
*/
class rect {
    int l, b;

    public rect(int l, int b) {
        this.l = l;
        this.b = b;
    }

    public int area() {
        return l * b;
    }
}

class box extends rect {
    int d;

    public box(int l, int b, int d) {
        super(l, b);
        this.d = d;
    }

    public int volume() {
        return area() * d;
    }

    public static void main(String args[]) {
        int vol, area;
        System.out.println("derived object in derived reference");
        rect r = new rect(10, 20);
        area = r.area();
        System.out.println("area is " + area + "\n");
        System.out.println("base object in base reference");
        box b = new box(10, 20, 30);
        vol = b.volume();
        area = b.area();
        System.out.println("area is " + area);
        System.out.println("volume is " + vol + "\n");
        System.out.println("derived object in base reference");
        rect b1 = new box(10, 90, 70);
        area = b1.area();
        System.out.println("area is " + area);
        r = b;// upcasting
        System.out.println(r.area());
        System.out.println(((box) r).volume());
    }
}