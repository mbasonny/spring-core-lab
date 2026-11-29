package com.sonnymba.springcorelab.ioc.componentscan;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Detected by component scanning as {@code employee1}. Its constructor arguments are injected with
 * {@code @Value}: two literals and a SpEL expression computing a yearly salary.
 * <p>
 * Note: {@code @Value} is placed on constructor parameters rather than on fields. Field-level
 * {@code @Value} would also be applied to instances created by {@code @Bean} methods (see
 * {@link ScanConfig#employee2()}) and silently overwrite the values passed there.
 */
@Component("employee1")
public class Employee {

    private final String firstName;
    private final String lastName;
    private final long yearlySalaryXaf;

    @Autowired
    public Employee(@Value("Awa") String firstName,
                    @Value("Ngono") String lastName,
                    @Value("#{450000 * 12}") long yearlySalaryXaf) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.yearlySalaryXaf = yearlySalaryXaf;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public long getYearlySalaryXaf() { return yearlySalaryXaf; }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + yearlySalaryXaf + " XAF/year)";
    }
}
