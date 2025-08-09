
class Vehicle{
    static String model;
    static String fuelType;
    static String manufacturedYear;
}
class Truck extends Vehicle{
     public Truck(String model,String fuelType,String manufacturedYear){
        this.model=model;
        this.fuelType=fuelType;
        this.manufacturedYear=manufacturedYear;
    }
    public void details(){
        System.out.println(model+"is less fuel effecient");
        System.out.println(fuelType+" produces max speed");
        System.out.println(manufacturedYear+"it has traveled huge \n");
    }
}
class Car extends Vehicle{
    public Car(String model,String fuelType,String manufacturedYear){
        this.model=model;
        this.fuelType=fuelType;
        this.manufacturedYear=manufacturedYear;
    }
    public void details(){
        System.out.println(model+"is less fuel effecient");
        System.out.println(fuelType+"produces max speed");
        System.out.println(manufacturedYear+"it has traveled  distance \n");
    }

}
class Motorcycle extends Vehicle{
    public Motorcycle(String model,String fuelType,String manufacturedYear){
        this.model=model;
        this.fuelType=fuelType;
        this.manufacturedYear=manufacturedYear;
    }
    public void details(){
        System.out.println(model+"is less fuel effecient");
        System.out.println(fuelType+"produces max speed");
        System.out.println(manufacturedYear+"it has traveled huge  distance \n");
    }
}

public class Q21_Inheritance5 {
    public static void main(String[] args) {
        Vehicle vehicle=new Vehicle();
         Truck truck=new Truck("Malgadi","Diesel","1995 Oct");
           truck.details();
         Car car=new Car("toyota","Diesel" ,"2020 Dec");
          car.details();
         Motorcycle motorcycle=new Motorcycle("Pulsar","petrol" ,"2024 Dec");
        motorcycle.details();
    }
}
