//packages
import java.io.File;



public class FileHandling{
    public static void main(String[] args) {
        // try {
            
        // File obj=new File("myfile.txt");
        // obj.createNewFile();

        // System.out.println("File created successfully");
            
        // } catch (IOException e) {
        //     // TODO: handle exception
        //     System.out.println("Error occurred in creating file");
        //     e.printStackTrace();
        // }
   
    //   try {
    //     FileWriter writer=new FileWriter("myfile.txt");
    //     writer.write("Hello im rajnish rajbanshi ");
    //     writer.close();

    //     System.out.println("Successfully written");
      
    //   } catch (IOException e) {
    //     System.out.println("error occurred while writing");
    //     e.printStackTrace();
    //   }

        // try {
        //     File obj=new File("myfile.txt");
        //     Scanner sc=new Scanner(obj);

        //     while(sc.hasNextLine()){
        //     String str=sc.nextLine();
        //         System.out.println(str);

        //     }
        //     sc.close();
        // } catch (FileNotFoundException e) {
        //     System.out.println("File is not accessible");
        //     e.printStackTrace();
        // }
        
        File obj=new File("myfile.txt");
        if (obj.delete()) {
            System.out.println("File name:"+obj.getName()+"is deleted");
        }
        else{
            System.out.println("File doesnt exits");
        }
    }
    
}