package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubIssuesIssueDependenciesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesIssueDependenciesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesIssueDependenciesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDependenciesBlockedBy_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/issues/3000000000/dependencies/blocked_by?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items = call(api ->
                api.listDependenciesBlockedBy("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by", 2);
    }

    @Test
    void addBlockedByDependency_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.addBlockedByDependency(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addBlockedByDependencyPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addBlockedByDependencyPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by",
                "Content-Type",
                "application/json");
    }

    @Test
    void addBlockedByDependency_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesIssueDependenciesApi, Object> request = api -> api.addBlockedByDependency(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addBlockedByDependencyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by");
    }

    @Test
    void removeDependencyBlockedBy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result =
                call(api -> api.removeDependencyBlockedBy("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000");
    }

    @Test
    void removeDependencyBlockedBy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesIssueDependenciesApi, Object> request =
                api -> api.removeDependencyBlockedBy("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/dependencies/blocked_by/3000000000");
    }

    @Test
    void listDependenciesBlocking_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/dependencies/blocking",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/issues/3000000000/dependencies/blocking?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items = call(api ->
                api.listDependenciesBlocking("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/dependencies/blocking", 2);
    }
}
