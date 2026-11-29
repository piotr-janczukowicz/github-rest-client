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
class GitHubGitCommitsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitCommitsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitCommitsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/git/commits",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitCommit.class, "git-commit.json")));

        final GitHubGitCommit result =
                call(api -> api.createCommit("owner", "repo", GitDatabaseCatalogFixtures.createCommitPayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitCommit());
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/commits");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/git/commits",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.createCommitPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/git/commits", "Content-Type", "application/json");
    }

    @Test
    void createCommit_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/git/commits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitCommitsApi, Object> request =
                api -> api.createCommit("owner", "repo", GitDatabaseCatalogFixtures.createCommitPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/commits");
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/commits/commit_sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitCommit.class, "git-commit.json")));

        final Optional<GitHubGitCommit> result = call(api -> api.getCommit("owner", "repo", "commit_sha"));

        assertThat(result).contains(GitDatabaseCatalogFixtures.gitCommit());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/commits/commit_sha");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/commits/commit_sha");
    }

    @Test
    void getCommit_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/git/commits/commit_sha", GitHubApiStubSupport.notFound());

        final Optional<GitHubGitCommit> result = call(api -> api.getCommit("owner", "repo", "commit_sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/commits/commit_sha");
    }
}
