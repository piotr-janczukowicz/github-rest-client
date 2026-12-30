package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdatePullRequestArtifactPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooShort() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .commitOid("000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCommitOidHasTheMinimumLength() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .commitOid("0000000000000000000000000000000000000000");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidIsTooLong() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .commitOid("0000000000000000000000000000000000000000" + "x".repeat(25));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCommitOidDoesNotMatchThePattern() {
        final GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder builder =
                GitHubCreateOrUpdatePullRequestArtifactPayloadBuilder.builder(
                                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload())
                        .commitOid("x".repeat(40));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("commitOid");
    }
}
