//creating outer class
class MathUtil{
    
    //creating static nested class
    public static class Calculator{
        //creating static method in it
        public static int add(int a, int b){
            return a+b;
        }
    }
}

public class Q14_StaticNestedClassAndStaticMethods {
    public static void main(String[] args) {
        
    //     MathUtil.Calculator calculator=new MathUtil.Calculator();
    //     System.out.println("Sum:"+calculator.add(3,3));

    System.out.println("Sum:"+MathUtil.Calculator.add(3,3));
    }
}
