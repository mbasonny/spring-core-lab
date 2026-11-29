package com.sonnymba.springcorelab.coupling;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatNullPointerException;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sonnymba.springcorelab.coupling.loose.InMemoryUserDataProvider;
import com.sonnymba.springcorelab.coupling.loose.UserDataProvider;
import com.sonnymba.springcorelab.coupling.loose.UserManager;

/** The point of loose coupling: UserManager can be tested in isolation, with no database at all. */
@ExtendWith(MockitoExtension.class)
class LooseUserManagerTest {

    @Mock
    private UserDataProvider provider;

    @InjectMocks
    private UserManager manager;

    @Test
    @DisplayName("delegates to whatever provider it was given (Mockito mock)")
    void delegatesToMock() {
        given(provider.getUserDetails()).willReturn("Jean-Paul Essomba, Yaoundé");

        assertThat(manager.getUserInfo()).isEqualTo("Jean-Paul Essomba, Yaoundé");
        verify(provider).getUserDetails();
    }

    @Test
    @DisplayName("works with a hand-written fake too")
    void worksWithFake() {
        UserManager withFake = new UserManager(new InMemoryUserDataProvider("Marie Tremblay, Laval"));

        assertThat(withFake.getUserInfo()).isEqualTo("Marie Tremblay, Laval");
    }

    @Test
    @DisplayName("constructor injection makes the dependency mandatory")
    void rejectsNull() {
        assertThatNullPointerException().isThrownBy(() -> new UserManager(null)).withMessage("userDataProvider");
    }
}
