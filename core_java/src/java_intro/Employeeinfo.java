package java_intro;

public class Employeeinfo {
	static String empname = "raju";
	double monthly_sal = 5000;
	static int GST = 3;
	static int PF = 2;
	double net_monthly_sal=monthly_sal-(((monthly_sal * PF) / 100)+((monthly_sal * GST) / 100));
	double annaul_gst=(((monthly_sal * GST) / 100)*12);
	double annaual_pf=(((monthly_sal * PF) / 100)*12);;
	double annual_net_sal=net_monthly_sal*12;

	void calculateMonthlyPF() {
		double pf_monthly = (monthly_sal * PF) / 100;
		System.out.println("The monthly PF is:" + pf_monthly);
	}
	void calculateMonthlyGST() {
		double gst_monthly = (monthly_sal * GST) / 100;
		System.out.println("The monthly GST is:" + gst_monthly);

	}

	void calculateNetMonthlysalary() {
		System.out.println("Net monthly sal is:"+net_monthly_sal);
	}

	void calculateAnnualGST() {
		System.out.println("annal GST is "+annaul_gst);
		

	}

	void calculateAnnualPE() {
		System.out.println("annaual pf if :"+annaual_pf);

	}

	void calculateAnnualnetsalary() {
		System.out.println("annual net salary is: "+annual_net_sal);

	}

	void displayEmployeeDetails() {
		System.out.println("Employee Name:"+empname);
		System.out.println("monthly sal is :"+monthly_sal);
		System.out.println("net monthly sal:"+net_monthly_sal);
		System.out.println("annual sal is :"+annual_net_sal);
		
	}

	public static void main(String[] args) {
		Employeeinfo sc1 = new Employeeinfo();
		sc1.calculateMonthlyPF();
		sc1.calculateMonthlyGST();
		sc1.calculateNetMonthlysalary();
		sc1.calculateAnnualGST();
		sc1.calculateAnnualPE();
		sc1.calculateAnnualnetsalary();
		

	}

}
