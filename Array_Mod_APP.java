package array_mod_app;

import java.util.Scanner;
import java.io.PrintStream;

public class Array_Mod_APP {

	//Creating scanner and main function	
	static Scanner usin = new Scanner(System.in);
	public static void main(String[] args) {
		
		//Creating variables and setting the length of the vector
		PrintStream so = System.out;
		int length, val, mode, retention;
		so.print("Enter the number of integers that will be entered(1-20): ");
		length = usin.nextInt();
		if (length>=1 && length <=20) {
			int[] vector = new int[length];
			int[] sort = new int[length];
			
			//Having the user fill in the vector
			for(int i=0; i <= length-1;i++) {
				so.print("Enter integer: ");
				vector[i] = usin.nextInt(); //Taking the user input and placing at location i
			}
			
			//Asking the user if they want to edit the vector
			so.print("Would you like to edit the vector(1-yes or 0-no)? ");
			mode = usin.nextInt();
			
			
			while (mode == 1) {
				//Printing the vector value at the location
				for (int i=0; i<= length-1; i++) {
					so.println("Postion-Value: " + Math.addExact(1, i) + " - " + vector[i]);
				}
				//Asking the user which location they want to edit
				so.printf("Which integer do you want to edit (1-" + length + "): ");
				val = usin.nextInt() - 1; 		//adjusting the value to fit with the vector
				so.print("Enter new integer: ");
				vector[val] = usin.nextInt();	//Entering the value into the vector
				
				//Asking the user if they want to continue to edit the vector
				so.print("Would you like to make another edit(1-yes or 0-no)? ");
				mode = usin.nextInt();
			}
			
			//Sorting the values from least to greatest
			for (int i = 0; i <= length-1; i++) {
				//Setting the variable of the sort vector the the variable of the vector at the location "i"
				sort[i] = vector[i]; 
				for (int j = 0; j <= length-1; j++) {
					//Checking if there is a larger value later in the list 
					if (sort[i]>vector[j]) {
						//Storing the old number
						retention = sort[i];
						//Inserting the larger value into the correct slot
						sort[i] = vector[j];
						
						//Placing the old number in the replacing slot
						vector[j] = retention;
						j = 0; //reseting the count
					}
					
				}
			}
			
			//Printing the sorted vector
			for(int i = 0; i <= length-1; i++) {
				so.print(sort[i] + " ");
			}
		}
		else so.println("invalid input"); //For error
	}
}
