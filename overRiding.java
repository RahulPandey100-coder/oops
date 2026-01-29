class Bank{
    public void RateOfInterest(){
        System.out.println("generally the rate of interest is 5%");
    }
}
class SBI extends Bank{
    //@override
    public void RateOfInterest(){
        System.out.println("for SBI ROI is 6.5%");
    }
}
class PNB extends Bank{
    public void RateOfInterest(){
        System.out.println("for PNB is 7%");
    }
}

public class overRiding {
    public static void main(String[] args) {
        Bank obj= new Bank();
        SBI obj1= new SBI();
        PNB obj2= new PNB();
        obj.RateOfInterest();
        obj1.RateOfInterest();
        obj2.RateOfInterest();


    }
}
