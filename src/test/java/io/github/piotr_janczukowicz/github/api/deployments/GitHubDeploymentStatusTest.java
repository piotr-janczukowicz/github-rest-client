package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDeploymentStatusTest {

    private static GitHubDeploymentStatusBuilder valid() {
        return GitHubDeploymentStatusBuilder.builder(DeploymentsCatalogFixtures.deploymentStatus());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("targetUrl", valid().targetUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("deploymentUrl", valid().deploymentUrl(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDeploymentStatusBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubDeploymentStatusBuilder builder = GitHubDeploymentStatusBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentStatus())
                .description("x".repeat(141));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubDeploymentStatusBuilder builder = GitHubDeploymentStatusBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentStatus())
                .description("x".repeat(140));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
