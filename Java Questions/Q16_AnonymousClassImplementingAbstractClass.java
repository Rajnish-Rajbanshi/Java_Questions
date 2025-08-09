//creating abstract class
abstract class Animal{
    //creating abstract method
    abstract void makeSound();
}

public class Q16_AnonymousClassImplementingAbstractClass {
   public static void main(String[] args) {
    //creating objects of subclass
    Animal cat =new Animal(){
        @Override
        void makeSound(){
            System.out.println("Meow");
        }
    };
    cat.makeSound();
   }
}
