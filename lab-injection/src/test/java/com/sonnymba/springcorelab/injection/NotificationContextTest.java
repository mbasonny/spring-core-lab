package com.sonnymba.springcorelab.injection;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

import com.sonnymba.springcorelab.injection.notification.BroadcastService;
import com.sonnymba.springcorelab.injection.notification.EmailNotifier;
import com.sonnymba.springcorelab.injection.notification.FraudAlertService;
import com.sonnymba.springcorelab.injection.notification.NotificationConfig;
import com.sonnymba.springcorelab.injection.notification.ReceiptService;
import com.sonnymba.springcorelab.injection.notification.SmsNotifier;

@SpringJUnitConfig(NotificationConfig.class)
class NotificationContextTest {

    @Autowired
    private ReceiptService receiptService;

    @Autowired
    private FraudAlertService fraudAlertService;

    @Autowired
    private BroadcastService broadcastService;

    @Test
    void resolvesCandidatesDeclaratively() {
        assertThat(receiptService.getNotifier()).isInstanceOf(SmsNotifier.class);
        assertThat(fraudAlertService.getNotifier()).isInstanceOf(EmailNotifier.class);
        assertThat(broadcastService.getNotifiers()).hasSize(2);
    }
}
