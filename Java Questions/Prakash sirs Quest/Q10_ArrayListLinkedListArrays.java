import java.util.ArrayList;
import java.util.LinkedList;

public class Q10_ArrayListLinkedListArrays {
    public static void main(String[] args) {
        //creating array
        String[] array=new String[3]; 

        //creating ArrayList
        ArrayList<String> list=new ArrayList<>();
        
        //adding elements to the array
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");

        //printing elements with array
        for (Object fruit : list) {
            System.out.println("Fruit:"+list);
        }

        //removing elements frrom array
        list.remove(1);

        System.out.println("\nArray List:"+list.get(1));
        System.out.println("\n");

        //creating linked list
        LinkedList<String> newList=new LinkedList<>();
        newList.add("Hello");
        newList.add("From jhapa");
        for (Object newObject : newList) { //for each loop
            
        }
        System.out.println("Linked List:"+newList);
    }
}
