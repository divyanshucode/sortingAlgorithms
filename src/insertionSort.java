import java.util.Scanner;

public class insertionSort {

    //insertion sort is iteratively putting element of unsorted element
    //into the right position of sorted element

    //best : o(n) complexity && avg and worst o(n^2)

    //start with 2nd element
    //compare with first swap if small
    //now third with first two element and so on

    public static void printArray(int[] arr,int size){
        for(int i = 0 ; i < size ; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        insertionSort(arr,n);
        printArray(arr,n);

    }
    public static void insertionSort(int[] arr , int n){
        for(int i = 1; i < n ; i++){
            int key = arr[i];
            int j = i-1;

            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j = j-1;
            }
            arr[j+1]=key;
        }
    }

}
