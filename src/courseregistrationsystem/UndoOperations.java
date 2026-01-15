package courseregistrationsystem;

import java.util.Stack;



public class UndoOperations {

 private Stack<Operation> operations;

public UndoOperations() {
	
   operations=new Stack<>();
}
 
public void pushEnrollment(Student student,Course course) {
	operations.push(new Operation(Operation.ENROLL, student, course));
}

public void pushDeletion(Student student, Course course) {
	operations.push(new Operation(Operation.DELETE, student, course));
}

public void undoOperation() {
    if (operations.isEmpty()) return;

    Operation o = operations.pop();

    if (o.operationType.equals(Operation.ENROLL)) {
       
        o.student.deleteRegister(o.course);
        o.course.deleteEnrollment(o.student);
    }
    else if (o.operationType.equals(Operation.DELETE)) {
       
        o.student.registerCourse(o.course);
        o.course.enrollStudent(o.student);
    }
}

}
