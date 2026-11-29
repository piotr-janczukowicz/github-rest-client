package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetBudgetUserStatesTest {

    @Test
    void constructor_shouldRefuseNull_whenUserStatesIsNull() {
        final GitHubGetBudgetUserStatesBuilder builder = GitHubGetBudgetUserStatesBuilder.builder(
                        BillingCatalogFixtures.getBudgetUserStates())
                .userStates(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("userStates");
    }
}
