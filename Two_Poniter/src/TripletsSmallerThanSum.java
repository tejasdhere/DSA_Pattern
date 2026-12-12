import java.util.Arrays;

public class TripletsSmallerThanSum {

    public static void main(String[] args) {

       int [] arr={-2, 0, 1, 3}; //
        //int [] arr={30, 8, 23, 6, 10, 9, 31, 7, 19, 20, 1, 33, 21, 27, 28, 3, 25, 26};
        int sum=2;
        System.out.println(tripletsSmallerThanSum(sum,arr));
    }

    public static int tripletsSmallerThanSum(int sum,int[] arr){

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int n=arr.length;
        int count = 0;
        for(int i=0;i < n-2;i++){

            if(i>0 && arr[i] == arr[i-1]) continue;

            int left=i+1;
            int right=n-1;

            while(left<right){
                    int temp=arr[i] + arr[left] + arr[right];
                if( temp < sum){
                    count += right-left;
                    left++;

                }else right--;

            }
        }
        return count;
    }

}
