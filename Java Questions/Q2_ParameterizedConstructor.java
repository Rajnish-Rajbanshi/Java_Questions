class Dog{
    //creating instance variables
    String name;
    String color;
    Dog(String name,String color){
        this.name=name;
        this.color=color;
    }
    void display(){
        System.out.println("Name:"+name+"\nColor:"+color);
    }
}

public class Q2_ParameterizedConstructor {
    public static void main(String[] args) {
        Dog obj=new Dog("Bull Dog" ,"Gray Black");
        obj.display();
    }
}
