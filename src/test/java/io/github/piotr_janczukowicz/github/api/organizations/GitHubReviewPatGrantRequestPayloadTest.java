package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewPatGrantRequestPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubReviewPatGrantRequestPayloadBuilder builder = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuse_whenReasonIsTooLong() {
        final GitHubReviewPatGrantRequestPayloadBuilder builder = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .reason(OptionalNull.of("x".repeat(1025)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMaximumLength() {
        final GitHubReviewPatGrantRequestPayloadBuilder builder = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .reason(OptionalNull.of("x".repeat(1024)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveReasonNull_whenReasonIsNull() {
        final GitHubReviewPatGrantRequestPayload value = GitHubReviewPatGrantRequestPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.reviewPatGrantRequestPayload())
                .reason(null)
                .build();

        assertThat(value.reason()).isNull();
    }
}
