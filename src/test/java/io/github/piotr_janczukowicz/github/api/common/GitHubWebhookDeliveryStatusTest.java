package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubWebhookDeliveryStatusTest extends AbstractClosedStringEnumTest<GitHubWebhookDeliveryStatus> {

    GitHubWebhookDeliveryStatusTest() {
        super(
                GitHubWebhookDeliveryStatus.class,
                GitHubWebhookDeliveryStatus::of,
                GitHubWebhookDeliveryStatus::value,
                "unknown-value");
    }
}
