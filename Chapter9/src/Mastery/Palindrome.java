/*

Program: Palindrome.Java          Last Date of this Revision: December 3, 2026

Purpose: Create a Palindrome application that prompts the user for a string and 
then displays a message indicating whether or not the string is a palindrome. A 
palindrome is a word or phrase that is spelled the same backwards and forwards. 

*/

package Mastery;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		//Creates a new scanner object
		Scanner input = new Scanner(System.in);
		
		//Asks the user to enter any phrase
		System.out.println("Please enter any word or phrase: ");
		
		//Gets the users answer
		String phrase = input.nextLine();
		
		//Converts everything to lower case
		phrase = phrase.toLowerCase();
		
		//Creates a new empty string variable
		String newPhrase = "";
		
		//Goes through the letters one at a time
		for (int i = 0; i < phrase.length(); i++)
		{
			//Stores the letter as the variable letter
			char letter = phrase.charAt(i);
			
			//Filters out punctuation and spaces
			if (letter >= 'a' && letter <= 'z')
			{
				//Adds just the lower case letters to newPhrase
				newPhrase = newPhrase + letter;
			}
		}

		//Creates an array to hold the letters of newPhrase
		char[] letters = new char[newPhrase.length()];
		
		//Creates a loop that goes through each character of the string 
		for (int i = 0; i < newPhrase.length(); i++)
		{
			//Copies the characters into the array
			letters [i] = newPhrase.charAt(i);
		}
		
		//Creates another array called reverse
		char[] reverse = new char[letters.length];
		
		//Also repeats the loop for every position of original array
		for (int i = 0; i < letters.length; i++)
		{
			//Copies the characters into the new array in reverse order
			reverse[i] = letters[letters.length - 1 - i];
		}
		
		//Creates Boolean variable assuming the phrase is a palindrome
		boolean palindrome = true;
		
		//Goes through positions in both arrays
		for (int i = 0; i < letters.length; i++)
		{
			//Determines if the reverse order is the same as the original
			if (letters[i] != reverse[i])
			{
				//If a pair doesn't match, the phrase is not a palindrome
				palindrome = false;
			}
		}
		
		//If the boolean is remains true
		if (palindrome)
		{
			//Tell the user that the phrase was a palindrome
			System.out.println("This is a palindrome!");
		}
		//If the boolean is false
		else 
		{
			//Tell the user that the phrase isn't a palindrome
			System.out.println("This is not a palindrome.");
		}
		
	}

}

/*

Please enter any word or phrase: 
taco CAT
This is a palindrome!


Please enter any word or phrase: 
Never odd or   EvEn
This is a palindrome!


Please enter any word or phrase: 
tacocate
This is not a palindrome.

Please enter any word or phrase: 
1123211
This is a palindrome!


*/