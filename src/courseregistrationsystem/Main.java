package courseregistrationsystem;

public class Main {
	public static void main(String[] args) {

        System.out.println("-----------------------------------");
        System.out.println(" UNIVERSITY COURSE REGISTRATION ");
        System.out.println("-----------------------------------\n");

        RegistrationSystem system = new RegistrationSystem();

       
        Time t1 = new Time("Monday", 10, 12);
        Time t2 = new Time("Monday", 12, 14);
        Time t3 = new Time("Monday", 10, 12);

        
        Course math = new Course("MATH100", "Math I", 1, t1);
        Course programming = new Course("CSE101", "Introduction to Programming", 1, t2);
        Course physics = new Course("PHY101", "Physics I", 10, t3);

        system.courses.put(math.getCode(), math);
        system.courses.put(programming.getCode(), programming);
        system.courses.put(physics.getCode(), physics);

        
        Student s1 = new Student("Aytaç Ertok", 101, 1);
        Student s2 = new Student("Kübra Temur", 102, 1);
        Student s3 = new Student("Emir Temur", 103, 1);

        system.students.put(101, s1);
        system.students.put(102, s2);
        system.students.put(103, s3);

        
        System.out.println("\n ENROLLMENT CONTROLS ");

        System.out.println("Aytaç --> MATH100");
        system.enrollStudentInCourse(s1, math);

        System.out.println("Kübra --> MATH100  (waitlist)");
        system.enrollStudentInCourse(s2, math);

        System.out.println("Aytaç --> PHY101 (time conflict)");
        system.enrollStudentInCourse(s1, physics);

        System.out.println("Emir --> CSE101");
        system.enrollStudentInCourse(s3, programming);

        
        System.out.println("\n CURRENT SITUATION ");
        System.out.println("Aytaç enrolled in MATH100 ? " + math.hasStudent(s1));
        System.out.println("Kübra enrolled in MATH100 ? " + math.hasStudent(s2));
        System.out.println("Aytaç enrolled in PHY101 ? " + physics.hasStudent(s1));
        System.out.println("Emir enrolled in CSE101 ? " + programming.hasStudent(s3));
        
        
        System.out.println("\n UNDO OPERATION ");

        System.out.println(" Undo last operation ");
        system.u.undoOperation();

        System.out.println("AFTER UNDO OPERATION:");
        System.out.println("Emir enrolled in CSE101 ? " + programming.hasStudent(s3));

        System.out.println("\n UNDO AGAIN ");
        system.u.undoOperation();

        System.out.println("\n UNDO ON EMPTY STACK");
        system.u.undoOperation();

        
        System.out.println("\n FINAL ");
        System.out.println("Aytaç enrolled in MATH100? " + math.hasStudent(s1));
        System.out.println("Kübra enrolled in MATH100? " + math.hasStudent(s2));
        System.out.println("Emir enrolled in CSE101? " + programming.hasStudent(s3));
    }
	}


