public class ReverseString {

    public static void main(String[]args){

        String s1 = "Sajwal";

        StringBuffer sf = new StringBuffer(s1);

        sf.reverse();

        System.out.println(sf);
        String sum="";
        for(int i=s1.length()-1; i>=0; i--){
            sum += s1.charAt(i);

        }
        System.out.println(sum);


        StringBuilder sb = new StringBuilder(s1);
        sb.reverse();
        System.out.println(sb);
    }
}
