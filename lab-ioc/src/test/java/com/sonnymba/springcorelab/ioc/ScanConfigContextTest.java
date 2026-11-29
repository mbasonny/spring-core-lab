package com.sonnymba.springcorelab.ioc;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import com.sonnymba.springcorelab.ioc.componentscan.Employee;
import com.sonnymba.springcorelab.ioc.componentscan.Manager;
import com.sonnymba.springcorelab.ioc.componentscan.ScanConfig;

/** Spring TestContext test: the test class itself receives beans by injection. */
@SpringJUnitConfig(ScanConfig.class)
class ScanConfigContextTest {

    @Autowired
    private Manager manager;

    @Autowired
    @Qualifier("employee2")
    private Employee secondEmployee;

    @Test
    void valuesAndQualifierAreApplied() {
        assertThat(manager.getEmployee().getFirstName()).isEqualTo("Awa");
        assertThat(manager.getEmployee().getYearlySalaryXaf()).isEqualTo(5_400_000L);
        assertThat(secondEmployee.getLastName()).isEqualTo("Essomba");
    }
}
