public class Parson {
    int age = 90;

    void work() {
        System.out.println("person is working in dell");
    }


    class Student extends Parson {

        int age = 80;

        void learn() {
            System.out.println("learning the inheritance concept");
        }
    }
    

    public static void main(String[] args) {

        System.out.println("Parson  details");
        System.out.println("---------------");
        Parson p = new Parson();
        System.out.println("parson age : " + p.age);
        p.work();
        System.out.println("\nParson  details");
        System.out.println("---------------");
        Student s = p.new Student();
        System.out.println("parson age : " + p.age);
        s.work();
        System.out.println("\nStudent details");
        System.out.println("---------------");
        System.out.println("Student age : " + s.age);
        s.learn();
        
    }
}


