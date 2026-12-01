package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;
import java.util.Scanner;
import static homeworks.employee.Commands.*;

public class EmployeeDemo {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            EmployeeStorage employees = new EmployeeStorage();
            CompanyStorage companies = new CompanyStorage();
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
                System.out.println(CHANGE_EMPLOYEE_STATUS + " - CHANGE EMPLOYEE STATUS");
                System.out.println(SEARCH_EMPLOYEES_BY_STATUS + " - SEARCH EMPLOYEES BY STATUS");
                System.out.println(SEARCH_EMPLOYEES_BY_DEPARTMENT + " - SEARCH EMPLOYEES BY DEPARTMENT");
                System.out.println(CHANGE_EMPLOYEE_SALARY + " - CHANGE EMPLOYEE SALARY");
                System.out.println(PRINT_AVAILABLE_STATUSES + " - PRINT AVAILABLE STATUSES");
                System.out.println(PRINT_AVAILABLE_DEPARTMENTS + " - PRINT AVAILABLE DEPARTMENTS");
                System.out.println("=========================================");
                System.out.print("Choose command: ");

                int command;

                try {
                    command = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid command. Enter a number.");
                    continue;
                }

                try {
                    switch (command) {

                        case EXIT:
                            running = false;
                            System.out.println("Program finished.");
                            break;

                        case ADD_COMPANY: {
                            System.out.print("Enter company ID: ");
                            String id = scanner.nextLine().trim();

                            System.out.print("Enter company name: ");
                            String name = scanner.nextLine().trim();

                            System.out.print("Enter industry: ");
                            String industry = scanner.nextLine().trim();

                            System.out.print("Enter country: ");
                            String country = scanner.nextLine().trim();

                            companies.add(new Company(id, name, industry, country));
                            break;
                        }

                        case ADD_EMPLOYEE: {
                            System.out.print("Enter employee name: ");
                            String name = scanner.nextLine().trim();

                            System.out.print("Enter employee surname: ");
                            String surname = scanner.nextLine().trim();

                            System.out.print("Enter employee ID: ");
                            String id = scanner.nextLine().trim();

                            System.out.print("Enter employee salary: ");
                            double salary = Double.parseDouble(scanner.nextLine().trim());

                            System.out.print("Enter employee position: ");
                            String position = scanner.nextLine().trim();

                            System.out.print("Enter company ID: ");
                            Company company = companies.getById(scanner.nextLine().trim());

                            System.out.println("Available departments:");
                            for (DepartmentEnum department : DepartmentEnum.values()) {
                                System.out.println(department);
                            }

                            System.out.print("Enter department: ");

                            DepartmentEnum department;

                            try {
                                department = DepartmentEnum.valueOf(
                                        scanner.nextLine().trim().toUpperCase()
                                );
                            } catch (IllegalArgumentException e) {
                                System.out.println("Invalid department!");
                                System.out.println("Please choose one of the available departments.");

                                continue;
                            }

                            Employee employee = new Employee(
                                    name,
                                    surname,
                                    id,
                                    salary,
                                    company,
                                    position,
                                    EmployeeStatusEnum.ACTIVE,
                                    department
                            );

                            employees.add(employee);

                            System.out.println("Employee added successfully.");
                            break;
                        }

                        case PRINT_ALL_EMPLOYEES:
                            employees.printAll();
                            break;

                        case PRINT_ALL_COMPANIES:
                            companies.printAll();
                            break;

                        case SEARCH_EMPLOYEE_BY_ID: {
                            System.out.print("Enter employee ID: ");
                            System.out.println(employees.getById(scanner.nextLine().trim()));
                            break;
                        }

                        case SEARCH_COMPANY_BY_ID: {
                            System.out.print("Enter company ID: ");
                            System.out.println(companies.getById(scanner.nextLine().trim()));
                            break;
                        }

                        case SEARCH_EMPLOYEES_BY_COMPANY_NAME:
                            System.out.print("Enter company name: ");
                            employees.printByCompanyName(scanner.nextLine().trim());
                            break;

                        case PRINT_EMPLOYEES_BY_COMPANY_ID:
                            System.out.print("Enter company ID: ");
                            employees.printByCompanyId(scanner.nextLine().trim());
                            break;

                        case CHANGE_EMPLOYEE_COMPANY: {
                            System.out.print("Enter employee ID: ");
                            Employee employee = employees.getById(scanner.nextLine().trim());

                            System.out.print("Enter new company ID: ");
                            employee.setCompany(companies.getById(scanner.nextLine().trim()));

                            System.out.println("Employee company updated.");
                            break;
                        }

                        case PRINT_EMPLOYEE_COMPANY: {
                            System.out.print("Enter employee ID: ");
                            Company company = employees.getById(scanner.nextLine().trim()).getCompany();
                            System.out.println(company);
                            break;
                        }

                        case COUNT_EMPLOYEES_BY_COMPANY: {
                            System.out.print("Enter company ID: ");
                            String id = scanner.nextLine().trim();

                            System.out.println("Employees count: " +
                                    employees.countEmployeesByCompany(id));
                            break;
                        }

                        case TOTAL_SALARY_BY_COMPANY: {
                            System.out.print("Enter company ID: ");
                            String id = scanner.nextLine().trim();

                            System.out.println("Total salary: " +
                                    employees.calculateTotalSalaryByCompany(id));
                            break;
                        }

                        case CHANGE_EMPLOYEE_STATUS: {
                            System.out.print("Enter employee ID: ");
                            Employee employee = employees.getById(scanner.nextLine().trim());

                            System.out.println("Available statuses:");
                            for (EmployeeStatusEnum status : EmployeeStatusEnum.values()) {
                                System.out.println(status);
                            }

                            System.out.print("Enter status: ");
                            employee.setStatus(
                                    EmployeeStatusEnum.valueOf(scanner.nextLine().trim().toUpperCase())
                            );
                            break;
                        }

                        case SEARCH_EMPLOYEES_BY_STATUS: {
                            System.out.print("Enter employee status: ");

                            Employee[] found = employees.getByStatus(
                                    scanner.nextLine().trim().toUpperCase()
                            );

                            for (Employee employee : found) {
                                System.out.println(employee);
                            }

                            if (found.length == 0) {
                                System.out.println("No employees found.");
                            }
                            break;
                        }

                        case SEARCH_EMPLOYEES_BY_DEPARTMENT: {
                            System.out.print("Enter department: ");

                            Employee[] found = employees.getByDepartment(
                                    scanner.nextLine().trim().toUpperCase()
                            );

                            for (Employee employee : found) {
                                System.out.println(employee);
                            }

                            if (found.length == 0) {
                                System.out.println("No employees found.");
                            }
                            break;
                        }

                        case CHANGE_EMPLOYEE_SALARY: {
                            System.out.print("Enter employee ID: ");
                            Employee employee = employees.getById(scanner.nextLine().trim());

                            System.out.print("Enter new salary: ");
                            employee.setSalary(
                                    Double.parseDouble(scanner.nextLine().trim())
                            );

                            System.out.println("Employee salary successfully updated.");
                            break;
                        }

                        case PRINT_AVAILABLE_STATUSES:
                            for (EmployeeStatusEnum status : EmployeeStatusEnum.values()) {
                                System.out.println(status);
                            }
                            break;

                        case PRINT_AVAILABLE_DEPARTMENTS:
                            for (DepartmentEnum department : DepartmentEnum.values()) {
                                System.out.println(department);
                            }
                            break;

                        default:
                            System.out.println("Unknown command.");
                    }

                } catch (CompanyNotFoundException | EmployeeNotFoundException | DuplicateEmployeeException | InvalidSalaryException | IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}


