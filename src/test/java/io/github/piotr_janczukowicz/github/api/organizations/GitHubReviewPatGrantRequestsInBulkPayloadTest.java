package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubReviewPatGrantRequestsInBulkPayloadTest {

    @Test
    void constructor_shouldRefuse_whenPatRequestIdsHasTooFewItems() {
        final GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .patRequestIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPatRequestIdsHasTooManyItems() {
        final GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .patRequestIds(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> i + 1L)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeavePatRequestIdsNull_whenPatRequestIdsIsNull() {
        final GitHubReviewPatGrantRequestsInBulkPayload value =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .patRequestIds(null)
                        .build();

        assertThat(value.patRequestIds()).isNull();
    }

    @Test
    void constructor_shouldCopyPatRequestIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubReviewPatGrantRequestsInBulkPayload value =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .patRequestIds(source)
                        .build();

        source.clear();

        assertThat(value.patRequestIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuse_whenReasonIsTooLong() {
        final GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .reason(OptionalNull.of("x".repeat(1025)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReasonHasTheMaximumLength() {
        final GitHubReviewPatGrantRequestsInBulkPayloadBuilder builder =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .reason(OptionalNull.of("x".repeat(1024)));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldLeaveReasonNull_whenReasonIsNull() {
        final GitHubReviewPatGrantRequestsInBulkPayload value =
                GitHubReviewPatGrantRequestsInBulkPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.reviewPatGrantRequestsInBulkPayload())
                        .reason(null)
                        .build();

        assertThat(value.reason()).isNull();
    }
}
