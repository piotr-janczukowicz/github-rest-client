package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubActionsApi target = new GitHubActionsApi(caller);

        final List<Object> first = List.of(
                target.artifacts(),
                target.cache(),
                target.concurrencyGroups(),
                target.hostedRunners(),
                target.oidc(),
                target.permissions(),
                target.policies(),
                target.secrets(),
                target.selfHostedRunnerGroups(),
                target.selfHostedRunners(),
                target.variables(),
                target.workflowJobs(),
                target.workflowRuns(),
                target.workflows());
        final List<Object> second = List.of(
                target.artifacts(),
                target.cache(),
                target.concurrencyGroups(),
                target.hostedRunners(),
                target.oidc(),
                target.permissions(),
                target.policies(),
                target.secrets(),
                target.selfHostedRunnerGroups(),
                target.selfHostedRunners(),
                target.variables(),
                target.workflowJobs(),
                target.workflowRuns(),
                target.workflows());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
