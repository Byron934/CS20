package SkillBuilders;

import java.util.Scanner;

public class CountLetters {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter any short phrase: ");
		String phrase = input.nextLine();
		
		int count = 0;
		
		for (int i = 0; i < phrase.length(); i++)
		{
			if (Character.isLetter(phrase.charAt(i)))
			{
				count++;
			}
		}

		System.out.println("Number of letter in the phrase is: " + count);
		
	}

}
