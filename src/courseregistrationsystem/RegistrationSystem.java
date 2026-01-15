package courseregistrationsystem;


import java.util.HashMap;


public class RegistrationSystem {
HashMap<Integer, Student>students;
HashMap<String, Course>courses;
CourseCatalogTree courseCatalog;
UndoOperations u = new UndoOperations();



public RegistrationSystem() {
	
students = new HashMap<>();
courses = new HashMap<>();
courseCatalog = new CourseCatalogTree();
}

public void addStudent(Student student) {
	if (student == null) return;
	
	if (!students.containsKey(student.getStudentID())){
	
	students.put(student.getStudentID(), student);
	}
}

public void addCourse(Course course) {
	if (course == null) return;
	if(!courses.containsKey(course.getCode())) {
		courses.put(course.getCode(), course);
		courseCatalog.insertCourse(course);
	}
	
}
public Student findStudentByID(int studentID) {
	return students.get(studentID);
}
public Course findCourseByCode(String courseCode) {
	return courses.get(courseCode);
}
 public void enrollStudentInCourse(Student student,Course course) {
	 if( student==null || course==null) {
		 return;
	 }
	 
	 if (student.hasCourse(course)) {
		 return;
	 }
	 
	 
	 
	 for (Course p : course.getPrerequisites()) {
	        if (!student.hasCompleted(p)) {
	            return;
	        }
	    }
	 
	 if (student.isTimeConflicting(course)) {
		 return;
	 }
	 
	 if(course.isReachedCapacity()) {
		 course.enqueueWaitList(student);
		 return;
	 }
	 
		student.registerCourse(course);
		course.enrollStudent(student);
	    u.pushEnrollment(student, course);
 }
 
 public void dropStudentFromCourse(Student student,Course course) {
     if( student==null || course==null) {
	     return;
     }
     if (!course.hasStudent(student)) {
    	 return;
		
	}
     student.deleteRegister(course);
     course.deleteEnrollment(student);
     
     u.pushDeletion(student, course);
     if (course.hasWaitList()) {
		Student s = course.dequeueWaitList();
		if (s!=null && !s.isTimeConflicting(course)) {
			s.registerCourse(course);
			course.enrollStudent(s);
		}
	 }
 
   }
}
