import java.util.ArrayList;
import java.util.Arrays;

public class CommonNumberUsingArrayList {

    public static void main(String[]args){

        Integer [] a1 ={1,2,3,4,5,6,7};
        Integer [] a2 ={8,9,0,3,1};

        ArrayList<Integer> list1 = new ArrayList<>(Arrays.asList(a1));
        ArrayList<Integer> list2 = new ArrayList<>(Arrays.asList(a2));

        list1.retainAll(list2);
        System.out.println(list1);

    }
}
