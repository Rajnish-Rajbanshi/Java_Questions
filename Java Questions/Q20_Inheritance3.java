//Base class
class Person{
     String personName;
     String personLastName;
    //creating methods
    public void getFirstName(String personName){
        System.out.println("Person name:"+this.personName);
    }
    public void getLastName(String personLastName){
       System.out.println("Person last name:"+this.personLastName); 
    }
}
//Child class
class Employee extends Person{
    private int employeeId;
    
    //method creation
    public void getEmployeeId(int employeeId){
        System.out.println("Employee ID:"+this.employeeId);

        
    }
}

public class Q20_Inheritance3 {
    public static void main(String[] args) {
        Person person=new Person();
        Employee employee=new Employee();
        person.getFirstName("Rajnish");
        employee.getEmployeeId(1234566789);
        person.getLastName("Rajbanshi");
    }
}
