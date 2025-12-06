import java.util.ArrayList;

public class IdenticalNumbers {

    public static void main(String[] args) {

        int[] a1 = {2, 3, 4, 5, 6, 7};
        int[] a2 = {4, 5, 9, 0, 1};
        ArrayList<Integer> commonNumber = new ArrayList<>();
        for (int i = 0; i <a1.length; i++) {
            for (int j = 0; j <a2.length; j++) {
                if (a1[i] == a2[j]) {
                    commonNumber.add(a1[i]);
                }
            }


        }
        System.out.println("Common Number : " + commonNumber);
    }
}

