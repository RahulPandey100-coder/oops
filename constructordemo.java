class student{
    int id;
    int age;
    student(int id, int age){
        this.id=id;
        this.age=age;
        System.out.println("Hellow world!!");
    }
}

public class constructordemo {
    public static void main(String[] args) {
        student obj= new student(5,19);
    }
}
