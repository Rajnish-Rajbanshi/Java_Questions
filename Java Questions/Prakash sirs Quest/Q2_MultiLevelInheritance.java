class Person{
    private String name;
    public Person(String name){
        this.name=name;
    }
    void personalInffo(){
        System.out.println("Name:"+name);
    }
}
class Employee extends Person{
    private int employeeID;
    private double salary;

    public Employee(double salary,int employeeID) {
        super("Rajnish Rajbanshi");
    this.salary=salary;
    this.employeeID=employeeID;
    }
    void showEmployeeInfo(){
        personalInffo();
        System.out.println("Salary:"+salary);
        System.out.println("Employee ID:"+employeeID);
    }

}
class Manager extends Employee{
    private String managerName;
    private String department;

    public Manager(String managerName,String department){
        super(10000.9989,123456789);
        this.managerName=managerName;
        this.department=department;
    }
    void showDetails(){
        showEmployeeInfo();
        System.out.println("Manager name:"+managerName);
        System.out.println("Department:"+department);
    }
}

public class Q2_MultiLevelInheritance {
    public static void main(String[] args) {
        //creating object of manager class
        Manager manager=new Manager("Hari","production");
        manager.showDetails();
    }
}
