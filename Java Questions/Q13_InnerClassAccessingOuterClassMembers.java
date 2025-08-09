//Creating outer class
 class Library{
    //creayting instance variable
    private String libraryName;

    //creating constructor 
    public Library(String libraryName){
        this.libraryName=libraryName;
    }

    //creating inner class
    public class Book{
        //creating method
        public String getLibraryName(){
            return libraryName;
        }
    }

}

public class Q13_InnerClassAccessingOuterClassMembers {
    public static void main(String[] args) {
        //creating objects of inner class
        Library library =new Library("Mechi Multiple Campus Library");
        Library.Book obj=library.new Book();
        System.out.println("Name of Library:"+obj.getLibraryName());
    
    }
}
