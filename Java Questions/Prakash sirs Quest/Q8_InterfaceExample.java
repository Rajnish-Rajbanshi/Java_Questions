interface Employee{
    double calculateSalary();
}

class FullTime implements Employee{
    private double monthlySalary;

    public FullTime(double monthlySalary) {
    this.monthlySalary=monthlySalary;
    }
    public double calculateSalary(){
        return monthlySalary;
    }
}

class PartTime implements Employee{
    private double hoursWorked;
    private double ratePerHour;

    public PartTime(double hoursWorked,double ratePerHour){
        this.hoursWorked=hoursWorked;
        this.ratePerHour=ratePerHour;
    }
    public double calculateSalary(){
        double partTimeSalary=hoursWorked*ratePerHour;
        return partTimeSalary;
    }
}
public class Q8_InterfaceExample {

    public static void main(String[] args) {
        FullTime obj1=new FullTime(10000);
        System.out.printf("\nFull time salary: %.2f", obj1.calculateSalary());
    
        PartTime obj2=new PartTime(48.5,1200.25);
        System.out.printf("\nPart time salary: %.2f", obj2.calculateSalary());
        System.out.println("\n");
    }
}
