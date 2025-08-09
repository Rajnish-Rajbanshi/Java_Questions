class Student implements Cloneable {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); // shallow copy
    }
}

public class CloneMethod {
    public static void main(String[] args) throws CloneNotSupportedException {
        Student s1 = new Student(1, "Rajnish");
        Student s2 = (Student) s1.clone();

        System.out.println(s1 == s2);          // false (different objects)
        System.out.println(s1.name.equals(s2.name)); // true (same content)
    }
}

