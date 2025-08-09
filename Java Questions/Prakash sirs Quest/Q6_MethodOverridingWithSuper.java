class Vehicle{
    public String name;
    public int model;

    public Vehicle() {
    System.out.println("\nLicense not registered");
    }

    void showInfo(){
        System.out.println("Name:"+this.name);
        System.out.println("Model:"+this.model);
    }
    
}       //Child Class car
class Car extends Vehicle{
    Car(String name,int model){
        super();
        this.name=name;
        this.model=model;
    }
    @Override
    void showInfo(){
        System.out.println("Name of car:"+name);
        System.out.println("Name of model:"+model);
    }

}       //Child Class bike
class Bike extends Vehicle{
     Bike(String name,int model){
        super();
        this.name=name;
        this.model=model;
    }
    @Override
    void showInfo(){
        System.out.println("  Name of car:"+this.name);
        System.out.println("Name of model:"+this.model);
        System.out.println("\n");
    }
}
public class Q6_MethodOverridingWithSuper {
    public static void main(String[] args) {
        Car car=new Car("BMW",10001);
           car.showInfo();
        Bike bike =new Bike("Pulsar",90087);
        bike.showInfo();
    }
}

