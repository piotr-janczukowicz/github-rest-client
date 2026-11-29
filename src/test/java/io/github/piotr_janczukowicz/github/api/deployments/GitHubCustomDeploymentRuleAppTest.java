package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCustomDeploymentRuleAppTest {

    private static GitHubCustomDeploymentRuleAppBuilder valid() {
        return GitHubCustomDeploymentRuleAppBuilder.builder(DeploymentsCatalogFixtures.customDeploymentRuleApp());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("slug", valid().slug(null)),
                Arguments.of("integrationUrl", valid().integrationUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCustomDeploymentRuleAppBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
