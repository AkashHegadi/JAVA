public class Student {

    // Constructor 1: No parameters
    Student() {
        System.out.println("Student details not provided");
    }

    // Constructor 2: One parameter
    Student(String name) {
        System.out.println("Student Name: " + name);
    }

    // Constructor 3: Two parameters
    Student(String name, int age) {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
    }

    // Constructor 4: Three parameters
    Student(String name, int age, String course) {
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Course: " + course);
    }

    public static void main(String[] args) {

        Student s1 = new Student();

        Student s2 = new Student("Akash");

        Student s3 = new Student("Akash", 22);

        Student s4 = new Student("Akash", 22, "Java");

    }
}