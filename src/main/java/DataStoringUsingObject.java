import Utils.DataManeger;

public class DataStoringUsingObject {
     static DataManeger dataManeger;

    public void storeDate(){
        dataManeger = new DataManeger();
        dataManeger.setName("Sajwal");
        dataManeger.setAge(28);
        dataManeger.setCity("Nagpur");
    }

    public static void main(String[] args) {
          DataStoringUsingObject dataStoringUsingObject = new DataStoringUsingObject();
          dataStoringUsingObject.storeDate();
        System.out.println(dataManeger.getName());
        System.out.println(dataManeger.getAge());
        System.out.println(dataManeger.getCity());

    }
}
