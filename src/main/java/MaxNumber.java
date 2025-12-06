public class MaxNumber {

    public static void main(String[]args){

        int[] num = {23,45,66,7,29,80,11};

        int max = num[0];

        for(int i =0; i<num.length;i++){
            if(num[i]>max){
                max = num[i];
            }
        }
        System.out.println("Max value is : "+max);

    }
}
