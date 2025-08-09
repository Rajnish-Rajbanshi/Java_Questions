

class Computer{ //Outer class
    class Processor{  //Inner class
       
        public void details(String brandName,double speed){
            System.out.println("Brand name :"+brandName);
            System.out.println("Speed :"+speed);
        }
        
    }
}

public class Q10_InnerClass {
    public static void main(String[] args) {
        Computer obj=new Computer(); //Object of  Outer class
        Computer.Processor obj1=obj.new Processor();  //Object of  Inner class
        obj1.details("Lenovo",4.5);
    }
}
