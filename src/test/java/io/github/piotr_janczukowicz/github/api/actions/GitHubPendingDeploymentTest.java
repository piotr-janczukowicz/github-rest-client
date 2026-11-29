package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPendingDeploymentTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentIsNull() {
        final GitHubPendingDeploymentBuilder builder = GitHubPendingDeploymentBuilder.builder(
                        ActionsCatalogFixtures.pendingDeployment())
                .environment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environment");
    }

    @Test
    void constructor_shouldRefuseNull_whenReviewersIsNull() {
        final GitHubPendingDeploymentBuilder builder = GitHubPendingDeploymentBuilder.builder(
                        ActionsCatalogFixtures.pendingDeployment())
                .reviewers(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reviewers");
    }
}
