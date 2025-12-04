
import java.util.ArrayList;
public class DeansList {

public class Course {

	private ArrayList<Student> roster; //collection of Student objects

	public Course() {
		roster = new ArrayList<Student>();
	}

	public ArrayList<Student> getDeansList() {
	   
		/* Type your code here */
		ArrayList<Student> deansList = new ArrayList<Student>();
		for ( int i = 0; i < roster.size(); i++) {
		   if (roster.get(i).getGPA() >= 3.5) {
		      deansList.add(roster.get(i));
		   }
		}
		return deansList;
	}

	public void addStudent(Student s) {
		roster.add(s);
	}
}

/*public class LabProgram {
	public static void main(String args[]) {
	  Course course = new Course();
      ArrayList<Student> deanList = new ArrayList<Student>();
      
      // Example students for testing
      course.addStudent(new Student("Henry", "Nguyen", 3.5));   
      course.addStudent(new Student("Brenda", "Stern", 2.0)); 
      course.addStudent(new Student("Lynda", "Robison", 3.2)); 
      course.addStudent(new Student("Sonya", "King", 3.9)); 
		
		deanList = course.getDeansList();
		System.out.println("Dean's list:");
		for (Student student: deanList) {
			System.out.println(student);
		}
	}   
	*/ 
}

