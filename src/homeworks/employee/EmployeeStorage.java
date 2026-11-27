package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee)
            throws DuplicateEmployeeException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID()
                    .equals(employee.getEmployeeID())) {

                throw new DuplicateEmployeeException(
                        "Employee with ID "
                                + employee.getEmployeeID()
                                + " already exists."
                );
            }
        }

        employees[size] = employee;
        size++;
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {

            Employee employee = employees[i];

            System.out.println("Employee ID: " +
                    employee.getEmployeeID());

            System.out.println("Name: " +
                    employee.getName() + " " +
                    employee.getSurname());

            System.out.println("Salary: " +
                    employee.getSalary());

            System.out.println("Position: " +
                    employee.getPosition());

            System.out.println("Company: " +
                    employee.getCompany().getName());
            System.out.println("-------------------------");
        }
    }

    public Employee getById(String id) throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }


    public void printByCompanyName(String name) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            Employee employee = employees[i];

            if (employee.getCompany().getName()
                    .equalsIgnoreCase(name)) {

                System.out.println(
                        employee.getEmployeeID() + " - " +
                                employee.getName() + " " +
                                employee.getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }

    public void printByCompanyId(String id) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            Employee employee = employees[i];

            if (employee.getCompany().getCompanyId().equals(id)) {

                System.out.println(
                        employee.getEmployeeID() + " - " +
                                employee.getName() + " " +
                                employee.getSurname()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found.");
        }
    }


    public void addEmployee(Employee employee) throws CompanyNotFoundException, EmployeeNotFoundException {
        EmployeeStorage companyStorage = null;
        companyStorage.getById((String) employee.getCompany().getId());
    }

// Bonus 1

    public int countEmployeesByCompany(String id) {

        int count = 0;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany()
                    .getCompanyId().equals(id)) {

                count++;
            }
        }

        return count;
    }

    // Bonus 2
    public double calculateTotalSalaryByCompany(String id) {

        double total = 0;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany()
                    .getCompanyId().equals(id)) {

                total += employees[i].getSalary();
            }
        }

        return total;
    }

    public Employee[] getAllEmployees() {
        return null;
    }

    public Employee getByStatus(String searchEmployeeStatus) {
        return null;
    }

    public Employee getByDepartment(String searchEmployeeDepartment) {
        return null;
    }

}




