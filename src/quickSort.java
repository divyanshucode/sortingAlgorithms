import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class quickSort {
    //choose a pivot , can be anything first ,last, median
    //place in correct place
    //we get smaller in left of pivot and large in right of pivot
    //recursively call each section

    //pivot
    //set low and high
    //swap element greater  then pivot from right and element smaller than pivot from left till i < j
    //if i < j swap pivot and j
    //we will get our pivot at right pos and this is the partition point
    //now recurse calls on both left and right
    public static void main(String[] args) {
        List<Integer> arr = new ArrayList<>();
        arr = Arrays.asList(new Integer[] {4, 6, 2, 5, 7, 9, 1, 3});
        int n = arr.size();


        System.out.println("Before Using insertion Sort: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();


        qs(arr,0,arr.size()-1);


        System.out.println("After insertion sort: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();
    }



    public static int partition(List<Integer> arr, int low , int high){
       int pivot = arr.get(low);
       int i = low;
       int j = high;

       while(i<j){
           while(arr.get(i) <= pivot && i <= high-1){
               i++;
           }

           while (arr.get(j) > pivot && j >= low+1){
               j--;
           }

           if(i<j){
               int temp = arr.get(i);
               arr.set(i,arr.get(j));
               arr.set(j,temp);
           }
       }
        int temp = arr.get(low);
        arr.set(low,arr.get(j));
        arr.set(j,temp);
        return j;//partition index


    }

    public static void qs(List<Integer> arr, int low , int high){
        if(low < high){
            int partitionIndex = partition(arr,low,high);
            qs(arr,low,partitionIndex);//left half call
            qs(arr,partitionIndex+1,high);//right half call
        }
    }

}
