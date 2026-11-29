package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortTest {

    private static GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder valid() {
        return GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder.builder(
                CopilotCatalogFixtures.organizationCopilotCodeReviewSettingsDefaultReviewEffort());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("effective", valid().effective(null)),
                Arguments.of("githubDefault", valid().githubDefault(null)),
                Arguments.of("managedBy", valid().managedBy(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component,
            final GitHubOrganizationCopilotCodeReviewSettingsDefaultReviewEffortBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
