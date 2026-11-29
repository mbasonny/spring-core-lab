package com.sonnymba.springcorelab.injection;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import com.sonnymba.springcorelab.injection.notification.LegacyReceiptService;
import com.sonnymba.springcorelab.injection.notification.Notifier;
import com.sonnymba.springcorelab.injection.notification.ReceiptService;

/** Side-by-side: testing a constructor-injected class vs a field-injected one. */
@ExtendWith(MockitoExtension.class)
class ReceiptServiceTest {

    @Mock
    private Notifier notifier;

    @Test
    void constructorInjectedServiceIsTestedWithPlainNew() {
        given(notifier.send(eq("Mireille"), anyString())).willReturn("sent");

        assertThat(new ReceiptService(notifier).sendReceipt("Mireille", 25_000)).isEqualTo("sent");
        verify(notifier).send("Mireille", "Paiement de 25000 XAF reçu. Merci !");
    }

    @Test
    void fieldInjectedServiceNeedsReflection() {
        given(notifier.send(anyString(), anyString())).willReturn("sent");
        LegacyReceiptService legacy = new LegacyReceiptService();
        ReflectionTestUtils.setField(legacy, "notifier", notifier);

        assertThat(legacy.sendReceipt("Mireille", 25_000)).isEqualTo("sent");
    }
}
