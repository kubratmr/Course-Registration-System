package courseregistrationsystem;

import java.util.PriorityQueue;
import java.util.LinkedList; 
import java.util.Queue;


public class Course {
    private String code;
    private String name;
	private int capacity;
	private Time time;
	private LinkedList<Course> prerequisites;
	private Queue<Student> waitList;
	private LinkedList<Student>registeredStudents;
	
	
	public Course(String code, String name, int capacity, Time time) {

	    this.code = code;
	    this.name = name;
	    this.capacity = capacity;
	    this.time = time;

	    this.prerequisites = new LinkedList<>();

	    this.waitList = new PriorityQueue<>(
	        (s1, s2) -> {
	            
	            if (s1.getClassLevel() != s2.getClassLevel()) {
	                return Integer.compare(
	                    s2.getClassLevel(), s1.getClassLevel()
	                );
	            }
	        
	            return Integer.compare(
	                s1.getStudentID(), s2.getStudentID()
	            );
	        }
	    );

	    this.registeredStudents = new LinkedList<>();
	}

	public String getCode() {
		return code;
	}


	public void setCode(String code) {
		this.code = code;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getCapacity() {
		return capacity;
	}


	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}


	public Time getTime() {
		return time;
	}


	public void setTime(Time time) {
		this.time=time;
	}
	
	public void addPrerequisite(Course course) {
	    prerequisites.add(course);
	}

	public LinkedList<Course> getPrerequisites() {
	    return prerequisites;
	}


	public boolean isReachedCapacity() {
		return registeredStudents.size()>=capacity;
			
	}
	public boolean hasStudent(Student s) {
		return registeredStudents.contains(s);
	}
	public boolean hasWaitList() {
		return !waitList.isEmpty();
	}
	
	public void enrollStudent(Student s) {
		if (!registeredStudents.contains(s)) {
			registeredStudents.add(s);
		}
	}
	
	public void deleteEnrollment(Student s) {
		if (registeredStudents.contains(s)) {
			registeredStudents.remove(s);
		}
		
	}
	
	public void enqueueWaitList(Student s) {
		if (!waitList.contains(s)) {
			waitList.add(s);
		}
    }
	public Student dequeueWaitList() {
		return waitList.poll();
	}
	
	
}
