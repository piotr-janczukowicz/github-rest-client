package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationPullRequestBodyTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestBodyUrlIsNull() {
        final GitHubSecretScanningLocationPullRequestBodyBuilder builder =
                GitHubSecretScanningLocationPullRequestBodyBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationPullRequestBody())
                        .pullRequestBodyUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequestBodyUrl");
    }
}
