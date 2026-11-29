package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubIssueArtifactTest {

    private static GitHubIssueArtifactBuilder valid() {
        return GitHubIssueArtifactBuilder.builder(IssuesCatalogFixtures.issueArtifact());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("type", valid().type(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("body", valid().body(null)),
                Arguments.of("description", valid().description(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubIssueArtifactBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
