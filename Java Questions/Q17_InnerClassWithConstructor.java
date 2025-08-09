//Creating outer class
class Person{
        
    //creating inner class
    public class Address{
    private String cityName;
    private String stateName;
        //creating constructor of inner class
        Address(String cityName,String stateName){
            this.cityName=cityName;
            this.stateName=stateName;
        }
        public void showDetails(){
            System.out.println("City name:"+cityName);
            System.out.println("State name:"+stateName);
        }
    }
}

public class Q17_InnerClassWithConstructor {
  public static void main(String[] args) {
    Person person=new Person();
    Person.Address address=person.new Address("Bhadrapur","Jhapa");
    address.showDetails();
  }  
}
