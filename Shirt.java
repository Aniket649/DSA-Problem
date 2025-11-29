public class Shirt {

    String size;
    String color;

    Shirt() {
        size = "M";
        color = "White";
    }

    Shirt(String S) {
        size = S;
        color = "Black";
    }

    Shirt(String S, String C) {
        size = S;
        color = C;
    }

    void display() {
        System.out.println("A Shirt is created: " + size + " size, " + color + " color");
    }

    void display(String c) {
        color = c;
        System.out.println("A Shirt is created: " + size + " size, " + color + " color");
    }

    public static void main(String[] args) {
        Shirt S1 = new Shirt();
        Shirt S2 = new Shirt("L", "Black");
        Shirt S3 = new Shirt("S");

        S1.display();
        S2.display();
        S3.display("Black");
    }
}