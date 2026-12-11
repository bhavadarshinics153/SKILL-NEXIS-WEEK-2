
import java.util.Scanner;

class Vehicle {

    String brand;
    String color;

    void getDetails(Scanner sc) {
        System.out.print("Enter brand: ");
        brand = sc.nextLine();

        System.out.print("Enter color: ");
        color = sc.nextLine();
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
    }
}

class Car extends Vehicle {

    int seats;

    void getCarDetails(Scanner sc) {
        getDetails(sc);

        System.out.print("Enter number of seats: ");
        seats = sc.nextInt();
    }

    void display() {
        System.out.println("\n--- Car Details ---");
        super.display();
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {

    int mileage;

    void getBikeDetails(Scanner sc) {
        getDetails(sc);

        System.out.print("Enter mileage: ");
        mileage = sc.nextInt();
    }

    void display() {
        System.out.println("\n--- Bike Details ---");
        super.display();
        System.out.println("Mileage: " + mileage + " km/l");
    }
}

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Car c = new Car();
        Bike b = new Bike();

        System.out.println("Enter Car Details");
        c.getCarDetails(sc);

        sc.nextLine();

        System.out.println("\nEnter Bike Details");
        b.getBikeDetails(sc);

        c.display();
        b.display();

        sc.close();
    }
}
