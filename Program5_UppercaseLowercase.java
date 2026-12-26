package weekAssignment1;

public class Program5_UppercaseLowercase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		char letter='G';
		int letterValue=(int)letter;
		
		if(letterValue >=65 && letterValue<=90)
		{
			System.out.print(letter);
			System.out.println(" is an uppercase letter.");
		}
		else if(letterValue >=97 && letterValue <=122)
		{
			System.out.print(letter);
			System.out.println(" is an Lowercase letter.");
		}
		else
		{
			System.out.println("Entered value is not an letter.");
		}

	}

}
