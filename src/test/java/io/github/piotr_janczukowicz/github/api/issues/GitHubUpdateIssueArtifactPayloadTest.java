package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateIssueArtifactPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateIssueArtifactPayloadBuilder builder = GitHubUpdateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssueArtifactPayload())
                .body(null)
                .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateIssueArtifactPayloadBuilder builder = GitHubUpdateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssueArtifactPayload())
                .body(null)
                .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitHubUpdateIssueArtifactPayloadBuilder builder = GitHubUpdateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssueArtifactPayload())
                .name(null)
                .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitHubUpdateIssueArtifactPayloadBuilder builder = GitHubUpdateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssueArtifactPayload())
                .name(null)
                .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateIssueArtifactPayloadBuilder builder = GitHubUpdateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.updateIssueArtifactPayload())
                .name(null)
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of name or body is required");
    }

    private static GitHubUpdateIssueArtifactPayloadBuilder valid() {
        return GitHubUpdateIssueArtifactPayloadBuilder.builder(IssuesCatalogFixtures.updateIssueArtifactPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only name is given", valid().name("item").body(null)),
                Arguments.of("only body is given", valid().name(null).body("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateIssueArtifactPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
