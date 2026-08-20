package java_intro;

import java.util.Scanner;

public class Train {

	String passengerName;
	int age;
	String source;
	String destination;
	int numberofTickets;

	static int totalTicketsBought = 0;
	static int totalamount = 0;
	static int price = 500;

	static Scanner sc = new Scanner(System.in);

	static {
		System.out.println("Welcome to Vande Express thank you for choosing us");
		
	}

	
	void bookTicket() {

		System.out.print("Enter number of tickets: ");
		numberofTickets = sc.nextInt();
		int ticketAmount = numberofTickets * price;
		totalTicketsBought += numberofTickets;
		totalamount += ticketAmount;
		System.out.println("Ticket booked successfully");
		System.out.println("---------------------------------------------");
	}

	
	void displayBookingDetails() {

		System.out.println("Passenger Name : " + passengerName);
		System.out.println("Age            : " + age);
		System.out.println("From           : " + source);
		System.out.println("Destination    : " + destination);
		System.out.println("Total Tickets  : " + numberofTickets);
		System.out.println("Total Amount   : " + numberofTickets*price);
		System.out.println("---------------------------------------------");
	}

	static void ticketCounter() {
		System.out.println("over all booking details ");
		System.out.println("total tickets booked  : " + totalTicketsBought);
		System.out.println("total amount collected : " + totalamount);

	}
	

	public static void main(String[] args) {

		Train passenger1 = new Train();
		passenger1.passengerName = "Ravi";
		passenger1.age = 25;
		passenger1.source = "Hyderabad";
		passenger1.destination = "Bangalore";
		passenger1.bookTicket();
		passenger1.displayBookingDetails();

		Train passenger2 = new Train();
		passenger2.passengerName = "Kiran";
		passenger2.age = 30;
		passenger2.source = "Chennai";
		passenger2.destination = "Hyderabad";

		passenger2.bookTicket();
		passenger2.displayBookingDetails();
		Train.ticketCounter();

		sc.close();
	}
}