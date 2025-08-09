class Constants{
    static final double PI=3.141569;
    int radius;

    double areaOfCirle(int radius){
        return PI*Math.pow(radius,2);
    }
}

public class Q7_StaticFinalVariables {
    public static void main(String[] args) {
        Constants obj=new Constants();
        System.out.println("Area of circle :"+obj.areaOfCirle(5));
    }
}
