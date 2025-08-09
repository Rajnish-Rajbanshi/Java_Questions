//creating base class 
class Animal{
    public void makeSound(){
        System.out.println("Bark1");
    }
}

//creating child class
class Cat extends Animal{
    //creating method to call
   @Override
    public void makeSound(){
        System.out.println("Bark");
    }
}
public class Q18_Inheritance1 {
    public static void main(String[] args) {
        Animal animal=new Animal();
        Cat cat=new Cat();
        animal.makeSound();
        cat.makeSound();
    }
}
