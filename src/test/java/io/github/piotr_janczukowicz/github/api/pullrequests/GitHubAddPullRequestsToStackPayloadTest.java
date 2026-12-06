package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddPullRequestsToStackPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPullRequestsIsNull() {
        final GitHubAddPullRequestsToStackPayloadBuilder builder = GitHubAddPullRequestsToStackPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.addPullRequestsToStackPayload())
                .pullRequests(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pullRequests");
    }

    @Test
    void constructor_shouldRefuse_whenPullRequestsHasTooFewItems() {
        final GitHubAddPullRequestsToStackPayloadBuilder builder = GitHubAddPullRequestsToStackPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.addPullRequestsToStackPayload())
                .pullRequests(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPullRequestsHasTooManyItems() {
        final GitHubAddPullRequestsToStackPayloadBuilder builder = GitHubAddPullRequestsToStackPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.addPullRequestsToStackPayload())
                .pullRequests(IntStream.rangeClosed(0, 100).mapToObj(i -> i + 1).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPullRequests_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitHubAddPullRequestsToStackPayload value = GitHubAddPullRequestsToStackPayloadBuilder.builder(
                        PullRequestsCatalogFixtures.addPullRequestsToStackPayload())
                .pullRequests(source)
                .build();

        source.clear();

        assertThat(value.pullRequests()).isEqualTo(List.of(1));
    }
}
