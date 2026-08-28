public class Mobile {

    // Constructor 1: No parameters
    Mobile() {
        System.out.println("Mobile details not available");
    }

    // Constructor 2: One parameter
    Mobile(String brand) {
        System.out.println("Mobile Brand: " + brand);
    }

    // Constructor 3: Two parameters
    Mobile(String brand, int price) {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Mobile Price: ₹" + price);
    }

    // Constructor 4: Three parameters
    Mobile(String brand, int price, int ram) {
        System.out.println("Mobile Brand: " + brand);
        System.out.println("Mobile Price: ₹" + price);
        System.out.println("RAM: " + ram + " GB");
    }

    public static void main(String[] args) {

        Mobile m1 = new Mobile();

        Mobile m2 = new Mobile("OnePlus");

        Mobile m3 = new Mobile("OnePlus", 20000);

        Mobile m4 = new Mobile("OnePlus", 20000, 8);
    }
}