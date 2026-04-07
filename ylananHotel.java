import java.util.Scanner;

public class ylananHotel {

	static Scanner sc = new Scanner(System.in);
	static int[][] hotel = new int[7][5];

	public static void main(String[] args) {

		int choice;

		do {

			System.out.println(

					"\n=== HOTEL RESERVATION SYSTEM ===\n"

							+ "1.View all rooms\r\n"

							+ "2.Check-in (reserve a room)\r\n"

							+ "3.Check-out (free a room)\r\n"

							+ "4.Exit program");

			System.out.print("Enter choice: ");

			choice = sc.nextInt();

			switch(choice){

			case 1:
				roomStatus();
				break;
			case 2:
				checkIn();
				break;
			case 3:
				checkOut();
				break;
			case 4:
				System.out.println("=====THANK YOU=====\n"
						+ "Exiting program...");
                break;

            default:
                System.out.println("Invalid choice Please try again!");

			}

		}while(choice != 4);



	}
	

	public static void roomStatus() {

		System.out.println("\n===Room Status===");
		System.out.print("         -----ROOMS-----");

		for(int i = hotel.length - 1; i >= 0; i--) {
			System.out.print("\nFloor "+ (i+1) + ": ");
			for(int j = 0; j < hotel[i].length;j++) {
				System.out.print( "["+ hotel[i][j] + "]");
			}
		}
	}
	

	public static void checkIn() {

		System.out.println("\n==Welcome==");

		System.out.print("\nEnter floor (1-7): ");
		int floor = sc.nextInt();

		System.out.print("Enter room (1-5): ");
		int room = sc.nextInt();

		if(floor < 1 || floor > 7) {
			System.out.println("Invalid Input Please Choose (1-7) only");
			return;
		}

		if(room < 1 || room > 5) {
			System.out.println("Invalid Input Please Choose (1-5) only");
			return;
		}

		if(hotel[floor - 1][room - 1] == 0) {
			hotel[floor - 1][room - 1] = 1;
			System.out.println("Check-in successful!");
		} else {
			System.out.println("Room already occupied");
		}
	}
	
	
	public static void checkOut() {

		System.out.println("\n== Check-Out ==");

		System.out.print("Enter floor (1-7): ");
		int floor = sc.nextInt();

		System.out.print("Enter room (1-5): ");
		int room = sc.nextInt();

		if (floor < 1 || floor > 7 || room < 1 || room > 5) {
			System.out.println("Invalid input!");
			return;
		}

		if (hotel[floor - 1][room - 1] == 1) {
			hotel[floor - 1][room - 1] = 0;
			System.out.println("Check-out successful!");
		} else {
			System.out.println("Room is already available!");
		}
	}
}

