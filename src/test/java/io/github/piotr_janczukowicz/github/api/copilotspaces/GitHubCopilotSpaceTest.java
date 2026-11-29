package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCopilotSpaceTest {

    private static GitHubCopilotSpaceBuilder valid() {
        return GitHubCopilotSpaceBuilder.builder(CopilotSpacesCatalogFixtures.copilotSpace());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("baseRole", valid().baseRole(null)),
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("creator", valid().creator(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("apiUrl", valid().apiUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCopilotSpaceBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenGeneralInstructionsIsTooLong() {
        final GitHubCopilotSpaceBuilder builder = GitHubCopilotSpaceBuilder.builder(
                        CopilotSpacesCatalogFixtures.copilotSpace())
                .generalInstructions("x".repeat(4001));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenGeneralInstructionsHasTheMaximumLength() {
        final GitHubCopilotSpaceBuilder builder = GitHubCopilotSpaceBuilder.builder(
                        CopilotSpacesCatalogFixtures.copilotSpace())
                .generalInstructions("x".repeat(4000));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
