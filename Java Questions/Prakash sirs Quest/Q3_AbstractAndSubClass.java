abstract class Vehicle{
    private String Name;
    abstract void showDetails();
    
    public void showInfo(String Name){
        System.out.println("\nName :"+Name);
    }
}
class Car extends Vehicle{
    private int modelName;
    private double price;

    public Car(int modelName,double price) {
        this.modelName=modelName;
        this.price=price;
    }

    @Override
     void showDetails(){
        showInfo("Mercedes");
        System.out.println("Model Name:"+modelName);
        System.out.println("Price of car:"+price);
        System.out.println("\n");
    }

    
}

public class Q3_AbstractAndSubClass {
    public static void main(String[] args) {
       // Vehicle vehicle =new Vehicle();

       Car car=new Car(9999999,1000000.98989);
       car.showDetails();
    }
}
