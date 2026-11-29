package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependencyGraphDependencyReviewApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependencyGraphDependencyReviewApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependencyGraphDependencyReviewApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void diffRange_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependency-graph/compare/basehead",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubDependencyGraphDiffEntry.class, "dependency-graph-diff-entry.json")
                        + "]"));

        final List<GitHubDependencyGraphDiffEntry> result = call(api -> api.diffRange("owner", "repo", "basehead"));

        assertThat(result).containsExactly(DependencyGraphCatalogFixtures.dependencyGraphDiffEntry());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependency-graph/compare/basehead");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/dependency-graph/compare/basehead", "name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependency-graph/compare/basehead");
    }
}
