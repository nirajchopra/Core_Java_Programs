import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();
		
//  		   System.out.println(evenOrOdd(n));
//         System.out.println(sumofDigits(n));
//         System.out.println(reverseNumber(n));
//         System.out.println(countDigits(n));
//         System.out.println(isPalindrome(n));
//         System.out.println(isArmstrong(n));
//         System.out.println(factorial(n));
//         fibonacciSeries(n);
//         System.out.println(nthFibonacci(n));
//         System.out.println(isPrime(n));
//         primeRange(n,m);
//         System.out.println(gcdOfTwoNumber(n,m));
//         System.out.println(lcmOfTwoNumbers(n,m));
//         System.out.println(perfectNumber(n));
//         System.out.println(strongNumber(n));
//         System.out.println(power(n,m));
//         System.out.println(trailingZeros(n));
//         System.out.println(decimalToBinary(n));
//         System.out.println(binaryToDecimal(n));
//         swapWithoutThirdVariable(n,m);
             

	}
	
	//Even Or Odd
	public static String evenOrOdd(int n){
	    
	    if(n !=0){
		    if(n % 2 == 0){
		        return "Even";
		    } 
		}
		return "Odd";
	    
	}
	
	//Sum of Digits
	public static int sumofDigits(int nums){
	    if(nums == 0){
	        return 0;
	    }
	    
	    int sum = 0;

		while(nums != 0) {
			int last = nums % 10;
			nums= nums / 10;
			sum += last;
		}
		return sum;
	}
	
    //Reverse a Number
    public static int reverseNumber(int n){
        int rev = 0;
        while(n != 0){
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return rev;
    }
    
    //Count Digits
    public static int countDigits(int n){
        int count = 0;
        
        while(n != 0){
            int last = n % 10;
            n = n/10;
            count++;
        }
        return count;
    }
    
    //Palindrome Number
    public static boolean isPalindrome(int n){
        int temp = n;
        int rev = 0;
        
        while(n != 0){
            rev = rev * 10 + n % 10;
            n = n /10;
        }
        if(temp == rev){
            return true;
        }
        return false;
    } 
    
    //Armstrong Number
    public static boolean isArmstrong(int num){
        int temp = 0;
        int num2 = num;
        int rev = 0;
        int count = 0;

        // Count total digits
        int n = num;

        while (n != 0) {
            n = n / 10;
            count++;
        }

        // Calculate Armstrong sum
        while (num2 != 0) {

            rev = num2 % 10;
            temp = temp + (int) Math.pow(rev, count);
            num2 = num2 / 10;

        }

        if (temp == num) {
            return true;
        } 
        return false;
    }
    
    //Factorial
    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n; i++){
            fact *= i;
        }
        return fact;
    }
    
    //Fibonacci Series
    public static void fibonacciSeries(int n){
        int a = 0;
        int b = 1;
        int c;
        
        for(int i=2; i<=n; i++){
            c = a + b;
            System.out.print(a + " ");
            a = b;
            b = c;
        }
    }
    
    //Nth Fibonacci Number
    public static int nthFibonacci(int n){
        int a = 0;
        int b = 1;
        int c;
        
        for(int i=1; i<=n; i++){
            c = a + b;
            a = b;
            b = c;
            
        }
       
        return a;
    }
    
    //Prime Check
    public static boolean isPrime(int n){
        int count = 0;
        
        for(int i=2; i<n; i++){
            if(n % i == 0){
                count++;
               
            }
            
            if(count == 0){
                return true;
            }
        }
        return false;
    }
    
    //Primes in a Range
    public static void primeRange(int start, int end){
        for (int i = start; i <= end; i++) {

            if (i < 2) {
                continue;
            }

            boolean isPrime = true;

            for (int j = 2; j < i; j++) {

                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(i + " ");
            }
        }

    }
    
    //GCD of Two Numbers
    public static int gcdOfTwoNumber(int n1, int n2){
        int gcd = 1;
        
        for(int i=1; i<=Math.min(n1,n2); i++){
            if(n1 % i == 0 && n2 % i == 0){
                gcd = i;
            }
        }
        return gcd;
    }
    
    //LCM of Two Numbers
    public static int lcmOfTwoNumbers(int n1, int n2){
        int gcd = gcdOfTwoNumber(n1,n2);
        int lcm = 1;
        
        for(int i=1; i<n1; i++){
            lcm = n1 * n2 / gcd;
        }
        return lcm;
    }
    
    //Perfect Number
    public static boolean perfectNumber(int n){
        if(n <= 1){
            return false;
        }
        
        int sum = 0;
        for(int i=1; i<n; i++){
            if(n % i == 0){
                sum += i;
            }
        }
        return sum == n;
    }
    
    //Strong Number
    public static boolean strongNumber(int n){
        int temp = n;
        int sum = 0;
        
        while(n != 0){
            int rev = n % 10;
            n = n / 10;
            
            int fact = 1;
            
            for(int i=1; i<=rev; i++){
                 fact *= i;
            }
            
            sum += fact;
            
        }
        
        return sum == temp;
    }
    
    //Power Without Math.pow
    public static int power(int n, int pow){
        int result = 1;
        for(int i=1; i<=pow; i++){
            result *= n;
        }
        return result;
    }
    
    //Trailing Zeros in Factorial
    public static int trailingZeros(int num){
        
		int count = 0;

		while (num != 0) {
			num = num / 5;

			count += num;
		}

        return count;
    }
    
    //Decimal to Binary
    public static int decimalToBinary(int decimal){
        if(decimal == 0){
            return 0;
        }
        
        int binary = 0;
        int place = 1;
        
        while(decimal > 0){
            int digit = decimal % 2;
            binary = binary + (digit * place);
            place = place * 10;
            decimal = decimal / 2;
        }
        return binary;
    }
    
    //Binary To Decimal
    public static int binaryToDecimal(int binary){
        int decimal = 0;
        int base = 1;
        
        while(binary > 0){
            int digit = binary % 10;
            decimal = decimal + (digit * base);
            base = base * 2;
            binary = binary / 10;
        }
        return decimal;
    }
    
    //Swap Without a Third Variable
    public static void swapWithoutThirdVariable(int a, int b){
        a = a + b;
        b = a - b;
        a = a - b;
        
        System.out.print(a + " " + b);
    }
}
