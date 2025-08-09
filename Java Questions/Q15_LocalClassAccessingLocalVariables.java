//creating class
class House{
    public double length;
    public double breadth;

    //creating method 
    public double calculateArea(double length,double breadth){
        this.length=length;
        this.breadth=breadth;

        //creating local class
        class Room{
            //creating method and returning it
            public double getArea(double l, double b){
                return l*b;
            }
        }
        //creating objects of local class
        Room room=new Room();
        //calling and returning the method
        return room.getArea(length, breadth);
    }
}

public class Q15_LocalClassAccessingLocalVariables {
    public static void main(String[] args) {
        //Creating objects of outer class
        House house=new House();
        double area= house.calculateArea(4.4,5.5);
        System.out.printf("Area of House : %.2f", area);
    }
}
