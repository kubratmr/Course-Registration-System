package courseregistrationsystem;

public class CourseCatalogTree {

	private class Node{
		Course course;
		Node left,right;
		
		public Node(Course course) {
			
			this.course = course;
		}
		
	}
	private Node root;
	
	public void insertCourse(Course course) {
		root=insert(root,course);
	}
	
	public void printInOrderCourses() {
		printInOrder(root);
	}
	
	private Node insert(Node current,Course course) {
		if (current==null) {
			return new Node(course);
		}
		if (course.getCode().compareTo(current.course.getCode())<0) {
			current.left=insert(current.left, course);
		}
		else {
			current.right=insert(current.right, course);
		}
		return current;
	}
	
	
	private void printInOrder(Node node) {
		if(node!=null) {
			printInOrder(node.left);
			System.out.println(node.course.getCode()+ "->" + node.course.getName());
			printInOrder(node.right);
		}
		
	}
}
