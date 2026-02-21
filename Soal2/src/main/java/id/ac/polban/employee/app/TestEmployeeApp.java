package id.ac.polban.employee.app;


import id.ac.polban.employee.model.*;

public class TestEmployeeApp {
    public static void main(String[] args) {
        System.out.println("Memanggil File JAR Berhasil!");

        Department deptHR = new Department("Human Resources");
        EmploymentType typePT = new EmploymentType("Part-Time");
        
        Employee empBaru = new Employee(1, "Budi", deptHR, typePT, 5000000);
        
        System.out.println("Id: " + empBaru.getId());
        System.out.println("Name: " + empBaru.getName());
        System.out.println("Department: " + empBaru.getDepartment().getName());
        System.out.println("Type: " + empBaru.getType());
        System.out.println("Salary: " + empBaru.getSalary());
    }
}