package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssuesApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubIssuesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubIssuesApi target = new GitHubIssuesApi(caller);

        final List<Object> first = List.of(
                target.artifacts(),
                target.assignees(),
                target.comments(),
                target.events(),
                target.issue(),
                target.issueDependencies(),
                target.issueFieldValues(),
                target.labels(),
                target.milestones(),
                target.subIssues(),
                target.timeline());
        final List<Object> second = List.of(
                target.artifacts(),
                target.assignees(),
                target.comments(),
                target.events(),
                target.issue(),
                target.issueDependencies(),
                target.issueFieldValues(),
                target.labels(),
                target.milestones(),
                target.subIssues(),
                target.timeline());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
