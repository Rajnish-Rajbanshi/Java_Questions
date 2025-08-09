class IDGenerator{
    static int nextID=1000;

    static int nextID(){
        return nextID++; //at first returns value and 
                        //then increments 
    }

}

public class Q8_StaticMethodAndVariable {
    public static void main(String[] args) { 
       System.out.println("Next ID :"+IDGenerator.nextID());
       System.out.println("upcoming ID :"+IDGenerator.nextID());
       
    }
}
