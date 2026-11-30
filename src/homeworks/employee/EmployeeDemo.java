package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import static homeworks.employee.Commands.*;

public class EmployeeDemo {

    private static Employee employee;
    private static CompanyStorage storage1;

    public static <EmployeeSalaryEnum> void main(String[] args) throws DuplicateEmployeeException, CompanyNotFoundException {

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
                        if (name.isBlank()) {
                            throw new IllegalArgumentException("Name cannot be empty!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        break;
                    }
                    CompanyStorage storage = new CompanyStorage();

                    System.out.print("Enter employee position: ");
                    String position = scanner.nextLine();

                    System.out.print("Enter company ID: ");
                    String companyId = scanner.nextLine();

                    Company company = companyStorage.getById(companyId);
                    if(company == null){
                        System.out.println("Company not found!");
                        break;
                    }

                    Employee employee = new Employee();
                    employeeStorage.add(employee);
                    System.out.println("Employee added successfully.");
                    System.out.println("Operation finished.");

                    company = companyStorage.getById(companyId);
                    if (company != null) {

                        Department selectDepartment = Department.valueOf(department.trim().toUppeerCase());
                        employee = new Employee(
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

                    try {
                        System.out.print("Enter employee ID: ");
                        String searchEmployeeId = scanner.nextLine();

                        Employee[] foundEmployee = new Employee[]{employeeStorage.getById(searchEmployeeId)};

                        if (foundEmployee != null) {

                            System.out.println("Employee found:");

                            System.out.println(foundEmployee);

                        } else {

                            System.out.println("Employee not found.");
                        }
                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());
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
                    try {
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
                    } catch (CompanyNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;


// print employee by company
                case PRINT_EMPLOYEES_BY_COMPANY_ID:
                    try {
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
                    } catch (CompanyNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

// Change employee company
                case CHANGE_EMPLOYEE_COMPANY:
                    try {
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


//Change employee status
                        if (command == CHANGE_EMPLOYEE_STATUS) {
                            try {
                                System.out.println("Enter employee ID:");
                                String id = scanner.nextLine();
                                Employee employee1 = employeeStorage.getById(id);
                                System.out.println("Please enter new status: ");
                                String statusInput = scanner.nextLine();
                                EmployeeStatus newStatus = EmployeeStatus.valueOf(statusInput.toUpperCase());
                                employee1.setStatus(newStatus);

                                if (employee == null) {
                                    throw new EmployeeNotFoundException("Employee not found: " + id);
                                }

                                System.out.println("Current status: " + employee.getStatus());

                                System.out.println("Enter new status:");
                                String newStatus1 = scanner.nextLine();

                                EmployeeStatusEnum status = EmployeeStatusEnum.valueOf(newStatus1);

                                employee.setStatus(status);

                                System.out.println("Employee status successfully updated.");

                            } catch (EmployeeNotFoundException | IllegalArgumentException e) {
                                System.out.println("Error: " + e.getMessage());
                            } finally {
                                System.out.println("Operation finished.");
                            }
                        } else {
                            throw new IllegalStateException("Unexpected value: " + command);
                        }
// PrintEmployeeCompany
                        if (command == PRINT_EMPLOYEE_COMPANY) {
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
                        }
//search employee by status
                        if (command == SEARCH_EMPLOYEES_BY_STATUS) {
                            System.out.print("Enter employee status: ");
                            String searchEmployeeStatus = scanner.nextLine();

                            Employee[] foundEmployee = employeeStorage.getByStatus(searchEmployeeStatus);

                            if (foundEmployee != null) {

                                System.out.println("Employee found:");

                                System.out.println(foundEmployee);

                            } else {

                                System.out.println("Employee not found.");
                            }
                        }

//search employee by department
                        if (command == SEARCH_EMPLOYEES_BY_DEPARTMENT) {
                            System.out.println("Available departments:");
                            for (DepartmentEnum dept : DepartmentEnum.values()) {
                                System.out.println(dept);
                            }

                            try {
                                System.out.print("Enter employee status: ");
                                String searchEmployeeDepartment = scanner.nextLine();

                                Employee[] foundEmployee = employeeStorage.getByDepartment(searchEmployeeDepartment);

                                if (foundEmployee != null) {

                                    System.out.println("Employee found:");

                                    System.out.println(foundEmployee);

                                } else {

                                    System.out.println("Employee not found.");
                                }
                            } catch (IllegalArgumentException e) {
                                System.out.println("Department doesn't exist!");
                            }
                        }
// Change employee salary
                        if (command == CHANGE_EMPLOYEE_SALARY) {
                            System.out.println("Available departments:");
                            for (Department department : Department.values()) {
                                System.out.println(department);
                            }

                            try {
                                System.out.println("Enter employee ID:");
                                String id = scanner.nextLine();
                                double newSalary = 0;
                                employee.setSalary(newSalary);
                                Company employee = storage1.getById(id);

                                if (employee == null) {
                                    throw new EmployeeNotFoundException("Employee not found: " + id);
                                }

                                newSalary = Double.parseDouble(scanner.nextLine());

                                if (newSalary > 10000000) {
                                    throw new InvalidSalaryException("Salary can not be exceed 10000000");
                                }

                                if (newSalary <= 0) {
                                    throw new InvalidSalaryException("Salary must be greater than 0");
                                }

                                System.out.println("Current salary: " + employee.getSalary());

                                System.out.println("Enter new salary:");


                                System.out.println("Current salary: " + employee.getSalary());
                                System.out.println("Please enter new salary: ");
                                newSalary = Double.parseDouble(scanner.nextLine().trim());
                                employee.setSalary(String.valueOf(newSalary));
                                System.out.println("Employee salary successfully changed!");

                                System.out.println("Employee salary successfully updated.");

                            } catch (EmployeeNotFoundException | NumberFormatException | InvalidSalaryException e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                        } else {
                            throw new IllegalStateException("Unexpected value: " + command);
                        }

                        //Print available statuses

                        if (command == PRINT_AVAILABLE_STATUSES) {
                            for (EmployeeStatus status : EmployeeStatus.values()) {
                                System.out.println(status);
                            }
                        }

                        //print available departments
                        if(command == PRINT_AVAILABLE_DEPARTMENTS){
                            for (Department department : Department.values()){
                                System.out.println(department);
                            }
                            break;
                        }

// Bonus 1
                        switch (command) {
                            case COUNT_EMPLOYEES_BY_COMPANY:

                                System.out.print("Enter company ID: ");
                                String countCompanyId = scanner.nextLine();

                                Company countCompany =
                                        companyStorage.getById(countCompanyId);

                                if (countCompany != null) {

                                    String count = employeeStorage.countEmployeesByCompany(countCompanyId);

                                    System.out.println("Company: " + countCompany.getName());

                                    System.out.println("Employees count: " + count);

                                } else {

                                    System.out.println("Company not found.");
                                }

                                break;
                        }
// bonus2
                        switch (command) {
                            case TOTAL_SALARY_BY_COMPANY:
                                try {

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

                                } catch (CompanyNotFoundException e) {
                                    throw new RuntimeException(e);
                                } catch (IllegalArgumentException e) {
                                    throw new RuntimeException(e);
                                }

                        }

                    } catch (EmployeeNotFoundException e) {
                        throw new RuntimeException(e);
                    } finally {
                        scanner.close();
                    }
                    break;
                default:
                    throw new IllegalStateException("Unexpected value: " + command);
            }
        }
    }
}

