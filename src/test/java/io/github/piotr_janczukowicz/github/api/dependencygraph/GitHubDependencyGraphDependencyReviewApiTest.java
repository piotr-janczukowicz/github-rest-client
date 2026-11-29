package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDependencyGraphDependencyReviewApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependencyGraphDependencyReviewApi api() {
        return new GitHubDependencyGraphDependencyReviewApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependencyGraphDependencyReviewApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void diffRange_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubDependencyGraphDiffEntry.class, "dependency-graph-diff-entry.json")
                                + "]"));

        final List<GitHubDependencyGraphDiffEntry> result = api().diffRange("owner", "repo", "basehead");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(DependencyGraphCatalogFixtures.dependencyGraphDiffEntry());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependency-graph/compare/basehead");
        });
    }

    @Test
    void diffRange_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubDependencyGraphDependencyReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.diffRange("owner", "repo", "basehead", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void diffRange_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphDependencyReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.diffRange(value, "repo", "basehead"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
