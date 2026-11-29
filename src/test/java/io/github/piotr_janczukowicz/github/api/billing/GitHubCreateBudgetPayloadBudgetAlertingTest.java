package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateBudgetPayloadBudgetAlertingTest {

    @Test
    void constructor_shouldRefuseNull_whenAlertRecipientsIsNull() {
        final GitHubCreateBudgetPayloadBudgetAlertingBuilder builder =
                GitHubCreateBudgetPayloadBudgetAlertingBuilder.builder(
                                BillingCatalogFixtures.createBudgetPayloadBudgetAlerting())
                        .alertRecipients(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alertRecipients");
    }

    @Test
    void constructor_shouldCopyAlertRecipients_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateBudgetPayloadBudgetAlerting value = GitHubCreateBudgetPayloadBudgetAlertingBuilder.builder(
                        BillingCatalogFixtures.createBudgetPayloadBudgetAlerting())
                .alertRecipients(source)
                .build();

        source.clear();

        assertThat(value.alertRecipients()).isEqualTo(List.of("item-0"));
    }
}
