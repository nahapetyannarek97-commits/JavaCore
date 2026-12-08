package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateCompanyException;

public class CompanyStorage {

    private Company[] companies = new Company[10];
    private int size = 0;

    public void add(Company company) throws CompanyNotFoundException {

        if (company == null) {
            throw new IllegalArgumentException("Company can not be null!");
        }

        for (int i = 0; i < size; i++) {
            if (companies[i] != null && companies[i].getCompanyId().equals(company.getCompanyId())){
                throw new DuplicateCompanyException("Company with ID " + company.getCompanyId() + " already exists!");
            }
        }

        if (size == companies.length) {
            Company[] newCompanies = new Company[companies.length * 2];

            for (int i = 0; i < size; i++) {
                newCompanies[i] = companies[i];
            }

            companies = newCompanies;
        }

        companies[size++] = company;

        System.out.println("Company successfully added!");
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company getById(String id) throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {

            if (companies[i].getId().equals(id)) {
                return companies[i];
            }
        }

        throw new CompanyNotFoundException(
                "Company with ID " + id + " not found."
        );
    }
}




