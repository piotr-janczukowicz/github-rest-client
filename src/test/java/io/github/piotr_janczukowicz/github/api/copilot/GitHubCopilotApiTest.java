package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubCopilotApi target = new GitHubCopilotApi(caller);

        final List<Object> first = List.of(
                target.cloudAgentManagement(),
                target.codeReview(),
                target.codingAgentManagement(),
                target.contentExclusionManagement(),
                target.customAgents(),
                target.featurePolicyManagement(),
                target.modelPolicyManagement(),
                target.teamCustomizations(),
                target.usageMetrics(),
                target.userManagement());
        final List<Object> second = List.of(
                target.cloudAgentManagement(),
                target.codeReview(),
                target.codingAgentManagement(),
                target.contentExclusionManagement(),
                target.customAgents(),
                target.featurePolicyManagement(),
                target.modelPolicyManagement(),
                target.teamCustomizations(),
                target.usageMetrics(),
                target.userManagement());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
