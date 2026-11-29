package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateReviewPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenBodyIsNull() {
        final GitHubUpdateReviewPayloadBuilder builder = GitHubUpdateReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.updateReviewPayload())
                .body(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
    }

    @Test
    void constructor_shouldRefuseBlank_whenBodyIsBlank() {
        final GitHubUpdateReviewPayloadBuilder builder = GitHubUpdateReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.updateReviewPayload())
                .body(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("body");
    }
}
