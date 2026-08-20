package java_intro;

import java.util.Scanner;

public class Zoomcar {
	static {
		System.out.println("            *----*welcome Zoom car rentals*----*       ");
		System.out.println("-----------------------------------------------------");
	}

	int rentdays;

	String nameComp() {
		return "Zoom car";
	}

	int dailyRentprice() {
		return 1500;
	}

	int fixedInsurence() {
		return 500;
	}

	int totalcost() {
		return (dailyRentprice() * rentdays) + fixedInsurence();
	}

	public static void main(String[] args) {

		Zoomcar car = new Zoomcar();

		Scanner sc = new Scanner(System.in);

		System.out.println("ENTER THE NUMBER OF DAYS: ");
		car.rentdays = sc.nextInt();

		System.out.println("Company Name: " + car.nameComp());
		System.out.println("Daily Rent Price: " + car.dailyRentprice());
		System.out.println("Fixed Insurance: " + car.fixedInsurence());
		System.out.println("Total Cost: " + car.totalcost());

		sc.close();
	}
}