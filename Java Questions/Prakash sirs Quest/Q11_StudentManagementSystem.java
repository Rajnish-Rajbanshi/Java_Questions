import java.util.*;

/*Develop a Student Management System using OOP principles where 
students can register, view results, and update profiles. */
class User{
    protected String name;
    protected int age;
    protected String email;

    public User(String name,int age,String email) {
    this.name=name;
    this.age=age;
    this.email=email;
    }
    public void userInfo(){
        System.out.println("User name: "+name);
        System.out.println("User's age:"+age);
        System.out.println("Email:"+email);
    }
}
// class Student extends User{
//     protected String stdID;
//     protected int rollNo;

//     public Student(String stdID,int rollNo) {
//        // super();
//         this.stdID=stdID;
//         this.rollNo=rollNo;
//     }
//     public void studentInfo(){
//         System.out.println();
//     }
// }
public class Q11_StudentManagementSystem {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("\nWelcome,to our prestigious school website for better future!");
    System.out.println("Choose the below options:");
    System.out.println("[1] Register for courses\n[2] Update profile informations\n[3] View results");
    int choose=sc.nextInt();
    switch (choose) {
        case 1: //Registration section 
            System.out.print("\nEnter your personal Info:");
            System.out.println("Enter your fullname:");
            String name=sc.nextLine();
            sc.nextLine(); //clears new line
            System.out.println("Enter your age:");
            int age=sc.nextInt();

            sc.nextLine(); //clear new line 
            System.out.println("Enter your email:");
            String email=sc.nextLine();
            
            User user=new User(name, age,email);
            user.userInfo();
            
            break;
        case 2: //Update profile section
            
            break;
        case 3: //View results section
            
            break;
        default:
            throw new AssertionError();
    }

    sc.close();
    }
}
