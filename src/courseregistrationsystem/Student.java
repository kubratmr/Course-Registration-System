package courseregistrationsystem;

import java.util.LinkedList;



public class Student {

	private String nameSurname;
	private int studentID;
	private LinkedList<Course> enrolledCourses;
	private LinkedList<Course> completeCourses;
	private int classLevel;
	
	public Student(String nameSurname, int studentID, 
			int classLevel) {
	
		this.nameSurname = nameSurname;
		this.studentID = studentID;
		this.classLevel = classLevel;
		this.enrolledCourses = new LinkedList<>();
		this.completeCourses = new LinkedList<>();
		
	}


	public String getNameSurname() {
		return nameSurname;
	}


	public void setNameSurname(String nameSurname) {
		this.nameSurname = nameSurname;
	}


	public int getStudentID() {
		return studentID;
	}


	public void setStudentID(int studentID) {
		this.studentID = studentID;
	}


	public int getClassLevel() {
		return classLevel;
	}
	
	public boolean hasCompleted(Course course) {
	    return completeCourses.contains(course);
	}
	
	public boolean hasCourse(Course c) {
		return enrolledCourses.contains(c);
	}


	public void setClassLevel(int classLevel) {
		this.classLevel = classLevel;
	}

	public void completeCourse(Course course) {
	    if (!completeCourses.contains(course)) {
	        completeCourses.add(course);
	    }
	}
	  


	public void registerCourse(Course course) {
		if (!enrolledCourses.contains(course)) {
			enrolledCourses.add(course);
		}
		
	}
	
	
	public void deleteRegister(Course course) {
			if(enrolledCourses.contains(course)) {
				enrolledCourses.remove(course);
			}
	}
	
	
	
	public boolean isTimeConflicting(Course course) {
		for ( Course c: enrolledCourses) {
			if (c.getTime().equals(course.getTime())) {
				return true;
			}
		}
		return false;
	}

	
}
