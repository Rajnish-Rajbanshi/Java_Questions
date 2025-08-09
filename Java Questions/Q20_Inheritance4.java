
class Shape{
    private double length,breadth;
    public double getPerimeter(){
        System.out.println("perimeter of shape");
        return 2*(length+breadth);
    }
    public double getArea(){
        System.out.println("area of shape");
        return length*breadth;
    }
}
class Circle extends Shape{
    private double radius;
    private final static double PI=3.141569;

    public Circle(double radius) {
        this.radius=radius;
    }
    @Override
    public double getArea(){
        return PI*Math.pow(radius,2);
    }
    @Override
    public double getPerimeter(){
        return 2*PI*radius;
    }
}


public class Q20_Inheritance4 {
    public static void main(String[] args) {
        Shape shape =new Shape();
        Circle circle =new Circle(5.5);
        System.out.printf("\nPerimeter of circle :%.2f\n",circle.getPerimeter());
        System.out.printf("Area of circle :%.2f\n",circle. getArea());
    }
}
