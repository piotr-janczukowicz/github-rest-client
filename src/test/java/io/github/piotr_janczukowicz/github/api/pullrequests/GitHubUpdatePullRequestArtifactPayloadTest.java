package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdatePullRequestArtifactPayloadTest {

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .commitOid(null)
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .commitOid(null)
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooShort() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .body(null)
                        .commitOid("000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommitOidHasTheMinimumLength() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .body(null)
                        .commitOid("0000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooLong() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .body(null)
                        .commitOid("0000000000000000000000000000000000000000" + "x".repeat(25));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidDoesNotMatchThePattern() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .body(null)
                        .commitOid("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitOid");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload())
                        .body(null)
                        .commitOid(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of body or commitOid is required");
    }

    private static GitHubUpdatePullRequestArtifactPayloadBuilder valid() {
        return GitHubUpdatePullRequestArtifactPayloadBuilder.builder(
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only body is given", valid().body("item").commitOid(null)),
                Arguments.of(
                        "only commit oid is given",
                        valid().body(null).commitOid("0000000000000000000000000000000000000000")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdatePullRequestArtifactPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
