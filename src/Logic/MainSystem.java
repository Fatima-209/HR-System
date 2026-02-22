package Logic;

import java.util.ArrayList;
import java.io.*;
import java.text.DecimalFormat;
import java.util.logging.Logger;
import java.util.logging.Level;
import javax.swing.JOptionPane;

/**
 *
 * @author 202302052
 */
public class MainSystem {

    private ArrayList<Employee> employees;
    private ArrayList<Department> departments;
    private final String filePath = "startup.txt"; //  the data file used in startup
    private boolean dataLoaded = false; //used to be sure that statup.txt loadones only

    public MainSystem() {
        this.employees = new ArrayList<>();
        this.departments = new ArrayList<>();
    }

    public void loadData() {
        departments.clear();
        employees.clear();
        Department.resetIdCounter();  // Make sure ID starts from 1 every time

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            int totalDepartments = Integer.parseInt(reader.readLine().trim());
            for (int i = 0; i < totalDepartments; i++) {
                String name = reader.readLine();
                String location = reader.readLine();
                int empCount = Integer.parseInt(reader.readLine());

                Department dept = new Department(name, location);
                departments.add(dept);
                int employeeId = 1; // Reset per department
                for (int j = 0; j < empCount; j++) {
                    String fname = reader.readLine();
                    String lname = reader.readLine();
                    char gender = reader.readLine().charAt(0);
                    String address = reader.readLine();
                    int scale = Integer.parseInt(reader.readLine());

                    Employee emp = new Employee(fname, lname, gender, address, scale, dept.getId());
                    emp.setEmpId(employeeId++); // Assign sequential ID per department
                    employees.add(emp);
                }

            }

        } catch (IOException | NumberFormatException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(String.valueOf(departments.size()));
            writer.newLine();

            for (Department dept : departments) {
                writer.write(dept.getName());
                writer.newLine();
                writer.write(dept.getLocation());
                writer.newLine();

                ArrayList<Employee> deptEmps = new ArrayList<>();
                for (Employee emp : employees) {
                    if (emp.getDepartmentId() == dept.getId()) {
                        deptEmps.add(emp);
                    }
                }

                writer.write(String.valueOf(deptEmps.size()));
                writer.newLine();

                for (Employee emp : deptEmps) {
                    writer.write(emp.getFirstName());
                    writer.newLine();
                    writer.write(emp.getLastName());
                    writer.newLine();
                    writer.write(String.valueOf(emp.getGender()));
                    writer.newLine();
                    writer.write(emp.getAddress());
                    writer.newLine();
                    writer.write(String.valueOf(emp.getSalaryScale()));
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            System.err.println("Error writing file with BufferedWriter: " + e.getMessage());
        }
    }

    public void ensureUnassignedDepartmentExists() {
        for (Department d : departments) {
            if (d.getId() == 0) {
                return; // already exists
            }
        }

        Department unassigned = new Department("Unassigned", "N/A");
        try {
            java.lang.reflect.Field idField = Department.class.getDeclaredField("id");
            idField.setAccessible(true);
            idField.setInt(unassigned, 0); // force ID = 0
        } catch (Exception e) {
            System.err.println("Could not assign ID 0 to unassigned department: " + e.getMessage());
        }
        departments.add(0, unassigned);
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void addDepartment(Department d) {
        departments.add(d);
    }

    public void addEmployee(Employee e) {
        if (e.getDepartmentId() == 0) {
            ensureUnassignedDepartmentExists();
        }
        employees.add(e);
    }

    public void removeEmployee(Employee e) {
        employees.remove(e);
    }

    public void deleteDepartment(Department d) {
        employees.removeIf(e -> e.getDepartmentId() == d.getId());
        departments.remove(d);
    }

    // method to generate payroll report
    public void generatePayrollReport() {
        String fileName = "payroll.txt";
        double companyTotal = 0;

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Department dept : departments) {
                writer.println("Department: " + dept.getName());
                writer.println("---------------------------");

                double deptTotal = 0;

                for (Employee emp : employees) {
                    if (emp.getDepartmentId() == dept.getId()) {
                        double fortnightPay = emp.getSalaryScale() / 26.0;
                        deptTotal += fortnightPay;
                        writer.printf("ID: %d, Name: %s, Fortnight Pay: %.2f%n",
                                emp.getEmdId(), emp.getFullName(), fortnightPay);
                    }
                }

                writer.printf(">> Department Total: %.2f%n%n", deptTotal);
                companyTotal += deptTotal;
            }

            writer.println("========================================");
            writer.printf("Company Total Payroll: %.2f%n", companyTotal);

            System.out.println("Payroll report generated successfully: " + fileName);

        } catch (IOException e) {
            System.err.println("Error writing payroll report: " + e.getMessage());

        }
    }

