package src;

public class MinimumSizeSubarraySum {

    public static void main(String[] args) {

        int[] arr={2,3,1,2,4,3};
        int target=7;

        System.out.println(minSubArrayLen(target,arr));
    }

    public static int minSubArrayLen(int target, int[] arr){

        int left=0;
        int right=0;
        int n=arr.length;
        int sum=0;
       int res=Integer.MAX_VALUE;


        while(right < n){

            sum= sum +arr[right];

            if(sum >= target){
                int length= right-left+1;
                res = Math.min(res,length);

                left++;
            }
            else right++;


        }

        return res;

    }
}
