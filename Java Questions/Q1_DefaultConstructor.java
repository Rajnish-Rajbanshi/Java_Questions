 class Cat extends Object{
    //setting attributes
  String name;
   int age;

    //creating constructor
    public Cat(){
        this .name="hari";
        this.age=44;
    }
    // public void display(){
    //     System.out.println("name of cat:"+name);
    //     System.out.println("age of cat:"+age);
    // }

    public String getName(){ //using getter method 
        return name;
    }
    public int getAge(){
        return age;
    }
}
public class Q1_DefaultConstructor {
    public static void main(String[] args) {
        Cat obj=new Cat(); //creating objects of class
        // obj.display();

        System.out.println("nameof cat:" +obj.getName()+ "\nage of cat:" +obj.getAge());
    }
}
