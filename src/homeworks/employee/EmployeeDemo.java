package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.List;
import java.util.Scanner;

import static homeworks.employee.Commands.*;

public class EmployeeDemo {

    public static void main(String[] args) throws EmployeeNotFoundException, CompanyNotFoundException, DuplicateEmployeeException, InvalidSalaryException {

        Scanner scanner = new Scanner(System.in);

        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();

        boolean running = true;

        while (running) {

            System.out.println("\n========== EMPLOYEE MANAGEMENT ==========");
            System.out.println(EXIT + " - EXIT");
            System.out.println(ADD_EMPLOYEE + " - ADD EMPLOYEE");
            System.out.println(PRINT_ALL_EMPLOYEES + " - PRINT ALL EMPLOYEES");
            System.out.println(SEARCH_EMPLOYEE_BY_ID + " - SEARCH EMPLOYEE BY ID");
            System.out.println(SEARCH_EMPLOYEES_BY_COMPANY_NAME + " - SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println(ADD_COMPANY + " - ADD COMPANY");
            System.out.println(PRINT_ALL_COMPANIES + " - PRINT ALL COMPANIES");
            System.out.println(SEARCH_COMPANY_BY_ID + " - SEARCH COMPANY BY ID");
            System.out.println(PRINT_EMPLOYEES_BY_COMPANY_ID + " - PRINT EMPLOYEES BY COMPANY ID");
            System.out.println(CHANGE_EMPLOYEE_COMPANY + " - CHANGE EMPLOYEE COMPANY");
            System.out.println(PRINT_EMPLOYEE_COMPANY + " - PRINT EMPLOYEE COMPANY");
            System.out.println(COUNT_EMPLOYEES_BY_COMPANY + " - COUNT EMPLOYEES BY COMPANY");
            System.out.println(TOTAL_SALARY_BY_COMPANY + " - TOTAL SALARY BY COMPANY");
            System.out.println(CHANGE_EMPLOYEE_STATUS + " - CHANGE EMPLOYEE STATUS"); //S
            System.out.println(SEARCH_EMPLOYEES_BY_STATUS + " - SEARCH EMPLOYEES BY STATUS");
            System.out.println(SEARCH_EMPLOYEES_BY_DEPARTMENT + " - SEARCH EMPLOYEE BY DEPARTMENT");
            System.out.println(CHANGE_EMPLOYEE_SALARY + " - CHANGE EMPLOYEE SALARY");
            System.out.println(PRINT_AVAILABLE_STATUSES + " - PRINT AVAILABLE STATUSES");
            System.out.println(PRINT_AVAILABLE_DEPARTMENTS + "- PRINT AVAILABLE DEPARTMENTS");
            System.out.println("=========================================");
            System.out.print("Choose command: ");

            int command;

            try {
                command = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid command.");
                continue;
            }

            switch (command) {

                case EXIT:
                    running = false;
                    System.out.println("Program finished.");
                    break;

// Add employee
                case ADD_EMPLOYEE:
                    System.out.println("Enter employee department: ");
                    scanner.nextLine();

                    System.out.print("Enter employee name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter employee surname: ");
                    String surname = scanner.nextLine();

                    System.out.print("Enter employee ID: ");
                    String employeeId = scanner.nextLine();

                    System.out.print("Enter employee salary: ");

                    double salary = 0;

                    try {
                        salary = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary.");
                        break;
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        break;
                    }

                    try {
                        System.out.println("Enter employee name: ");
                        name = scanner.nextLine();
                        if (name.isBlank()) {
                            throw new IllegalArgumentException("Name cannot be empty!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        break;
                    } finally {
                        System.out.println("Operation finished.");
                    }

                    CompanyStorage storage = null;

                    System.out.println("Employee added successfully.");


                    System.out.print("Enter employee position: ");
                    String position = scanner.nextLine();

                    System.out.print("Enter company ID: ");
                    String companyId = scanner.nextLine();

                    Company company = null;
                    if (company != null) {

                        Department selectDepartment = null;
                        Employee employee = new Employee(
                                name,
                                surname,
                                employeeId,
                                salary,
                                company,
                                position,
                                EmployeeStatus.ACTIVE,
                                selectDepartment
                        );
                        employeeStorage.add(employee);
                        System.out.println("Employees in:" + selectDepartment);
                        for (Employee emp : employeeStorage.getAllEmployees()) {
                            if (emp.getDepartment() == selectDepartment) {
                                System.out.println(emp.getEmployeeID() + " - " + emp.getName() + " " + emp.getSurname());
                            }
                        }

                    } else {

                        System.out.println(
                                "Company with ID " + companyId + " not found."
                        );

                        System.out.println("Please add the company first.");
                    }

                    break;

// Print all employees
                case PRINT_ALL_EMPLOYEES:

                    employeeStorage.printAll();

                    break;

// SearchEmployeeByID
                case SEARCH_EMPLOYEE_BY_ID:

                    System.out.print("Enter employee ID: ");
                    String searchEmployeeId = scanner.nextLine();

                    Employee foundEmployee =
                            employeeStorage.getById(searchEmployeeId);

                    if (foundEmployee != null) {

                        System.out.println("Employee found:");

                        System.out.println(foundEmployee);

                    } else {

                        System.out.println("Employee not found.");
                    }

                    break;

// SearchEmployeeByCompany
                case SEARCH_EMPLOYEES_BY_COMPANY_NAME:

                    System.out.print("Enter company name: ");
                    String searchCompanyName = scanner.nextLine();

                    employeeStorage.printByCompanyName(searchCompanyName);

                    break;

// AddCompany
                case ADD_COMPANY:

                    while (true) {
                        try {
                            System.out.print("Enter company ID: ");
                            String newCompanyId = scanner.nextLine();

                            System.out.print("Enter company name: ");
                            String companyName = scanner.nextLine();

                            System.out.print("Enter industry: ");
                            String industry = scanner.nextLine();

                            System.out.print("Enter country: ");
                            String country = scanner.nextLine();

                            Company newCompany = new Company(
                                    newCompanyId,
                                    companyName,
                                    industry,
                                    country
                            );
                            companyStorage.add(newCompany);
                        } catch (CompanyNotFoundException e) {

                            System.out.println(e.getMessage());
                        }
                        break;
                    }

// Print all companies
                case PRINT_ALL_COMPANIES:

                    System.out.println("Companies:");

                    companyStorage.printAll();

                    break;

// Search company by id
                case SEARCH_COMPANY_BY_ID:

                    System.out.print("Enter company ID: ");
                    String searchCompanyId = scanner.nextLine();

                    Company foundCompany =
                            companyStorage.getById(searchCompanyId);

                    if (foundCompany != null) {

                        System.out.println("Company found:");

                        System.out.println("ID: " +
                                foundCompany.getCompanyId());

                        System.out.println("Name: " +
                                foundCompany.getName());

                        System.out.println("Industry: " +
                                foundCompany.getIndustry());

                        System.out.println("Country: " +
                                foundCompany.getCountry());

                    } else {

                        System.out.println("Company not found.");
                    }

                    break;


// print employee by company
                case PRINT_EMPLOYEES_BY_COMPANY_ID:

                    System.out.print("Enter company ID: ");
                    String searchId = scanner.nextLine();

                    Company searchedCompany =
                            companyStorage.getById(searchId);

                    if (searchedCompany != null) {

                        System.out.println("Company: " +
                                searchedCompany.getName());

                        System.out.println("Employees:");

                        employeeStorage.printByCompanyId(searchId);

                    } else {

                        System.out.println("Company not found.");
                    }

                    break;

// Change employee company
                case CHANGE_EMPLOYEE_COMPANY:

                    System.out.print("Enter employee ID: ");
                    String changeEmployeeId = scanner.nextLine();

                    Employee employeeToChange =
                            employeeStorage.getById(changeEmployeeId);

                    if (employeeToChange == null) {

                        System.out.println("Employee not found.");
                        break;
                    }

                    try {
                        System.out.println("Current company: " + employeeToChange.getCompany().getName());
                    } catch (NullPointerException e) {
                        System.out.println("Current company is not assigned(null).");
                    }

                    System.out.println("Current company: " +
                            employeeToChange.getCompany().getName());

                    System.out.print("Enter new company ID: ");
                    String newCompanyIdForEmployee = scanner.nextLine();

                    Company newCompanyForEmployee =
                            companyStorage.getById(newCompanyIdForEmployee);

                    if (newCompanyForEmployee != null) {

                        employeeToChange.setCompany(newCompanyForEmployee);

                        System.out.println(
                                "Employee company successfully changed!"
                        );

                        System.out.println("New company: " +
                                employeeToChange.getCompany().getName());

                    } else {

                        System.out.println("Company not found.");
                    }

                    break;
//Change employee status

                case CHANGE_EMPLOYEE_STATUS:
                    try {
                        System.out.println("Enter employee ID:");
                        String id = scanner.nextLine();
                        EmployeeStorage storage1 = new EmployeeStorage();
                        Employee employee = storage1.getById(id);

                        if (employee == null) {
                            throw new EmployeeNotFoundException("Employee not found: " + id);
                        }

                        System.out.println("Current status: " + employee.getStatus());

                        System.out.println("Enter new status:");
                        String newStatus = scanner.nextLine();

                        EmployeeStatusEnum status = EmployeeStatusEnum.valueOf(newStatus);

                        employee.setStatus(status);

                        System.out.println("Employee status successfully updated.");

                    } catch (EmployeeNotFoundException | IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Operation finished.");
                    }
                    break;

// PrintEmployeeCompany
                case PRINT_EMPLOYEE_COMPANY:

                    System.out.print("Enter employee ID: ");
                    String employeeIdForCompany = scanner.nextLine();

                    Employee employeeForCompany =
                            employeeStorage.getById(employeeIdForCompany);

                    if (employeeForCompany != null) {

                        Company employeeCompany =
                                employeeForCompany.getCompany();

                        System.out.println("Employee: " +
                                employeeForCompany.getName() + " " +
                                employeeForCompany.getSurname());

                        System.out.println("Company information:");

                        System.out.println("ID: " +
                                employeeCompany.getCompanyId());

                        System.out.println("Name: " +
                                employeeCompany.getName());

                        System.out.println("Industry: " +
                                employeeCompany.getIndustry());

                        System.out.println("Country: " +
                                employeeCompany.getCountry());

                    } else {

                        System.out.println("Employee not found.");
                    }

                    break;

//search employee by status
                case SEARCH_EMPLOYEES_BY_STATUS:

                    System.out.print("Enter employee status: ");
                    String searchEmployeeStatus = scanner.nextLine();

                    foundEmployee = employeeStorage.getByStatus(searchEmployeeStatus);

                    if (foundEmployee != null) {

                        System.out.println("Employee found:");

                        System.out.println(foundEmployee);

                    } else {

                        System.out.println("Employee not found.");
                    }

                    break;


//search employee by department

                case SEARCH_EMPLOYEES_BY_DEPARTMENT:

                    System.out.println("Available statuses:");
                    for (EmployeeStatus status : EmployeeStatus.values()) {
                        System.out.println(status);
                    }

                    try {
                        System.out.print("Enter employee status: ");
                        String searchEmployeeDepartment = scanner.nextLine();

                        foundEmployee = employeeStorage.getByStatus(searchEmployeeDepartment);

                        if (foundEmployee != null) {

                            System.out.println("Employee found:");

                            System.out.println(foundEmployee);

                        } else {

                            System.out.println("Employee not found.");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Department doesn't exist!");
                    }
                    break;

// Change employee salary
                case CHANGE_EMPLOYEE_SALARY:

                    System.out.println("Available departments:");
                    for (Department department : Department.values()) {
                        System.out.println(department);
                    }

                    try {
                        System.out.println("Enter employee ID:");
                        String id = scanner.nextLine();
                        EmployeeStorage storage1 = new EmployeeStorage();
                        Employee employee = storage1.getById(id);

                        if (employee == null) {
                            throw new EmployeeNotFoundException("Employee not found: " + id);
                        }

                        double newSalary = Double.parseDouble(scanner.nextLine());

                        if (newSalary > 10000000) {
                            throw new InvalidSalaryException("Salary can not be exceed 10000000");
                        }

                        if (newSalary <= 0) {
                            throw new InvalidSalaryException("Salary must be greater than 0");
                        }

                        System.out.println("Current salary: " + employee.getSalary());

                        System.out.println("Enter new salary:");
                        EmployeeStatusEnum newSalary1 = EmployeeStatusEnum.valueOf(scanner.nextLine());

                        Department EmployeeSalaryEnum = null;
                        Department status = EmployeeSalaryEnum.valueOf(String.valueOf(newSalary));

                        employee.setStatus(newSalary1);

                        System.out.println("Employee salary successfully updated.");

                    } catch (EmployeeNotFoundException | NumberFormatException | InvalidSalaryException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

// Bonus 1
                case COUNT_EMPLOYEES_BY_COMPANY:

                    System.out.print("Enter company ID: ");
                    String countCompanyId = scanner.nextLine();

                    Company countCompany =
                            companyStorage.getById(countCompanyId);

                    if (countCompany != null) {

                        int count = employeeStorage
                                .countEmployeesByCompany(countCompanyId);

                        System.out.println("Company: " +
                                countCompany.getName());

                        System.out.println("Employees count: " + count);

                    } else {

                        System.out.println("Company not found.");
                    }

                    break;

// bonus2
                case TOTAL_SALARY_BY_COMPANY:

                    System.out.print("Enter company ID: ");
                    String salaryCompanyId = scanner.nextLine();

                    Company salaryCompany =
                            companyStorage.getById(salaryCompanyId);

                    if (salaryCompany != null) {

                        double totalSalary = employeeStorage
                                .calculateTotalSalaryByCompany(salaryCompanyId);

                        System.out.println("Company: " +
                                salaryCompany.getName());

                        System.out.println("Total salary: " + totalSalary);

                    } else {

                        System.out.println("Company not found.");
                    }

                    break;

                default:

                    System.out.println("Invalid command.");

                    break;
            }
        }

        scanner.close();
    }
}

