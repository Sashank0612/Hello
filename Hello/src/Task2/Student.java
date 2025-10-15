package Task2;

public class Student {
private	String name;
private	int rollno;
private	double marks;
	
public void setData(String name,int rollno,double marks) {
	this.marks=marks;
	this.rollno=rollno;
	this.name=name;
}
public void displayData() {
	System.out.println("the details of students are: ");
	System.out.println("name :"+name);
	System.out.println("rollno :"+rollno);
	System.out.println("marks :"+marks);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Student s=new Student();
s.setData("Sashank",1175651266,80.5);
s.displayData();
	}

}
