class Summation{ //Base Class
    public int num1;
    public int num2;
    public int num3;

    void sum(){
        System.out.println("Summation is done");
    }
}
class Sum extends Summation{
    public Sum(int num1,int num2,int num3) {
        this.num1=num1;
        this.num2=num2;
        this.num3=num3;
    }
    // Run-Time Polymorphism
    @Override
    void sum(){    
        System.out.println("\nWoow! Run time Polymorphism is done.");
        System.out.println("\n");
        }
    }

    // int sum(int num1,num2){
    //     return num1+num2;
    // }
    // int sum(int num1,num2,num3){
    //     return num1+num2+num3;
    // }
    // void showResult(){
    //     System.out.println("Sum :"+sum);
    // }



public class Q4_Polymorphism {
    public static void main(String[] args) {

        Sum obj=new Sum(1,2,3);
         obj.sum();
        // obj.showResult();
    }
}
