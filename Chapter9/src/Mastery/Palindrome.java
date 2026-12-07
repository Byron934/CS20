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
		
		System.out.println("Please enter any word or phrase: ");
		
		//Gets the users answer
		String phrase = input.nextLine();
		
		phrase = phrase.toLowerCase();
		
		String newPhrase = "";
		
		for (int i = 0; i < phrase.length(); i++)
		{
			char letter = phrase.charAt(i);
			
			if (letter >= 'a' && letter <= 'z')
			{
				newPhrase = newPhrase + letter;
			}
		}

		char[] letters = new char[newPhrase.length()];
		
		for (int i = 0; i < newPhrase.length(); i++)
		{
			letters [i] = newPhrase.charAt(i);
		}
		
		char[] reverse = new char[letters.length];
		
		for (int i = 0; i < letters.length; i++)
		{
			reverse[i] = letters[letters.length - 1 - i];
		}
		
		boolean palindrome = true;
		
		for (int i = 0; i < letters.length; i++)
		{
			if (letters[i] != reverse[i])
			{
				palindrome = false;
			}
		}
		
		if (palindrome)
		{
			System.out.println("This is a palindrome!");
		}
		else 
		{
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