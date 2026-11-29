package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCodespacesApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubCodespacesApi target = new GitHubCodespacesApi(caller);

        final List<Object> first = List.of(
                target.codespace(),
                target.organizations(),
                target.organizationSecrets(),
                target.machines(),
                target.repositorySecrets(),
                target.secrets());
        final List<Object> second = List.of(
                target.codespace(),
                target.organizations(),
                target.organizationSecrets(),
                target.machines(),
                target.repositorySecrets(),
                target.secrets());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
