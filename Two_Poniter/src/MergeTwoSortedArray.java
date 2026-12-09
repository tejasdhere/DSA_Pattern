import java.util.Arrays;

public class MergeTwoSortedArray {

    public static void main(String[] args) {

        //merge two sorted array in one array and
        // that array should be sorted
        int[] arr1={1,3,5,7,0,0,0};
        int[] arr2={2,3,4,5,6,8};

        String res= Arrays.toString(mergeTwoSortedArray(arr1,arr2));
        System.out.println(res);

    }

    public static int[] mergeTwoSortedArray(int[] arr1, int[] arr2){

        int m=0;
        int n=0;

        for (int i = 0; i < arr1.length; i++) {
            if(arr1[i] == 0) continue;
            m++;

        }

        for (int i = 0; i < arr2.length; i++) {
            if(arr2[i] == 0) continue;
            n++;
        }
        System.out.println(m+" "+n);

        int[] res =new int[m+n];

        int left=0;
        int right=0;
        int count =0;

        while(left < m && right < n){

                if(arr1[left] <= arr2[right])
                    res[count++]=arr1[left++];

                else
                    res[count++]=arr2[right++];

        }
            while(left < m) res[count++]=arr1[left++];

            while(right < n) res[count++]=arr2[right++];


        return res;
    }
}
