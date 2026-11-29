package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateBudgetTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubUpdateBudgetBuilder builder = GitHubUpdateBudgetBuilder.builder(
                        BillingCatalogFixtures.updateBudget())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenBudgetIsNull() {
        final GitHubUpdateBudgetBuilder builder = GitHubUpdateBudgetBuilder.builder(
                        BillingCatalogFixtures.updateBudget())
                .budget(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("budget");
    }
}
