package java_intro;

class Student {
    // Instance Variables
    int studentId;
    String studentName;
    int englishMarks;
    int teluguMarks;
    int hindiMarks;
    int totalMarks;
    double percentage;

    // Static Variable
    static String collegeName = "ABC College";

    // Constructor
    Student(int studentId, String studentName, int englishMarks, int teluguMarks, int hindiMarks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.englishMarks = englishMarks;
        this.teluguMarks = teluguMarks;
        this.hindiMarks = hindiMarks;
    }

    // Method to calculate total marks
    void calculateTotal() {
        totalMarks = englishMarks + teluguMarks + hindiMarks;
    }

    // Method to calculate percentage
    void calculatePercentage() {
        percentage = totalMarks / 3.0;
    }

    // Method to display student details
    void displayStudent() {
        System.out.println("College Name : " + collegeName);
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("English Marks: " + englishMarks);
        System.out.println("Telugu Marks : " + teluguMarks);
        System.out.println("Hindi Marks  : " + hindiMarks);
        System.out.println("Total Marks  : " + totalMarks);
        System.out.println("Percentage   : " + percentage + "%");
        System.out.println("------------------------------");
    }


    public static void main(String[] args) {

        // Create two student objects
        Student s1 = new Student(101, "Rahul", 85, 90, 88);
        Student s2 = new Student(102, "Priya", 78, 82, 80);

        // Calculate and display first student details
        s1.calculateTotal();
        s1.calculatePercentage();
        s1.displayStudent();

        // Calculate and display second student details
        s2.calculateTotal();
        s2.calculatePercentage();
        s2.displayStudent();
    }
}