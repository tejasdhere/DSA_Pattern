import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {

    public static void main(String[] args) {

        int[] arr={-1,0,1,2,-1,-4};
        ThreeSum threeSum=new ThreeSum();
        System.out.println(threeSum.threeSum(arr));
    }

    public  List<List<Integer>> threeSum(int[] nums){

        List<List<Integer>> outer = new ArrayList<>();
        Arrays.sort(nums);
        int n=nums.length;
        for(int i=0; i< n-2;i++){

            if(i>0 && nums[i]==nums[i-1]) continue;
            int j=i+1;
            int k=n-1;
            int target= - nums[i];
            while(j<k){
                    int sum= nums[j] + nums[k];
                if(sum == target){

                    outer.add(new ArrayList<Integer>(Arrays.asList(nums[i],nums[j],nums[k])));
                    j++;
                    k--;

                    while (j<k && nums[j]==nums[j-1]) j++;

                    while (j<k && nums[k]==nums[k+1]) k--;

                } else if (sum < target)   j++;

                else k--;

            }
        }

                return outer;
    }
}

/**
 * Finds all unique triplets in the array that sum to zero.
 *
 * <p>Time Complexity: O(n^2)
 * <ul>
 *   <li>Sorting: O(n log n)</li>
 *   <li>Outer loop (n) x two-pointer scan (n): O(n^2)</li>
 * </ul>
 *
 * <p>Space Complexity: O(1) extra space, ignoring the output list
 * (sorting is in place; Java's sort may use O(log n) stack space).
 *
 * @param nums input array (note: sorted in place)
 * @return list of unique triplets that sum to zero
 */
