class vehicle{
    double price;
    double mileage;
    String color;
     void display(){
        System.out.println("price is" +price);
        System.out.println("Mileage is" +mileage);
        System.out.println("color is " +color);
     }
}
class car extends vehicle{
    String ftype;
    boolean sunroof;
    String brand;
}
class inheritence1 {
    public static void main(String[] args) {
        car car1= new car();
        car1.brand="TATA";
        car1.price=200000;
        car1.mileage=16.6;
        car1.ftype="Diesel";
        car1.color="Red";
        car1.sunroof=true;
        car1.display();
        System.out.println(car1.sunroof);
    }
}
