package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationPullRequestCommentTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestCommentUrlIsNull() {
        final GitHubSecretScanningLocationPullRequestCommentBuilder builder =
                GitHubSecretScanningLocationPullRequestCommentBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationPullRequestComment())
                        .pullRequestCommentUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestCommentUrl");
    }
}
