package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewCustomGatesStateRequiredTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentNameIsNull() {
        final GitHubReviewCustomGatesStateRequiredBuilder builder = GitHubReviewCustomGatesStateRequiredBuilder.builder(
                        ActionsCatalogFixtures.reviewCustomGatesStateRequired())
                .environmentName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentName");
    }

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubReviewCustomGatesStateRequiredBuilder builder = GitHubReviewCustomGatesStateRequiredBuilder.builder(
                        ActionsCatalogFixtures.reviewCustomGatesStateRequired())
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }
}
