import java.util.Scanner;

class Student {

    String name;
    int rollNo;
    int age;
    String department;

    void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();

        System.out.print("Enter student name: ");
        s1.name = sc.nextLine();

        System.out.print("Enter roll number: ");
        s1.rollNo = sc.nextInt();

        System.out.print("Enter age: ");
        s1.age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter department: ");
        s1.department = sc.nextLine();

        s1.displayInfo();

        sc.close();
    }
}