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
class GitHubGitBlobsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitBlobsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitBlobsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createBlob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/git/blobs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubShortBlob.class, "short-blob.json")));

        final GitHubShortBlob result =
                call(api -> api.createBlob("owner", "repo", GitDatabaseCatalogFixtures.createBlobPayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.shortBlob());
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/blobs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/git/blobs",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.createBlobPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/git/blobs", "Content-Type", "application/json");
    }

    @Test
    void createBlob_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/git/blobs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitBlobsApi, Object> request =
                api -> api.createBlob("owner", "repo", GitDatabaseCatalogFixtures.createBlobPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/blobs");
    }

    @Test
    void getBlob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/blobs/file_sha",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubBlob.class, "blob.json")));

        final Optional<GitHubBlob> result = call(api -> api.getBlob("owner", "repo", "file_sha"));

        assertThat(result).contains(GitDatabaseCatalogFixtures.blob());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/blobs/file_sha");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/blobs/file_sha");
    }

    @Test
    void getBlob_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/git/blobs/file_sha", GitHubApiStubSupport.notFound());

        final Optional<GitHubBlob> result = call(api -> api.getBlob("owner", "repo", "file_sha"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/blobs/file_sha");
    }
}
