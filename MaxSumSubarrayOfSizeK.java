package src;

public class MaxSumSubarrayOfSizeK {
    public static void main(String[] args) {

        int[] arr={100,200,300,400};
        int k=2;

        System.out.println( maxSubarraySum(arr,k));
    }

    public static int maxSubarraySum(int[] arr, int size){

        int left=0;
        int right=size-1;
        int n=arr.length;

        int tempsum=0;
        int resSum=0;

        for(int i=left;i<=right;i++){
            tempsum +=arr[i];
        }
        
        while(right < n){

            if(tempsum >= resSum) resSum=tempsum;
            left++;
            right++;

            if(right==n) break;
            tempsum=tempsum-arr[left-1]+arr[right];


        }
        return resSum;
    }
}
