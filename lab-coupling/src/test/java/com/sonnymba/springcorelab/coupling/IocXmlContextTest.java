package com.sonnymba.springcorelab.coupling;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.sonnymba.springcorelab.coupling.loose.UserDatabaseNoSql;
import com.sonnymba.springcorelab.coupling.loose.UserDatabaseRelational;
import com.sonnymba.springcorelab.coupling.loose.UserManager;
import com.sonnymba.springcorelab.coupling.loose.WebServiceDataProvider;

/** Loads the real XML configuration with the Spring TestContext framework. */
@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "classpath:coupling/applicationIOC.xml")
class IocXmlContextTest {

    @Autowired
    @Qualifier("userManagerWithRelational")
    private UserManager relational;

    @Autowired
    @Qualifier("userManagerWithNoSql")
    private UserManager noSql;

    @Autowired
    @Qualifier("userManagerWithWebService")
    private UserManager webService;

    @Test
    void eachManagerReceivesTheProviderDeclaredInXml() {
        assertThat(relational.getUserDataProvider()).isInstanceOf(UserDatabaseRelational.class);
        assertThat(noSql.getUserDataProvider()).isInstanceOf(UserDatabaseNoSql.class);
        assertThat(webService.getUserDataProvider()).isInstanceOf(WebServiceDataProvider.class);
    }
}
