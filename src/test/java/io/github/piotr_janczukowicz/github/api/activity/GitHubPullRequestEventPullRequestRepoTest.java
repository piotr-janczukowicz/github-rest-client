package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestEventPullRequestRepoTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubPullRequestEventPullRequestRepoBuilder builder =
                GitHubPullRequestEventPullRequestRepoBuilder.builder(
                                ActivityCatalogFixtures.pullRequestEventPullRequestRepo())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubPullRequestEventPullRequestRepoBuilder builder =
                GitHubPullRequestEventPullRequestRepoBuilder.builder(
                                ActivityCatalogFixtures.pullRequestEventPullRequestRepo())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void toString_shouldMaskTheValue_whenTempCloneTokenIsACredential() {
        final GitHubPullRequestEventPullRequestRepo value = GitHubPullRequestEventPullRequestRepoBuilder.builder(
                        ActivityCatalogFixtures.pullRequestEventPullRequestRepo())
                .tempCloneToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("tempCloneToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.tempCloneToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
