import java.util.Scanner;

public class Book {

	public static void main(String[] args) {
		Cinema cin = new Cinema();
		cin.setValues();
		int ans = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to our cinema,");
		do {  
				
		   System.out.println("Press '1' for availability,\nPress '2' to book,\nPress '3' to exit:");
		   ans = sc.nextInt();
		   
		   if (ans == 1) {
			   cin.showAvailability();
		   
		   } else if(ans == 2) {
			   System.out.println("Choose hall: (1 to 2)");
			   int hall = sc.nextInt();
			   System.out.println("Projection '1' for evening, '2' for night");
			   int proj = sc.nextInt();
			   System.out.print("Line: ");
			   int line = sc.nextInt();
			   System.out.print("Seat: ");
			   int seat = sc.nextInt();
			   cin.reservation(hall, proj, line, seat);   
		   }
			   		
	} while (ans != 3);
     sc.close();


	}
}