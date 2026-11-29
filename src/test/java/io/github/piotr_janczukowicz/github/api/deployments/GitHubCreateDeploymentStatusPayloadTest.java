package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateDeploymentStatusPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStateIsNull() {
        final GitHubCreateDeploymentStatusPayloadBuilder builder = GitHubCreateDeploymentStatusPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentStatusPayload())
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("state");
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubCreateDeploymentStatusPayloadBuilder builder = GitHubCreateDeploymentStatusPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentStatusPayload())
                .description("x".repeat(141));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubCreateDeploymentStatusPayloadBuilder builder = GitHubCreateDeploymentStatusPayloadBuilder.builder(
                        DeploymentsCatalogFixtures.createDeploymentStatusPayload())
                .description("x".repeat(140));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
