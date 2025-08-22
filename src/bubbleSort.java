import java.util.Scanner;

public class bubbleSort {

    //BUBBLE SORT : Swap adjacent element
    //not for large dataset
    //first pass : last element at last position
    //second pass : second last element at second last position so on


    //algo
    //first loop 0 to n-1
    //second loop 0 to n-i-1
    //maintain swapped var so to avoid unnecessary iteration

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = sc.nextInt();
        }
        bubbleSort(arr);
        printArray(arr,n);

    }

    public static void bubbleSort(int[] arr){
        int n = arr.length;
        for(int i = 0 ; i < n-1 ; i++){
            boolean swapped = false;
            for(int j = 0 ; j < n-i-1 ; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }
        }
    }

    public static void printArray(int[] arr,int size){
        for(int i = 0 ; i < size ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
