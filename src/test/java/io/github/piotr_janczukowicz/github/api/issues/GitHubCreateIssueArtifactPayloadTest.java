package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateIssueArtifactPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuse_whenBodyIsTooShort() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .body("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBodyHasTheMinimumLength() {
        final GitHubCreateIssueArtifactPayloadBuilder builder = GitHubCreateIssueArtifactPayloadBuilder.builder(
                        IssuesCatalogFixtures.createIssueArtifactPayload())
                .body("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
