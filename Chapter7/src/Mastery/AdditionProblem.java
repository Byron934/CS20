package Mastery;

//Class handles numbers and calculations
public class AdditionProblem {

	//Declare variables for the 2 randomly generated numbers and the calculated answer
	//They are only accessible to this class
	private int num1, num2, answer;
	
	//Creates a constructor method
	public AdditionProblem()
	{
		//Randomly generates a number between 0 - 20 inclusive, two times
		num1 = (int)(Math.random() * 21);
		num2 = (int)(Math.random() * 21);
		
		//Calculates the answer to the addition equation
		answer = num1 + num2;
	}
	
	//Creates a helper method that returns the first randomly generated number
	public int getNum1()
	{
		return num1;
	}
	
	//Creates a helper method that returns the second randomly generated number
	public int getNum2()
	{
		return num2;
	}
	
	//Creates a helper method to check if the user's guess is the same as the answer
	public boolean checkAnswer(int guess)
	{
		//Returns True or False
		return guess == answer;
	}
	
	//Creates a helper method that simply returns the correct answer
	public int getAnswer()
	{
		return answer;
	}
}
