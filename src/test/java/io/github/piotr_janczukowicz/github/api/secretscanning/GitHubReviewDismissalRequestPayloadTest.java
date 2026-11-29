package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewDismissalRequestPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubReviewDismissalRequestPayloadBuilder builder = GitHubReviewDismissalRequestPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.reviewDismissalRequestPayload())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubReviewDismissalRequestPayloadBuilder builder = GitHubReviewDismissalRequestPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.reviewDismissalRequestPayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuse_whenMessageIsTooLong() {
        final GitHubReviewDismissalRequestPayloadBuilder builder = GitHubReviewDismissalRequestPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.reviewDismissalRequestPayload())
                .message("x".repeat(2049));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMessageHasTheMaximumLength() {
        final GitHubReviewDismissalRequestPayloadBuilder builder = GitHubReviewDismissalRequestPayloadBuilder.builder(
                        SecretScanningCatalogFixtures.reviewDismissalRequestPayload())
                .message("x".repeat(2048));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
