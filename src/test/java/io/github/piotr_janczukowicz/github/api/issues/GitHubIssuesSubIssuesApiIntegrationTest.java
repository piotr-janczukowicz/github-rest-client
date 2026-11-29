package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssuesSubIssuesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesSubIssuesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesSubIssuesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getParent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/parent",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final Optional<GitHubIssue> result = call(api -> api.getParent("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/parent");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/issues/3000000000/parent");
    }

    @Test
    void getParent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/3000000000/parent", GitHubApiStubSupport.notFound());

        final Optional<GitHubIssue> result = call(api -> api.getParent("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/parent");
    }

    @Test
    void removeSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/sub_issue",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api ->
                api.removeSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/sub_issue");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/issues/3000000000/sub_issue",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.removeSubIssuePayload()));
        HTTP.verifyHeader(DELETE, "/repos/owner/repo/issues/3000000000/sub_issue", "Content-Type", "application/json");
    }

    @Test
    void removeSubIssue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/sub_issue", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesSubIssuesApi, Object> request = api ->
                api.removeSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeSubIssuePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/sub_issue");
    }

    @Test
    void listSubIssues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/sub_issues",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/sub_issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items =
                call(api -> api.listSubIssues("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/sub_issues", 2);
    }

    @Test
    void addSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/sub_issues",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(
                api -> api.addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/sub_issues");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/sub_issues",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addSubIssuePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/sub_issues", "Content-Type", "application/json");
    }

    @Test
    void addSubIssue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/sub_issues", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesSubIssuesApi, Object> request =
                api -> api.addSubIssue("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addSubIssuePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/sub_issues");
    }

    @Test
    void reprioritizeSubIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/issues/3000000000/sub_issues/priority",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.reprioritizeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000/sub_issues/priority");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/issues/3000000000/sub_issues/priority",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.reprioritizeSubIssuePayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/issues/3000000000/sub_issues/priority", "Content-Type", "application/json");
    }

    @Test
    void reprioritizeSubIssue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/issues/3000000000/sub_issues/priority", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesSubIssuesApi, Object> request = api -> api.reprioritizeSubIssue(
                "owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.reprioritizeSubIssuePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000/sub_issues/priority");
    }
}
