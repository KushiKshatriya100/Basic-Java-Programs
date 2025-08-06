 class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }
}


// EmployeeArray.java (new class)

 class EmployeeArray {
    private Employee[] employees;
    private int size;

    public EmployeeArray(int capacity) {
        employees = new Employee[capacity];
        size = 0;
    }

    public void addEmployee(Employee employee) {
        if (size < employees.length) {
            employees[size] = employee;
            size++;
        } else {
            System.out.println("Array is full. Cannot add more employees.");
        }
    }

    public void displayEmployees() {
        for (int i = 0; i < size; i++) {
            Employee employee = employees[i];
            System.out.println("Name: " + employee.getName());
            System.out.println("Age: " + employee.getAge());
            System.out.println("Salary: " + employee.getSalary());
            System.out.println();
        }
    }
}


// Main.java (updated)

public class Assignment12 {
    public static void main(String[] args) {
        EmployeeArray employeeArray = new EmployeeArray(3);

        Employee employee1 = new Employee("John Doe", 30, 50000.0);
        Employee employee2 = new Employee("Jane Doe", 25, 60000.0);
        Employee employee3 = new Employee("Bob Smith", 40, 70000.0);

        employeeArray.addEmployee(employee1);
        employeeArray.addEmployee(employee2);
        employeeArray.addEmployee(employee3);

        employeeArray.displayEmployees();
    }
}


// In this example:

// 1. We create a new class EmployeeArray to store and display an array of Employee objects.
// 2. The EmployeeArray class has methods addEmployee to add an Employee object to the array, and displayEmployees to display all the Employee objects in the array.
// 3. In the Main class, we create an instance of EmployeeArray and add Employee objects to it using the addEmployee method.
// 4. Finally, we call the displayEmployees method to display all the Employee objects in the array.