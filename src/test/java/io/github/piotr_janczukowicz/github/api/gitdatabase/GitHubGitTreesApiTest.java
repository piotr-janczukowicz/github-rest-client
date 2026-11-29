package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubGitTreesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGitTreesApi api() {
        return new GitHubGitTreesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGitTreesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createTree_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitTree.class, "git-tree.json")));

        final GitHubGitTree result = api().createTree("owner", "repo", GitDatabaseCatalogFixtures.createTreePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitTree());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/git/trees");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"tree\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createTree_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createTree("owner", "repo", GitDatabaseCatalogFixtures.createTreePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createTree_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGitTreesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createTree("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createTree_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitTreesApi api = api();
        final GitHubCreateTreePayload payload = GitDatabaseCatalogFixtures.createTreePayload();

        final Throwable thrown = catchThrowable(() -> api.createTree(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getTree_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitTree.class, "git-tree.json")));

        final Optional<GitHubGitTree> result = api().getTree("owner", "repo", "tree_sha");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GitDatabaseCatalogFixtures.gitTree());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/git/trees/tree_sha");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getTree_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGitTree> result = api().getTree("owner", "repo", "tree_sha");

        assertThat(result).isEmpty();
    }

    @Test
    void getTree_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitTree.class, "git-tree.json")));

        api().getTree("owner", "repo", "tree_sha", GitDatabaseCatalogFixtures.getTreeFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("recursive", "recursive");
    }

    @Test
    void getTree_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubGitTreesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTree("owner", "repo", "tree_sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTree_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitTreesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTree(value, "repo", "tree_sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
