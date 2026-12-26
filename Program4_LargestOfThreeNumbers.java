package weekAssignment1;

public class Program4_LargestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=25, b=48, c=36;
		int largestNumber=0;
		
		if(a>=b && a>=c)
		{
			largestNumber=a;
		}
		else if (b>=a && b>=c)
		{
			largestNumber=b;
		}
		else
		{
			largestNumber=c;
		}
		
		System.out.println("Largest Number : " +largestNumber);
	}

}