    public void loadDataOnce() {
        System.out.println("hi");
        if (!dataLoaded) {

            loadData();
            dataLoaded = true;
        }
    }

}
/*
      public void generatePayrollReport() throws IOException {
        DecimalFormat df = new DecimalFormat("#0.000");
        double totalCompanyPay = 0.0; // Will store the total pay for all departments

        FileWriter file = new FileWriter("payroll.txt");
        BufferedWriter output = new BufferedWriter(file);
        // Loop through departments using index-based for loop
        for (int i = 0; i < departments.size(); i++) {
            Department dep = departments.get(i); // Get the current department
            output.write("Department: " + dep.getName()+ " (ID: " + dep.getId() + ")");
            output.newLine(); // Go to new line

            double totalDepPay = 0.0; // Total pay for this department

            // Get list of employees in this department
            Emp = getEmployees();

            // Loop through employees in this department
            //BEGIN inner loop
            for (int j = 0; j < employees.size(); j++) {
                    getEmployees(); 
                // Calculate 2-week pay: annual salary divided by 26
                double fortnightPay = emp.getInitialPayLevel() / 26.0;

                // Add this employee's pay to department total
                totalDepPay += fortnightPay;

                // Write employee details to the file
                output.write("  Name: " + emp.getFirstName() + " " + emp.getLastName()
                        + ", ID: " + emp.getEmpId()
                        + ", 2-week Pay: $" + df.format(fortnightPay));
                output.newLine(); // Go to next line
            }//END inner loop 

            // After listing all employees, write department total
            output.write("  --> Total Pay for Department " + dep.getDepName() + ": " + df.format(totalDepPay));
            output.newLine();
            output.newLine(); // Add extra line between departments

            // Add this department's total to the company total
            totalCompanyPay += totalDepPay;
        }

        // After all departments, write the company total at the end
        output.write("==== Total Pay for Company: $" + df.format(totalCompanyPay) + " ====");
        output.newLine();

        // Close the writer (very important)
        output.close();
    }  
    
    
}
    /*
    public void createDepartment(String name, String location) {
        Department dep = new Department(name, location);
        departments.add(dep);
    }

    public Department findDepartmentById(int depId) {
        for (int m = 0; m < departments.size(); m++) {
            if (departments.get(m).getDepId() == depId) {
                return departments.get(m);
            }
        }
        return null; // Department not found
    }

    public void alterDepartmentDetails(String newName, String newLocation) {

        Department dep = new Department();

        if (newName != null && !newName.isEmpty()) {
            dep.setDepName(newName);
        }

        if (newLocation != null && !newLocation.isEmpty()) {
            dep.setLocation(newLocation);
        }

    }

public String designateHead(int empId, Department dep) {

        if (dep == null) {
            return "Department not found.";
        }

        if (dep.getHead() != null) {
            return "Department already has a head.";
        }
        employees = dep.getEmployees();
        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            if (e.getEmpId() == empId) {
                // Check if employee belongs to the selected department
                if (e.getDepartment() != dep) {
                    return "Employee does not belong to this department.";
                }

                dep.setHead(e);
                return "Employee " + e.getFirstName() + " is now head of department " + dep.getDepName() + ".";
            }
        }
        return "Employee not found in this department.";
    }

    public boolean deletedepartment(int depId) {
        Department dep = findDepartmentById(depId);
        if (dep == null) {
            throw new IllegalArgumentException("Department with ID " + depId + " not found.");
        }

        if (!dep.getEmployees().isEmpty()) {
            throw new IllegalStateException("Cannot delete department. It still has employees.");
        }
        departments.remove(dep);
        return true; // Successfully deleted
    }

    

    
    
    
    
    
    
    
    public String displayDepartments() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < departments.size(); i++) {
            result.append(departments.get(i).toString()).append("\n");
        }

        return result.toString();
    }

    // helper method to find the employee id
    public Employee findEmployeeById(int empID) {
        for (Employee emp : employees) {
            if (emp.getEmpId() == empID) {
                return emp;
            }
        }
        return null;
    }

    public void saveData2() throws IOException {
        try (
                ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("employees.dat"))) {
            out.writeObject(employees);
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MainSystem.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(MainSystem.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    /**
     * Adds a new employee to the system after validating all input
     * fields.Generates a unique employee ID, persists the data, and returns a
     * user-friendly message. Returns a success message with the new employee's
     * ID if added, or an error message if not.
     *
     * @return A message indicating whether the employee was added successfully
     * or describing the error encountered.
     *
    public String addEmployee(String firstName, String lastName, String gender, String address, double initialPayLevel) {
        try {
            Employee newEmp = new Employee(firstName, lastName, gender, address, initialPayLevel);
            employees.add(newEmp);
            saveData();
            return "Employee added successfully with Id " + newEmp.getEmpId();
        } catch (IllegalArgumentException e) {
            return "Invalid input: " + e.getMessage();
        } catch (NullPointerException e) {
            return "Null input encountered: " + e.getMessage();
        } catch (IOException e) {
            return "Unexpected error: " + e.getMessage();
        }
    }

    // This function will save the employee and serialize it
    /**
     * Name: loadData Purpose: Its job is to restore (load back) the list of
     * employees from the file employees.dat into the program’s memory. This
     * would allows us to remember all employees that were saved in a previous
     * run of the program.
     *
     *
    public void loaddata() {
        File file = new File("employees.dat");
        /**
         * It looks for the file and if it exist, then it it means that we've
         * saved employees before if its not, then its first time running the
         * program and there's nothing to load
         *
        if (file.exists()) {
            /**
             * It opens the file for reading It wraps the file stream in an
             * ObjectInputStream, which lets you read whole Java objects (not
             * just text or bytes).
             *
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
                employees = (ArrayList<Employee>) in.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error loading employees: " + e.getMessage());
            }
        }
    }

    // To ensure that the next id is correcr after reopening the program
    // Call this 
    public void updateNextEmployeeId() {
        int maxId = 0;
        for (Employee emp : employees) {
            if (emp.getEmpId() > maxId) {
                maxId = emp.getEmpId();
            }
        }
        Employee.setNextID(maxId + 1);
    }

    /**
     * Name: listEmployeesInDepartment purpose: display a list of all employees
     * currently assigned to a selected department of the user’s choosing
     *
     * @param depId, You must provide a department ID (depId) to get employees
     * for that department.
     * @return
     * @return: The method returns a list of Employee objects.
     * @throws DepartmentNotFoundException req (10)
     *
    public ArrayList<Employee> listEmployeesInDepartment(int depId) throws DepartmentNotFoundException {
        Department dep = findDepartmentById(depId);
        // if the department is not found
        if (dep == null) {
            throw new DepartmentNotFoundException("Department with the ID" + depId + " not found");
        }
        ArrayList<Employee> employees = dep.getEmployees();
        if (employees == null) {
            return new ArrayList<>();
        }
        return employees;
    }

    /**
     * Name: deleteEmployee Purpose: Deletes an employee with a specific ID from
     * both the system-wide employee list and their assigned department. Also
     * updates the persistent data file after deletion.
     *
     * @param empID The unique ID of the employee to be deleted.
     *
     * @throws EmployeeNotFoundException If no employee with the given ID is
     * found in the system.
     * @throws InvalidEmployeeIdException If the provided employee ID is not a
     * positive number.
     * @throws DataCorruptionException If the employee list is not properly
     * initialized.
     *
    public void deleteEmployee(int empID)
            throws EmployeeNotFoundException, InvalidEmployeeIdException, DataCorruptionException {
        if (empID <= 0) {
            throw new EmployeeNotFoundException("Employee with ID " + empID + " not found.");
        }
        if (employees == null) {
            throw new DataCorruptionException("Employee list is not initialized");
        }
        Employee empToDelete = findEmployeeById(empID);

        if (empToDelete == null) {
            throw new IllegalArgumentException("Employee with ID " + empID + " not found.");
        }
        Department dep = empToDelete.getDepartment();
        if (dep != null) {
            dep.getEmployees().remove(empToDelete);
        }
        employees.remove(empToDelete);
        try {
            saveData();
        } catch (IOException ex) {
            throw new RuntimeException("Failed to save employees after deletion.", ex);

        }
    }

    /**
     * Name: assignEmployeeToDep Purpose: Assigns an employee to a new
     * department, ensuring all business rules are followed.
     *
     * @param empID, depId
     * @throws DepartmentNotFoundException if the department does not exist.
     * @throws EmployeeNotFoundException if the employee does not exist.
     * @throws InvalidEmployeeIdException if the employee ID is invalid.
     * @throws AssignmentException if the employee is currently a department
     * head.
     * @throws DataCorruptionException if saving data fails.
     *
    public void assignEmployeeToDep(int empID, int depId)
            throws DepartmentNotFoundException,
            EmployeeNotFoundException,
            InvalidEmployeeIdException,
            AssignmentException,
            DataCorruptionException {
        // If the employee has not been found it will throw an exception
        Employee empToAssign = findEmployeeById(empID);
        if (empToAssign == null) {
            throw new EmployeeNotFoundException("Employee with ID " + empID + " has not been found");
        }
        // if the department has not been found it will throw an exception
        Department newDept = findDepartmentById(depId);
        if (newDept == null) {
            throw new DepartmentNotFoundException("Department with Id " + depId + " has not been found");
        }
        // finds the current department if any
        Department oldDep = empToAssign.getDepartment();
        // checks if the employee is the head of their department
        if (oldDep != null && oldDep.getHead() == empToAssign) {
            throw new AssignmentException("Cannot transfer an "
                    + "employee who is a head,"
                    + " unless a new head has been assigned");
        }
        // remove the employee from the current department
        if (oldDep != null) {
            oldDep.getEmployees().remove(empToAssign);
            empToAssign.setDepartment(null);
        }
        // Add the employee to the new department
        newDept.getEmployees().add(empToAssign);
        empToAssign.setDepartment(newDept);
        try {
            saveData();
        } catch (IOException ex) {
            throw new DataCorruptionException("Failed to save employees after assignment.");
        }
    }

    /**
     * Updates the details of an employee. Only fields provided with valid,
     * non-empty values are updated; others remain unchanged. The employee's ID
     * cannot be changed.
     *
     * @param empId The ID of the employee to update.
     * @param newFirstName New first name (or null/blank to leave unchanged).
     * @param newLastName New last name (or null/blank to leave unchanged).
     * @param newGender New gender ("M" or "F", or null/blank to leave
     * unchanged).
     * @param newAddress New address (or null/blank to leave unchanged).
     * @param newPayScale New pay scale (1–8, or <=0 to leave unchanged).
     * @throws EmployeeNotFoundException if the employee does not exist.
     * @throws IllegalArgumentException if any provided value is invalid.
     * @throws IOException if saving the updated data fails.
     *
    public void alterEmployeeDetails(
            int empId,
            String newFirstName,
            String newLastName,
            String newGender,
            String newAddress,
            double newPayScale
    ) throws EmployeeNotFoundException, IllegalArgumentException, IOException {

        // find employee by ID
        Employee emp = findEmployeeById(empId);
        if (emp == null) {
            throw new EmployeeNotFoundException("Employee with ID " + empId + " not found.");
        }

        // only update fields that are provided (not null/blank)
        if (newFirstName != null && !newFirstName.trim().isEmpty()) {
            emp.setFirstName(newFirstName);
        }
        if (newLastName != null && !newLastName.trim().isEmpty()) {
            emp.setLastName(newLastName);
        }
        if (newGender != null && !newGender.trim().isEmpty()) {
            if (!newGender.equals("M") && !newGender.equals("F")) {
                throw new IllegalArgumentException("Gender must be 'M' or 'F'.");
            }
            emp.setGender(newGender);
        }
        if (newAddress != null && !newAddress.trim().isEmpty()) {
            emp.setAddress(newAddress);
        }
        if (newPayScale >= 1 && newPayScale <= 8 && newPayScale == (int) newPayScale) {
            emp.setInitialPayLevel(newPayScale);
        } else if (newPayScale > 0) {
            throw new IllegalArgumentException("Pay scale must be an integer between 1 and 8.");
        }
        saveData();
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(ArrayList<Employee> employees) {
        this.employees = employees;
    }

    public ArrayList<Department> getDepartments() {
        return departments;
    }

    public void setDepartments(ArrayList<Department> departments) {
        this.departments = departments;
    }

    public void loadSampleDepartments() {
        departments.add(new Department("HR", "Block A"));
        departments.add(new Department("IT", "Block B"));
    }

}*/
