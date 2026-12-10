/*

Program: CountConsonants.Java          Last Date of this Revision: December 10, 2026

Purpose: Create a CountConsonants application that prompts the user for a string and 
then displays the number of consonants in the string.

*/

package Mastery;

import java.util.Scanner;

public class CountConsonants {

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
		
		char[]vowels = {'a', 'e', 'i', 'o', 'u'};
		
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
		
		//Creates a variable to count how many letters are consonants
		int consonants = 0;
		
		//Creates a loop that goes through each character in the phrase
		for(int i = 0; i < newPhrase.length(); i++)
		{
			//Stores the letter as the variable letter 
			char letter = newPhrase.charAt(i);
			
			//Creates a boolean variable that assumes the character is not a vowel
			boolean isVowel = false;
			
			//Compares letter to each vowel in the array
			for (int i1 = 0; i1 < vowels.length; i1++)
			{
				//Determine if the letter is a vowel
				if(letter == vowels[i1])
				{
					//If yes, changes boolean to true
					isVowel = true;
				}
			}
			
			//If the boolean returns that the letter is not a vowel
			if(isVowel == false)
			{
				//1 is added to the count of consonants
				consonants++;
			}
		}
		
		
		//Displays the number of consonants to the user
		System.out.println("Number of consonants: " + consonants);
		
	}
}

/*

Please enter any word or phrase: 
Hello World! :)
Number of consonants: 7

Please enter any word or phrase: 
Hi, 10110101011 how are you?
Number of consonants: 5


*/