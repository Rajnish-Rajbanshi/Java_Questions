class PropagationException{
    public void method3() throws Exception{
        System.out.println("Error not found\n");
        throw new ArithmeticException("dividing by zero");
    }
    public void method2() throws Exception{
    System.out.println("Error not found");
    method3();
    }
    public void method1() throws Exception{
     System.out.println("Error not found");
     method2();
    }
    
}
/* propagation exception means travelling an exception
from one method to another in search of error */ 

public class Q5_ThrowAndThrows {
    public static void main(String[] args)  {
        PropagationException obj=new PropagationException();
        try {
            obj.method1();
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("\nmain method executed\n");
        
}
}
