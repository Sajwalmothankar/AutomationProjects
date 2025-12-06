import java.util.HashSet;

public class DuplicateNumber {

    public static void main(String[]args){

        int [] num ={2,3,4,5,2,3,2,5,6,8};

        HashSet<Integer> dplicateNumbers = new HashSet<>();

        for( int i =0; i<=num.length-1;i++){

            if(! dplicateNumbers.add(num[i])){
                System.out.println("Duplicate Number"+ num[i]);

            }
        }

    }
}
