/*

Program: AddCoins.Java          Last Date of this Revision: November 18, 2026

Purpose: The Adder game prompts a player for the answer to an addition problem. 
The Adder game creates a problem from 2 randomly selected integers between 0 and 20.
Adder allows the player three tries to enter a correct answer. If the correct answer is 
entered on the first try, the player is awarded 5 points. If the correct answer is 
entered on the second try, 3 points are awarded. The correct answer on the third 
try earns 1 point. If, after three tries, the correct answer is still not entered, the
player receives no points and the correct answer is displayed. The game continues until
999 is entered as an answer. At the end of the game, Adder displays the players score.

*/

package Mastery;

import java.util.Scanner;

//Class that runs the game, and manages user input and output
public class Adder {

	//Main method
	public static void main(String[] args) {

		//Creates a new scanner object
		Scanner input = new Scanner(System.in);
		
		//Declares and initializes variables to zero
		int score = 0, guess = 0;
		
		//Creates a while loop that continues until the user enters 999
		while (guess != 999)
		{
			//Creates a new AdditionProblem object called problem
			AdditionProblem problem = new AdditionProblem();
			
			//Calls the methods from the AdditionProblem class to get the random numbers
			//Displays the randomly generated equation to the user
			System.out.println(problem.getNum1() + " + " + problem.getNum2() + " = ");
			
			//Creates a for loop that keeps track of attempts up to 3 per equation
			for (int attempt = 1; attempt <= 3; attempt++)
			{
				//Gets the users answer
				guess = input.nextInt();
				
				//If user enters 999 the game stops
				if (guess == 999)
				{
					break;
				}
				
				//Calls the checkAnswer method to see if the users answer was correct
				if (problem.checkAnswer(guess))
				{
					//If the user's answer was correct on attempt 1
					if (attempt == 1)
					{
						//Adds five points to the total score
						score += 5;
					}
					
					//If the user is correct on the second attempt, they receive 3 points
					else if (attempt == 2)
					{
						score += 3;
					}
					
					//Otherwise they get 1 point
					else
					{
						score += 1;
					}
					
					break;
				}
				
				//When the user isn't correct
				else
				{
					//And it was their last attempt
					if (attempt == 3)
					{
						//Displays that the third attempt was also wrong
						//Displays the correct answer by calling the getAnswer method
						System.out.println("Wrong answer. The correct answer was " + problem.getAnswer());
					}
					
					//Otherwise it means they have at least one more attempt left
					else
					{
						//So the user is informed they were wrong and asked to try again
						System.out.println("Wrong answer. Enter another answer: ");
					}
				}
			}
			
		}
		
		//Once the user enters 999 to break out of the game, their score is displayed
		System.out.println("Your score is: " + score);
	}

}

/*

15 + 0 = 
15
1 + 10 = 
11
2 + 17 = 
19
0 + 8 = 
999
Your score is: 15


20 + 3 = 
21
Wrong answer. Enter another answer: 
25
Wrong answer. Enter another answer: 
20
Wrong answer. The correct answer was 23
2 + 17 = 
19
11 + 14 = 
23
Wrong answer. Enter another answer: 
25
2 + 10 = 
999
Your score is: 8

*/
