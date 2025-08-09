class FullName{
    public String name,surName;
    public FullName() {
        this.name="Rajnish";
    }
    void showName(String surName){
        System.out.println("Full Name:"+name+" "+surName);
    }

    void showSurName(String surName){
        this.surName=surName;
        showName(surName);
    }
}

public class Q9_ConstructorInSameClass {
    public static void main(String[] args) {
        FullName fullName=new FullName();
        fullName.showSurName("Rajbanshi");
    }
}
