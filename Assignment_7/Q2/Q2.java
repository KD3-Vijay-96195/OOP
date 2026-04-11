package Q2;


	
	import java.util.Arrays;
	import java.util.Comparator;

	class Student {
	    private int roll;
	    private String name;
	    private String city;
	    private double marks;

	    public Student(int roll, String name, String city, double marks) {
	        this.roll = roll;
	        this.name = name;
	        this.city = city;
	        this.marks = marks;
	    }

	    public int getRoll() { return roll; }
	    public String getName() { return name; }
	    public String getCity() { return city; }
	    public double getMarks() { return marks; }

	    @Override
	    public String toString() {
	        return roll + " " + name + " " + city + " " + marks;
	    }
	}

	public class Q2 {
	    public static void main(String[] args) {
	        Student[] students = {
	            new Student(1, "Amit", "Pune", 85.5),
	            new Student(2, "Riya", "Mumbai", 92.0),
	            new Student(3, "Karan", "Pune", 92.0),
	            new Student(4, "Anita", "Mumbai", 85.5),
	            new Student(5, "Zoya", "Pune", 85.5)
	        };

	        Arrays.sort(students, new Comparator<Student>() {
	            @Override
	            public int compare(Student s1, Student s2) {
	                // 1st: city (descending)
	                int cityCompare = s2.getCity().compareTo(s1.getCity());
	                if (cityCompare != 0) return cityCompare;

	                // 2nd: marks (descending)
	                int marksCompare = Double.compare(s2.getMarks(), s1.getMarks());
	                if (marksCompare != 0) return marksCompare;

	                // 3rd: name (ascending)
	                return s1.getName().compareTo(s2.getName());
	            }
	        });

	        for (Student s : students) {
	            System.out.println(s);
	        }
	    }
	

}
