public class oops1 {
    String name;
    int roll_no;
    public void printdata(){
           System.out.println(name);
        System.out.println(roll_no);
    }

    public static void main(String[] args) {
        oops1 std1 = new oops1();
        std1.name = "Ram";
        std1.roll_no = 1;
        std1.printdata();
    }
}
