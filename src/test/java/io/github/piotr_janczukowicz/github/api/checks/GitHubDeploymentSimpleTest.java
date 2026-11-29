package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDeploymentSimpleTest {

    private static GitHubDeploymentSimpleBuilder valid() {
        return GitHubDeploymentSimpleBuilder.builder(ChecksCatalogFixtures.deploymentSimple());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("task", valid().task(null)),
                Arguments.of("environment", valid().environment(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("statusesUrl", valid().statusesUrl(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDeploymentSimpleBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
