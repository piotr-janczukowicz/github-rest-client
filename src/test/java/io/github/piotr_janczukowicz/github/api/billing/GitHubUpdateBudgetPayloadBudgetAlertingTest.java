package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBudgetPayloadBudgetAlertingTest {

    @Test
    void constructor_shouldCopyAlertRecipients_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateBudgetPayloadBudgetAlerting value = GitHubUpdateBudgetPayloadBudgetAlertingBuilder.builder(
                        BillingCatalogFixtures.updateBudgetPayloadBudgetAlerting())
                .alertRecipients(source)
                .build();

        source.clear();

        assertThat(value.alertRecipients()).isEqualTo(List.of("item-0"));
    }
}
