import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{   
	    Scanner sc = new Scanner(System.in);
	    int[] arr = {1,2,3,4};
	    int target = 2;
// 		System.out.println("Sum Array Elements : " + sumArrayElements(arr));
// 		System.out.println("maxElements : " + maxElements(arr));
// 		System.out.println("minElement : " + minElement(arr));
// 		System.out.println("secondLargest : "+ secondLargest(arr));
// 		System.out.println("thirdLargest : " + thirdLargest(arr));
// 		System.out.println("secondMinimum : " + secondMinimum(arr));
// 		reverseArray(arr);
// 		System.out.println("Check If Array Is Sorted : " + checkArrayIsSorted(arr));
// 		countEvenOdd(arr);
// 		System.out.println("Linear Search : " + linearSearch(arr,target));
// 		System.out.println("Count Occurrences of a Number : " + countOccurace(arr, target));
//      System.out.println("Last Occurrence of a Number : " + lastOccurance(arr,target));
//      System.out.println("Average of Array : " + AverageArray(arr));
//      elementsEvenIndexes(arr);
        // positiveNegativeAndZero(arr);
        leftRotate(arr);
        rightRotate(arr);
        rotateByK(arr, target);

	}
	
	//Sum of Array Elements
	public static int sumArrayElements(int[] arr){
	    int sum = 0;
	    for(int i=0; i<arr.length; i++){
	        sum += arr[i];
	    }
	    return sum;
	}
	
    //Maximum Element
    public static int maxElements(int[] arr){
        int max = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    
    //Minimum Element
    public static int minElement(int[] arr){
        int min = arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }
    
    //Second Largest Element
    public static int secondLargest(int[] arr){
        int max = 0;
		int secondLargest = 0;

		for (int i = 0; i < arr.length; i++) {
			if (max < arr[i]) {
				secondLargest = max;
				max = arr[i];
			}

			if (secondLargest < arr[i] && max > arr[i]) {
				secondLargest = arr[i];
			}
		}
        return secondLargest;
    }
    
    //Third Largest Element
    public static int thirdLargest(int[] arr){
        int n = arr.length;
		int count = 1;
		int max = arr[n - 1];

		int secondMax = 0;
		int thirdMax = 0;

		for (int i = n - 2; i >= 0; i--) {

			if (arr[i] != arr[i + 1]) {
				count++;

				if (count == 2) {
					secondMax = arr[i];
				}

				if (count == 3) {
					thirdMax = arr[i];
				}
			}
		}
        return thirdMax;
    }
    
    //Second Minimum
    public static int secondMinimum(int[] arr){
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < min) {
                secondMin = min;
                min = arr[i];
            } 
            else if (arr[i] > min && arr[i] < secondMin) {
                secondMin = arr[i];
            }
        }
        return secondMin;
    }
    
    //Reverse an Array In Place
    public static void reverseArray(int[] arr){
        System.out.print("reverseArray : ");
        for(int i=arr.length - 1; i>=0; i--){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    //Check If Array Is Sorted
    public static boolean checkArrayIsSorted(int[] arr){
        int count = 0;
	    for(int i=1; i<arr.length; i++){
	       if(arr[i] < arr[i-1]){
	           count++;
	       }
	   }
	   if(arr[arr.length - 1] > arr[0]){
	        count++;
	   }
	   return count <= 1;
    }
    
    //Count Even and Odd Elements
    public static void countEvenOdd(int[] arr){
        int even = 0;
        int odd = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] % 2 == 0){
                even++; 
            }else {
                odd++;
            }
        }
        System.out.println("Count Even : " + even + " Count odd : " + odd);
    }
    
    //Linear Search
    public static int linearSearch(int[] arr, int target){
        for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				return i;
			}
		}
		return -1;
    }
    
    //Count Occurrences of a Number
    public static int countOccurace(int[] arr, int target){
        int count = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                count++;
            }
        }
        return count;
    }
    
    //Last Occurrence of a Number
    public static int lastOccurance(int[] arr, int target){
        for(int i=arr.length - 1; i>=0; i--){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    
    //Average of Array
    public static double AverageArray(int[] arr){
        int sum = 0;
		
		for(int num : arr) {
			sum += num;
		}
		
		double avg = (double)sum / arr.length;
		return avg;
    }
    
    //Elements at Even Indexes
    public static void elementsEvenIndexes(int[] arr){
        
        for (int i = 0; i < arr.length; i++) {
			if (i % 2 == 0) {
				System.out.print(arr[i] + " ");
			}
		}
        
    }
    
    //Positive, Negative and Zero Count
    public static void positiveNegativeAndZero(int[] arr){
        int pos = 0;
        int neg = 0;
        int zero = 0;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i] > 0){
                pos++;
            } else if(arr[i] < 0){
                neg++;
            } else if(arr[i] == 0){
                zero++;
            }
        }
        System.out.println("Positive : " + pos + " Negative : " + neg + " Zero : " + zero);
    }
    
    //Left Rotate by One
    public static void leftRotate(int[] arr){
        int n = arr.length;
        int temp = arr[0];
		
		for(int i=0; i<n-1; i++) {
			arr[i] = arr[i+1];
		}
		
		arr[n-1] = temp;
		
// 		for(int i=0; i<n; i++) {
			System.out.println(Arrays.toString(arr));
// 		}
	
    }
    
    //Right Rotate by One
    public static void rightRotate(int[] arr){
        int n = arr.length;
        int temp = arr[n-1];
        
        for (int i = n - 1; i > 0; i--) {
			arr[i] = arr[i - 1];
		}

		arr[0] = temp;

		System.out.println(Arrays.toString(arr));
    }
    
    //Rotate Array by K
    public static void rotateByK(int[] arr, int k){
        int n = arr.length;
        k = k % n;

		for (int j = 0; j < k; j++) {
		    int temp = arr[n - 1];

		    for (int i = n - 1; i > 0; i--) {
		        arr[i] = arr[i - 1];
		    }

		    arr[0] = temp;
		}
		System.out.print(Arrays.toString(arr));
    }
}
