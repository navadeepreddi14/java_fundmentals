package java_intro;

public class Wrapperdata {

	Integer student_id;
	String student_name;
	String gender;
	String branch_name;
	String college_name;

	Wrapperdata(Integer student_id, String student_name, String gender, String branch_name, String college_name) {

		this.student_id = student_id;
		this.student_name = student_name;
		this.gender = gender;
		this.branch_name = branch_name;
		this.college_name = college_name;
	}

	void display() {
		System.out.println("Student ID: " + student_id);
		System.out.println("Student Name: " + student_name);
		System.out.println("Gender: " + gender);
		System.out.println("Branch Name: " + branch_name);
		System.out.println("College Name: " + college_name);
		System.out.println("------------------------------------");
	}

	public static void main(String[] args) {

		Wrapperdata sc = new Wrapperdata(101, "Navadeep", "Male", "CSE", "KIET");
		Wrapperdata sc1 = new Wrapperdata(102, "ravi", "male", "CSd", "KIET");

		sc.display();
		sc1.display();
	}
}