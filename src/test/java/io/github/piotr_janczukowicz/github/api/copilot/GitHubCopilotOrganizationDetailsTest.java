package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCopilotOrganizationDetailsTest {

    private static GitHubCopilotOrganizationDetailsBuilder valid() {
        return GitHubCopilotOrganizationDetailsBuilder.builder(CopilotCatalogFixtures.copilotOrganizationDetails());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("seatBreakdown", valid().seatBreakdown(null)),
                Arguments.of("publicCodeSuggestions", valid().publicCodeSuggestions(null)),
                Arguments.of("seatManagementSetting", valid().seatManagementSetting(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCopilotOrganizationDetailsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldGiveAnEmptyMap_whenAdditionalPropertiesIsNull() {
        final GitHubCopilotOrganizationDetails value = GitHubCopilotOrganizationDetailsBuilder.builder(
                        CopilotCatalogFixtures.copilotOrganizationDetails())
                .additionalProperties(null)
                .build();

        assertThat(value.additionalProperties()).isEmpty();
    }
}
