package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteBudgetTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubDeleteBudgetBuilder builder = GitHubDeleteBudgetBuilder.builder(
                        BillingCatalogFixtures.deleteBudget())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubDeleteBudgetBuilder builder = GitHubDeleteBudgetBuilder.builder(
                        BillingCatalogFixtures.deleteBudget())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }
}
