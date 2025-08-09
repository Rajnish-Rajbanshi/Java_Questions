//creating outer class
class Car{
    //creating method 
    public void startEngine(){
        //creating local class
        class Engine{
            // creating method inside of local class
            void run(){
                System.out.println("Engine is running");
            }
        }
        //Creating object of local class
        Engine engine =new Engine();
        engine.run();
    }
}

public class Q12_LocalClass {
    public static void main(String[] args) {
        Car obj=new Car();
        obj.startEngine();
    }
}
