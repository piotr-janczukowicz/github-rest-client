package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGitDatabaseApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGitDatabaseApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubGitDatabaseApi target = new GitHubGitDatabaseApi(caller);

        final List<Object> first =
                List.of(target.blobs(), target.commits(), target.refs(), target.tags(), target.trees());
        final List<Object> second =
                List.of(target.blobs(), target.commits(), target.refs(), target.tags(), target.trees());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
