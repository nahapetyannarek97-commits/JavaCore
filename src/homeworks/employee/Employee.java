package homeworks.employee;

import homeworks.employee.exception.InvalidSalaryException;

import java.util.Objects;

public class Employee {

    private String name;
    private String surname;
    private String employeeID;
    private double salary;
    private Company company;
    private String position;
    private EmployeeStatus status;
    private Department department;

    public Employee(String name, String surname, String employeeId, double salary, Company company, String position, EmployeeStatus active) {
    }

    public Employee(String name, String surname,
                    String employeeID, double salary,
                    Company company, String position, EmployeeStatus status, Department department) throws InvalidSalaryException {

        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        this.salary = salary;
        setSalary(salary);
        this.company = company;
        this.position = position;
        this.status = status;
        this.department = department;
    }
    public Employee(String name){
        this.name = name;
        this.status = EmployeeStatus.ACTIVE;
    }
    public Employee(String name, EmployeeStatus status){
        this.name = name;
        this.status = (status != null) ? status : EmployeeStatus.ACTIVE;
    }

    public Department getDepartment(){
        return department;
    }

    public void setDepartment(Department department){
        this.department = department;
    }

    public EmployeeStatus getStatus(){
        return status;
    }

    public void setStatus(EmployeeStatus status){
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) throws InvalidSalaryException {
        if (salary <= 0){
            throw new InvalidSalaryException("Salary must be greater tan 0!!!");
        }
        this.salary =salary;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", employeeID='" + employeeID + '\'' +
                ", salary=" + salary +
                ", company=" + company.getName() +
                ", position='" + position + '\'' +
                ", status='" + status + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;

        Employee employee = (Employee) o;

        return Objects.equals(employeeID, employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeID);
    }

    public String getId() {
        return employeeID;
    }

    public void setStatus(EmployeeStatusEnum status) {

    }
}

