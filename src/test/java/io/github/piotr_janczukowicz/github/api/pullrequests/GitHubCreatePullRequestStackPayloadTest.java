package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePullRequestStackPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestsIsNull() {
        final GitHubCreatePullRequestStackPayloadBuilder builder = GitHubCreatePullRequestStackPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestStackPayload())
                .pullRequests(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequests");
    }

    @Test
    void constructor_shouldRefuse_whenPullRequestsHasTooFewItems() {
        final GitHubCreatePullRequestStackPayloadBuilder builder = GitHubCreatePullRequestStackPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestStackPayload())
                .pullRequests(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPullRequestsHasTooManyItems() {
        final GitHubCreatePullRequestStackPayloadBuilder builder = GitHubCreatePullRequestStackPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestStackPayload())
                .pullRequests(IntStream.rangeClosed(0, 100).mapToObj(i -> i + 1).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPullRequests_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1, 2));
        final GitHubCreatePullRequestStackPayload value = GitHubCreatePullRequestStackPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestStackPayload())
                .pullRequests(source)
                .build();

        source.clear();

        assertThat(value.pullRequests()).isEqualTo(List.of(1, 2));
    }
}
