class Student{
    int studentId;
    String studentName;
    double grade;

   public  Student(){
        this(1212,"hari",66.5);
        System.out.println("default constructor called");
    }

    public Student(int studentId, String studentName, double grade) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grade = grade;

        System.out.println(studentId);
        System.out.println(studentName);
        System.out.println(grade);
        System.out.println("parameter constructor called");
    } 
}

public class Q4_ChainingConstructor {
    public static void main(String[] args) {
Student obj=new Student();
    }
}
