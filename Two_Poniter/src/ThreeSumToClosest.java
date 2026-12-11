import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSumToClosest {

    public static void main(String[] args) {

        int[] nums ={-1,2,1,-4};
        int target=0;
        System.out.println(threeSum(nums,target));
    }

    public static int threeSum(int[] nums,int target){

        Arrays.sort(nums);
        int n=nums.length;

        int min_diff =Integer.MAX_VALUE;
        int resSum=nums[0] + nums[1] + nums[2];

        for(int i=0; i< n-2;i++){

            if(i>0 && nums[i]==nums[i-1]) continue;
            int j=i+1;
            int k=n-1;
            while(j<k){

                int sum=nums[i] + nums[j] + nums[k];
                if(sum==target) return sum;

                int diff=Math.abs(sum-target);

                if( diff <= min_diff) {
                    min_diff=diff;
                    resSum=sum;
                }

                if(sum<target) j++;
                else k--;
            }
        }

        return resSum;
    }
}
