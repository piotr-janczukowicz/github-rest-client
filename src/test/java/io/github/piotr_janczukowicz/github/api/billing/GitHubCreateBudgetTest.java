package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateBudgetTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubCreateBudgetBuilder builder = GitHubCreateBudgetBuilder.builder(
                        BillingCatalogFixtures.createBudget())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenBudgetIsNull() {
        final GitHubCreateBudgetBuilder builder = GitHubCreateBudgetBuilder.builder(
                        BillingCatalogFixtures.createBudget())
                .budget(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("budget");
    }
}
