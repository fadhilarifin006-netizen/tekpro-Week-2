package id.ac.polban.employee.app;
import id.ac.polban.employee.model.Employee;
import id.ac.polban.employee.model.EmploymentType;
import id.ac.polban.employee.model.Department;
import id.ac.polban.employee.service.EmployeeService;

public class Soal2 {

    public static void main(String[] args) {
        System.out.println("=== DEMO STATIC METHOD & FIELD ===");
        
        System.out.println("Total Pegawai di awal: " + Employee.getTotalEmployees());
        
        double tawaranGaji = 3000000;
        System.out.println("Apakah gaji Rp" + tawaranGaji + " sesuai UMR? " + EmployeeService.isValidSalary(tawaranGaji)); 

        System.out.println("\n=== MEMBUAT OBJECT BARU ===");
        
        Department deptIT = new Department("IT");
        Department deptHR = new Department("HR");
        EmploymentType typeFullTime = new EmploymentType("Full-Time");

        Employee emp1 = new Employee(101, "Andi", deptIT, typeFullTime, 5000000);
        Employee emp2 = new Employee(102, "Budi", deptHR, typeFullTime, 4000000);

        System.out.println("Nama Pegawai 1: " + emp1.getName()); 
        System.out.println("Nama Pegawai 2: " + emp2.getName()); 

        System.out.println("\n=== CEK KEMBALI STATIC METHOD ===");
        
        System.out.println("Total Pegawai sekarang: " + Employee.getTotalEmployees()); // Output: 2

        System.out.println("\n=== MENGGUNAKAN SERVICE ===");
        
        EmployeeService service = new EmployeeService();
        service.addEmployee(emp1);
        service.addEmployee(emp2);

        System.out.println("Gaji awal Andi: Rp" + emp1.getSalary());
        
        service.raiseSalary(101, EmployeeService.DEFAULT_BONUS_RATE); 
        
        System.out.println("Gaji Andi setelah naik " + EmployeeService.DEFAULT_BONUS_RATE + "%: Rp" + emp1.getSalary());
    }
}

