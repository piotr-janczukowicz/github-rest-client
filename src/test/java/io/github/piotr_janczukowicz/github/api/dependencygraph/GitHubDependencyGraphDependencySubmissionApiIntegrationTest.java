package io.github.piotr_janczukowicz.github.api.dependencygraph;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependencyGraphDependencySubmissionApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependencyGraphDependencySubmissionApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependencyGraphDependencySubmissionApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createRepositorySnapshot_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/dependency-graph/snapshots",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateRepositorySnapshotResponse.class, "create-repository-snapshot-response.json")));

        final GitHubCreateRepositorySnapshotResponse result = call(api -> api.createRepositorySnapshot(
                "owner", "repo", DependencyGraphCatalogFixtures.createRepositorySnapshotPayload()));

        assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.createRepositorySnapshotResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependency-graph/snapshots");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/dependency-graph/snapshots",
                GitHubApiStubSupport.json(DependencyGraphCatalogFixtures.createRepositorySnapshotPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/dependency-graph/snapshots", "Content-Type", "application/json");
    }

    @Test
    void createRepositorySnapshot_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/dependency-graph/snapshots", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependencyGraphDependencySubmissionApi, Object> request =
                api -> api.createRepositorySnapshot(
                        "owner", "repo", DependencyGraphCatalogFixtures.createRepositorySnapshotPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/dependency-graph/snapshots");
    }
}
