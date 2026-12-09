import java.util.Arrays;
import java.util.LinkedList;

public class RemoveDupliates {

    public static void main(String[] args) {

        int[] arr={1,1,1,2,3,4,5,6};

        System.out.println(removeDuplicates(arr));
    }


    public static int removeDuplicates(int[] arr) {

        int j = 0;
        for (int i = 1; i <= arr.length - 1; i++) {

            if (arr[i] != arr[i - 1]) {

                arr[j + 1] = arr[i];
                j++;
            }

        }
        return j + 1;
    }}


//
//        int officer=0;
//        int unique=1;
//        int cm=1;
//
//        while(cm < arr.length){
//
//            if(arr[cm] == arr[cm-1]){
//
//                cm++;
//                continue;
//            }
//            else{
//                arr[officer +1] =arr[cm];
//                officer++;
//                unique++;
//                cm++;
//            }
//        }
//        return unique;
//    }

