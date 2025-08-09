class Counter{
    static int count=0;

    public Counter() {
        count++;
    }
}
public class Q5_StaticVariable {
    public static void main(String[] args) {
        Counter obj1=new Counter();
        System.out.println("value of count :"+ Counter.count);

        Counter obj2=new Counter();
        System.out.println("value of count :"+ Counter.count);

        
        Counter obj3=new Counter();
        System.out.println("value of count :"+ Counter.count);
    }
}
