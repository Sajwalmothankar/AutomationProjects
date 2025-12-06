import org.apache.logging.log4j.core.util.Assert;

import java.util.Arrays;

public class Anagrams {

    public static void main(String[]args){

        String s1 = "Mary";
        String s2 ="Army";

        s1 =s1.toLowerCase();
        s2= s2.toLowerCase();

        if(s1.length()==s2.length()){

            char [] char1 = s1.toCharArray();
            char [] char2 = s2.toCharArray();

            Arrays.sort(char1);
            System.out.println(Arrays.toString(char1));
            Arrays.sort(char2);
            System.out.println(Arrays.toString(char2));
          if(Arrays.equals(char1, char2)){
              System.out.println("Strings are Anagrams");
          }

        }
    }
}
