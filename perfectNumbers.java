/*The purpose of the program and assignment is to determine the perfect numbers between 1 and 200. */

import java.util.Scanner;
import java.util.Arrays;

public class perfectNumbers {
	//for loop functions that will take num_arr as a parameter called max_num. 
	//it is used because the size 200 was specified under num_arr 
	//i also use max_num to intialize the array with the for loop and the value of i
	//each index with have a integer value from 1 to 200 
	public static void perfect_number_limiter(int[] max_num) {
		for(int i = 0; i < max_num.length; i++) {
			max_num[i] = i + 1;
		}
	}
	//debug method to make sure we are print out the value that is being input from the keyboard
	public static void print_userinput(int n) {
		System.out.println(n);
	}
	
	public static void perfect_value(int n, int[] max_num ) {
		int sum = 0;

        // Use array values as possible divisors
        for(int i = 0; i < max_num.length; i++) {
            if(max_num[i] >= n) {
                break;  // stop once we reach n
            }
            if(n % max_num[i] == 0) {
                sum += max_num[i];
            }
        }
        // if number is perfect that it will print out a mesasge indicating if it is a perfect number or not
        if(sum == n && n != 0) {
            System.out.println(n + " perfect number.");
        } else {
            System.out.println(n + " not perfect number.");
        }
	}	
//---------------------------------------main---------------------------------------------------------------------
	public static void main(String[] args) {
		
		int[] num_arr = new int[200]; // array of the max number used for the assignment 200 as max number to reach for perfect number project
		perfect_number_limiter(num_arr);//public static void perfect_number_limter 
		System.out.println(Arrays.toString(num_arr));//prints out the array with number starting from 1 - 200 
		Scanner scanner = new Scanner(System.in);
		//WHILE mainloop to run the program infinitely
		while (true) { 
		System.out.print("Enter a Number between 1-200: "); //the text string used for collecting user input.
		int userinput = scanner.nextInt(); //variable used to store the integer input collected from the user.
		// checks to make sure that if the values are not with range of the array which is 1 and 200 it will ask you to try again. 
        if (userinput < 1 || userinput > 200) {
            System.out.println("Invalid Entry! Please try again.........");
            continue;  // restart loop without running perfect_value
        }
		print_userinput(userinput); //prints to check number is being collect as user input.
		perfect_value(userinput,num_arr);//method that checks to see if the number is perfect or not. 
		}
	}
} // closing class bracket
