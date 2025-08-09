class Parent{
    private String surName;
    public Parent(String surName) {
        this.surName=surName;
    }
    public void displayName(String name){
        System.out.println("Name:"+name +" "+surName);
    }
    public record Child() {
    }
}
class Child extends Parent{
    private String name;

    public Child(String name) {
        super("Rajabnshi");
        this.name=name;
    }
    public void name(){
        displayName(name);
    }
}

public class Q9_ConstructorChain {
   public static void main(String[] args) {
    Child child =new Child("Rajnish");
    child.name();
   } 
}
