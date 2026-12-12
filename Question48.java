public class Question48 {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.setSalary(3500);
        System.out.println("Salary: " + employee.getSalary());

        employee.setSalary(-200);
        System.out.println("Salary after invalid update: " + employee.getSalary());
    }
}

class Employee {
    private double salary;

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary. Salary must be positive.");
        }
    }

    public double getSalary() {
        return salary;
    }
}
