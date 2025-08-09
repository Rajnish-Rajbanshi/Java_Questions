// Creating outer class
class University{
    // Creating inner static class
    static class Department{
        // creating parameterized method 
        public void displayInfo(String departmentName,int members){
            // printing details of department 
            System.out.println("Name of the department:"+departmentName);
            System.out.println("Number of faculty:"+members);
        }
    }
}

public class Q11_StaticNestedClass {
    public static void main(String[] args) {
        //Creating object of static class
        University.Department obj=new University.Department(); 
        //Calling method od inner static class
        obj.displayInfo("BIM",110);
    }
}
