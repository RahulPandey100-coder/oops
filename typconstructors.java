class student {
    int id;
    int age;
    String name;

    student(int id, int age) {
        this.id = id;
        this.age = age;
        System.out.println("parameterised constructor 1");
    }

    student(int id, String name, int age) {   // ✅ fixed
        this.id = id;
        this.name = name;
        this.age = age;
        System.out.println("parameterised constructor 2");
    }

    student() {
        System.out.println("Default constructor");
    }
}

public class typconstructors {
    public static void main(String[] args) {
        student obj1 = new student();                 // default
        student obj2 = new student(1, 20);            // constructor 1
        student obj3 = new student(2, "Rahul", 22);   // constructor 2
    }
}
