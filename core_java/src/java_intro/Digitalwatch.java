package java_intro;

public class Digitalwatch {
	static String watchtype = "digital watch";
	String brand_name;
	int hours;
	int minutes;
	int seconds;
	double price;

	void displayTime() {
		System.out.println(hours + ":" + minutes + ":" + seconds);
	}

	void displayWatchDetails() {
		System.out.println("brand_name:" + brand_name);
		System.out.println("watchtype:" + watchtype);
		System.out.println("price:" + price);

	}

	void updateHour() {
		hours += 1;

	    if (hours >= 24) {
	        hours = 0;
	    }

	    System.out.println("hours updated");
	}

	void updateMinutes() {
		 minutes += 1;

		    if (minutes >= 60) {
		        minutes = 0;
		        updateHour();
		    }

		    System.out.println("minutes updated");
	}

	public static void main(String[] args) {
		Digitalwatch sc = new Digitalwatch();
		sc.brand_name = "rolex";
		sc.hours = 24;
		sc.minutes = 30;
		sc.price = 3000000;
		sc.seconds = 30;
		sc.displayTime();
		sc.displayWatchDetails();
		sc.updateHour();
		sc.updateMinutes();

	}

}
