import java.util.*;

class Calculator{
    int num1,num2;
    public Calculator(int num1,int num2) {
        this.num1=num1;
        this.num2=num2;
    }
    int calculation(char operator ){
        switch (operator) {
            case '+':
                return num1 + num2;
                
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                return num1 / num2;
            case '%':
                return num1 % num2;
            default:
                throw new AssertionError("INVALID OPERATOR");
        }
    }
    
}
public class Q7_SimpleCalcxulator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1=sc.nextInt();
        System.out.print("Enter second number: ");
        int num2=sc.nextInt();

        System.out.println("Enter any below operator for calculation: ");
        System.out.println(" + , - , / , * , % ");
        char operator=sc.next().charAt(0);

        Calculator obj=new Calculator(num1,num2);
        double ans= obj.calculation(operator);
        System.out.printf("Result of %d %c %d : %.2f",num1,operator,num2,ans);
        
        sc.close();
    }
}
