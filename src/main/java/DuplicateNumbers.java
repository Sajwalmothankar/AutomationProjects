import java.util.ArrayList;
import java.util.List;

public class DuplicateNumbers {

    public static void main(String[]args){

        int [] num = {10,20,30,10,40,10,50};

        List<Integer> duplicateNumber = new ArrayList<>();
        for (int i =0; i< num.length-1;i++){
            for(int j=i+1; j<num.length; j++){
                if(num[i]==(num[j])){
                    duplicateNumber.add(num[i]);
                }
            }
        }
        System.out.println("Duplicate Number"+duplicateNumber );
    }
}
