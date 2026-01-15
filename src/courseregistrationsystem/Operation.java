package courseregistrationsystem;

public class Operation {
	
	public static final String ENROLL= "ENROLL";
    public static final String DELETE= "DELETE";
	

	String operationType;
	Student student;
	Course course;
	public Operation(String operationType, Student student, Course course) {
		
		this.operationType = operationType;
		this.student = student;
		this.course = course;
	}
	
}
