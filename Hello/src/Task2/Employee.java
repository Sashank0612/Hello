package Task2;
class Employee {
 protected String name;
 protected double salary;

 public void setData(String name, double salary) {
     this.name = name;
     this.salary = salary;
 }
}

class Manager extends Employee {
 private String department;

 public void setDepartment(String department) {
     this.department = department;
 }

 public void display() {
     System.out.println("Manager Details:");
     System.out.println("Name      : " + name);
     System.out.println("Salary    : " + salary);
     System.out.println("Department: " + department);
 }
}




