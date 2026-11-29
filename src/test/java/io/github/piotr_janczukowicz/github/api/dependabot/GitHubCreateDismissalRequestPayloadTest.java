package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateDismissalRequestPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenDismissedReasonIsNull() {
        final GitHubCreateDismissalRequestPayloadBuilder builder = GitHubCreateDismissalRequestPayloadBuilder.builder(
                        DependabotCatalogFixtures.createDismissalRequestPayload())
                .dismissedReason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dismissedReason");
    }

    @Test
    void constructor_shouldRefuse_whenDismissedCommentIsTooLong() {
        final GitHubCreateDismissalRequestPayloadBuilder builder = GitHubCreateDismissalRequestPayloadBuilder.builder(
                        DependabotCatalogFixtures.createDismissalRequestPayload())
                .dismissedComment("x".repeat(281));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDismissedCommentHasTheMaximumLength() {
        final GitHubCreateDismissalRequestPayloadBuilder builder = GitHubCreateDismissalRequestPayloadBuilder.builder(
                        DependabotCatalogFixtures.createDismissalRequestPayload())
                .dismissedComment("x".repeat(280));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
