import java.util.Arrays;

public class SquareOfSortedArray {

    public static void main(String[] args) {

        int[] arr={-4,-1,0,3,10};
        squareOfSortedArray(arr);

    }

    public static void squareOfSortedArray(int[] arr){

        int[] res = new int[arr.length];

        int i=0;
        int j=arr.length-1;
        int index=res.length-1;
        while(i<=j){

            if(arr[i]*arr[i] <= arr[j]*arr[j]){
                res[index--]=arr[j] * arr[j--];
            }
            else {
                res[index--]=arr[i] * arr[i++];
            }
        }

        System.out.println(Arrays.toString(res));
    }

}
