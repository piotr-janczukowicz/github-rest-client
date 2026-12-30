package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPullRequestsApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubPullRequestsApi target = new GitHubPullRequestsApi(caller);

        final List<Object> first = List.of(
                target.pullRequest(),
                target.agentMerge(),
                target.artifacts(),
                target.comments(),
                target.copilotCodeReview(),
                target.reviewRequests(),
                target.reviews(),
                target.stacks());
        final List<Object> second = List.of(
                target.pullRequest(),
                target.agentMerge(),
                target.artifacts(),
                target.comments(),
                target.copilotCodeReview(),
                target.reviewRequests(),
                target.reviews(),
                target.stacks());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
