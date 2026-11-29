package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrganizationCopilotCodeReviewRunnerTest {

    private static GitHubOrganizationCopilotCodeReviewRunnerBuilder valid() {
        return GitHubOrganizationCopilotCodeReviewRunnerBuilder.builder(
                CopilotCatalogFixtures.organizationCopilotCodeReviewRunner());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("runnerType", valid().runnerType(null)),
                Arguments.of("runnerLabels", valid().runnerLabels(null)),
                Arguments.of("configuredBy", valid().configuredBy(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubOrganizationCopilotCodeReviewRunnerBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
