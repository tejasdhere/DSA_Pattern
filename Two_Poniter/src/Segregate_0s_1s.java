import java.util.Arrays;

public class Segregate_0s_1s {

    public static void main(String[] args) {

        int[] arr={0,1,0,1,0,0,1,1,1,0}; // [ 0,0,0,0,0,1,1,1,1,1 ]

        String res= Arrays.toString(segregate0s1s(arr));
        System.out.println(res);

    }
    public static int[] segregate0s1s(int [] arr){

        int i=0;

        for(int j=0;j< arr.length;j++){

            if(arr[j] == 0){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            }
        }

        return arr;
    }

}
