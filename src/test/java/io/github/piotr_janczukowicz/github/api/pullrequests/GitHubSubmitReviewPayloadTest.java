package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSubmitReviewPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEventIsNull() {
        final GitHubSubmitReviewPayloadBuilder builder = GitHubSubmitReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.submitReviewPayload())
                .event(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("event");
    }
}
