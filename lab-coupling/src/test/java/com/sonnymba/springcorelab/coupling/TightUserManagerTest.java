package com.sonnymba.springcorelab.coupling;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.sonnymba.springcorelab.coupling.tight.UserDatabase;
import com.sonnymba.springcorelab.coupling.tight.UserManager;

/** With tight coupling the only thing a test can check is the hard-wired implementation. */
class TightUserManagerTest {

    @Test
    void alwaysUsesTheHardWiredDatabase() {
        UserManager manager = new UserManager();

        assertThat(manager.dataSourceType()).isEqualTo(UserDatabase.class);
        assertThat(manager.getUserInfo()).contains("MySQL");
    }
}
