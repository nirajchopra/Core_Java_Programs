import java.util.*;
import java.lang.*;
import java.io.*;

class Sorting
{
	public static void main (String[] args) throws java.lang.Exception
	{
		int[] arr = {12,31,35,8,32,17};
		int start = 0;
		int end = arr.length-1;
		
		System.out.print("Bubble Sort : ");
		bubbleSort(arr);
		System.out.print("Selection Sort : ");
		selectionSort(arr);
		System.out.print("Insertion Sort : ");
		insertionSort(arr);
		System.out.println("Before Sorting: " + Arrays.toString(arr));

        mergeSort(arr, start, end);

        System.out.println("After Merge Sort: " + Arrays.toString(arr));
        
        System.out.println("Before Sorting: "
                + Arrays.toString(arr));

        quickSort(arr, 0, arr.length - 1);

        System.out.println("After Quick Sort: "
                + Arrays.toString(arr));
		

	}
	
	//Bubble Sort
	public static void bubbleSort(int[] arr){ // TC : O(n^2)
	    int n = arr.length;
	    
	    for(int i=0; i<n-1; i++){
	        for(int j=0; j<n-i-1; j++){
	            if(arr[j] > arr[j+1]){
	                int temp = arr[j];
	                arr[j] = arr[j+1];
	                arr[j+1] = temp;
	            }
	        }
	    }
	    for(int num : arr){
	        System.out.print(num + " ");
	    }
	    System.out.println();
	}
	
	
	//Selection Sort
	public static void selectionSort(int[] arr){ // TC : O(n^2)
	    int n = arr.length;
	    
	    for(int i=0; i<n-1; i++){
	        int smallestIndex = i;
	        
	        for(int j=i+1; j<n; j++){
	            if(arr[j] < arr[smallestIndex]){
	                smallestIndex = j;
	            }
	        }
	        
	        int temp = arr[i];
	        arr[i] = arr[smallestIndex];
	        arr[smallestIndex] = temp;
	    }
	    
	    for(int num : arr){
	        System.out.print(num + " ");
	    }
	    
	    System.out.println();
	}
	
	//Insertion Sort
	public static void insertionSort(int[] arr){
	    int n = arr.length;
	    
	    for(int i=1; i<n; i++){
	        
	        int curr = arr[i];
	        int prev = i-1;
	        
	        while(prev >= 0 && arr[prev] > curr){
	            arr[prev+1] = arr[prev];
	            prev--;
	        }
	        arr[prev+1] = curr;
	        
	    }
	    
	    for(int num : arr){
	        System.out.print(num  + " ");
	    }
	    
	    System.out.println();
	}
	
	
	//Merge Sort
	
	//TC : O(nlogn)
		public static void merge(int[] arr, int start, int mid, int end) {

        ArrayList<Integer> temp = new ArrayList<>();

        int i = start;
        int j = mid + 1;

        // Compare both halves
        while (i <= mid && j <= end) {

            if (arr[i] <= arr[j]) {
                temp.add(arr[i]);
                i++;
            } else {
                temp.add(arr[j]);
                j++;
            }
        }

        // Remaining left elements
        while (i <= mid) {
            temp.add(arr[i]);
            i++;
        }

        // Remaining right elements
        while (j <= end) {
            temp.add(arr[j]);
            j++;
        }

        // Copy temp into original array
        for (int idx = 0; idx < temp.size(); idx++) {
            arr[start + idx] = temp.get(idx);
        }
    }

    public static void mergeSort(int[] arr, int start, int end) {

        if (start >= end) {
            return;
        }

        int mid = start + (end - start) / 2;

        mergeSort(arr, start, mid);

        mergeSort(arr, mid + 1, end);

        merge(arr, start, mid, end);
    }
    
    //Quick Sort
    
    // Partition method
    public static int partition(int[] arr, int start, int end) {

        int pivot = arr[end];

        int i = start - 1;

        for (int j = start; j < end; j++) {

            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        i++;

        int temp = arr[i];
        arr[i] = arr[end];
        arr[end] = temp;

        return i;
    }

    // Quick Sort
    public static void quickSort(int[] arr, int start, int end) {

        if (start < end) {

            int pivotIndex = partition(arr, start, end);

            quickSort(arr, start, pivotIndex - 1);

            quickSort(arr, pivotIndex + 1, end);
        }
    }
}
