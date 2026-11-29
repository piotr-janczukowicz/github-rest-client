package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubGitTreesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitTreesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitTreesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createTree_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/git/trees",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitTree.class, "git-tree.json")));

        final GitHubGitTree result =
                call(api -> api.createTree("owner", "repo", GitDatabaseCatalogFixtures.createTreePayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitTree());
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/trees");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/git/trees",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.createTreePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/git/trees", "Content-Type", "application/json");
    }

    @Test
    void createTree_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/git/trees", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitTreesApi, Object> request =
                api -> api.createTree("owner", "repo", GitDatabaseCatalogFixtures.createTreePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/trees");
    }

    @Test
    void getTree_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/trees/tree_sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitTree.class, "git-tree.json")));

        final Optional<GitHubGitTree> result = call(api -> api.getTree("owner", "repo", "tree_sha"));

        assertThat(result).contains(GitDatabaseCatalogFixtures.gitTree());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/trees/tree_sha");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/git/trees/tree_sha", "recursive");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/trees/tree_sha");
    }

    @Test
    void getTree_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/git/trees/tree_sha", GitHubApiStubSupport.notFound());

        final Optional<GitHubGitTree> result = call(api -> api.getTree("owner", "repo", "tree_sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/trees/tree_sha");
    }
}
