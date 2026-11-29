package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationPullRequestReviewCommentTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewCommentUrlIsNull() {
        final GitHubSecretScanningLocationPullRequestReviewCommentBuilder builder =
                GitHubSecretScanningLocationPullRequestReviewCommentBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReviewComment())
                        .pullRequestReviewCommentUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewCommentUrl");
    }
}
