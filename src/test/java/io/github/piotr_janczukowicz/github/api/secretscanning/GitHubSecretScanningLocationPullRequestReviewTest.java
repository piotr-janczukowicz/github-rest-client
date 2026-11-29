package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationPullRequestReviewTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestReviewUrlIsNull() {
        final GitHubSecretScanningLocationPullRequestReviewBuilder builder =
                GitHubSecretScanningLocationPullRequestReviewBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationPullRequestReview())
                        .pullRequestReviewUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestReviewUrl");
    }
}
