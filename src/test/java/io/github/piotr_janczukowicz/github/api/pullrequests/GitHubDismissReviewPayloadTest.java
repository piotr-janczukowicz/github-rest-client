package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDismissReviewPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubDismissReviewPayloadBuilder builder = GitHubDismissReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.dismissReviewPayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseBlank_whenMessageIsBlank() {
        final GitHubDismissReviewPayloadBuilder builder = GitHubDismissReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.dismissReviewPayload())
                .message(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("message");
    }
}
