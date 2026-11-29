package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBudgetBudgetTest {

    @Test
    void constructor_shouldRefuse_whenBudgetAmountIsBelowTheMinimum() {
        final GitHubUpdateBudgetBudgetBuilder builder = GitHubUpdateBudgetBudgetBuilder.builder(
                        BillingCatalogFixtures.updateBudgetBudget())
                .budgetAmount(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBudgetAmountIsTheMinimum() {
        final GitHubUpdateBudgetBudgetBuilder builder = GitHubUpdateBudgetBudgetBuilder.builder(
                        BillingCatalogFixtures.updateBudgetBudget())
                .budgetAmount(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
