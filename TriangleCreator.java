import java.util.Scanner;

public class TriangleCreator	{
	public static void main(String[] args)	{
		
		Scanner a = new Scanner(System.in);
		int stick1, stick2, stick3;
		System.out.println("Enter lenght of Stick 1:");
		stick1 = a.nextInt();
		System.out.println("Enter lenght of Stick 2:");
		stick2 = a.nextInt();
		System.out.println("Enter lenght of Stick 3:");
		stick3 = a.nextInt();
		
		if((stick1 < (stick2 + stick3)) && (stick2 < (stick1 + stick3)) && (stick3 < (stick1 + stick2)))	{
			System.out.println("you can make a triangle wi0th the three lengths.");
		}
		else	{
			System.out.println("You cannot make a triangle with the three lengths");
		}
	}
}