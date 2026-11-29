package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoriesApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubRepositoriesApi target = new GitHubRepositoriesApi(caller);

        final List<Object> first = List.of(
                target.repository(),
                target.forks(),
                target.issueTypes(),
                target.planningStatuses(),
                target.autolinks(),
                target.contents(),
                target.webhooks(),
                target.rules(),
                target.ruleSuites(),
                target.attestations(),
                target.customProperties(),
                target.bypassRequests(),
                target.lfs());
        final List<Object> second = List.of(
                target.repository(),
                target.forks(),
                target.issueTypes(),
                target.planningStatuses(),
                target.autolinks(),
                target.contents(),
                target.webhooks(),
                target.rules(),
                target.ruleSuites(),
                target.attestations(),
                target.customProperties(),
                target.bypassRequests(),
                target.lfs());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
