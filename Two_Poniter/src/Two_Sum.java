import java.util.Arrays;
import java.util.HashMap;

public class Two_Sum {

    public static void main(String[] args) {

        int[] arr={3,2,4};
        int target=6;

        String res = Arrays.toString(twoSum(arr,target));

        System.out.println(res);
    }

    public static int[] twoSum(int arr[],int target){

        HashMap<Integer, Integer> nums= new HashMap<>();

        for (int i = 0; i <= arr.length-1; i++) {

            int need = target - arr[i];

            if(nums.containsKey(need)) return new int[] {nums.get(need),i};

            nums.put(arr[i],i);
        }

        System.out.println(nums);

        return new int[] {-1,-1};

    }
}

//        int i=0;
//        int j=arr.length-1;
//
//        int sum=0;
//
//        while( i < j ){
//
//            sum= arr[i] + arr[j];
//
//            if(sum == target) return new int[] {i,j};
//
//            else if (sum > target) j--;
//
//            else i++;
//
//        }
//
//        return new int[] {-1};
