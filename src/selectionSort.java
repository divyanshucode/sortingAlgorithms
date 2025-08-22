import java.util.Scanner;

public class selectionSort {

    //It sorts an array by repeatedly selecting the smallest (or largest)
    // element from the unsorted portion and swapping
    // //it with the first unsorted element. This process continues until the entire array is sorted.

    //eg 64 25 12 22 11
    //first 64  curr element and according to algo find the shortest from rest of array so 11
    //11 25 12 22 64
    //second loop 25 - curr element , min element 12
    // 11 12 25 22 64
    //swap 25 with 22
    // 11 12 22 25 64 sorted

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i < n; i++){
            arr[i] = sc.nextInt();
        }
        selectionSort(arr);
        printArray(arr);

    }

    private static void printArray(int [] arr){
        for(int num : arr){
            System.out.print(num+" ");
        }

    }

    private static void  selectionSort(int[] arr){
        for(int i = 0; i< arr.length - 1 ; i++){
            int  min_idx = i;
            for(int j = i+1;j < arr.length ; j++){
                if(arr[j]<arr[min_idx]){
                    min_idx=j;
                }
            }
            int temp = arr[i];
            arr[i]=arr[min_idx];
            arr[min_idx]=temp;
        }
    }

}
