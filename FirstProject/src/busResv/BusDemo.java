package busResv;
import java.util.ArrayList;
import java.util.Scanner;

public class BusDemo {
	public static void main(String[] args) {
		
		ArrayList<Bus> Buses = new ArrayList<Bus>();
		Buses.add(new Bus(1,true,2));
		Buses.add(new Bus(2,false,50));
		Buses.add(new Bus(3,true,65));
		
		ArrayList<Booking> bookings = new ArrayList<Booking>();
		
		
		for(Bus b:Buses)
		{
			b.displayBusInfo();
		}
		
		System.out.println("Enter 1 to Book and 2 to Exit");
		Scanner scanner = new Scanner(System.in);
		int userOpt = scanner.nextInt();
		for(int i=0;i<userOpt;i++)
		{
			if(userOpt==1)
			{
				Booking booking = new Booking();
				if(booking.isAvaliable(bookings, Buses))
				{
					bookings.add(booking);
					System.out.println("Your booking is confirmed");
				}
				else
				{
					System.out.println("Sorry. Buses is full. Try another Buses or date.");
				}
			}
		}
	}
}