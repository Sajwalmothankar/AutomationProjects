public class CountofCharInString {

    public static void main(String[]args){

        String s2 = "Sajwal";

        char ch = 'a';
        int count=0;
        for(int i= 0; i<=s2.length()-1; i++){

            if(ch==s2.charAt(i)){
                count++;
            }
        }
        System.out.println(count);


    }
}
