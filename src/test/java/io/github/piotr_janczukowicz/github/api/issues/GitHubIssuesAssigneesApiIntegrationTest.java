package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssue;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
class GitHubIssuesAssigneesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesAssigneesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesAssigneesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAssignees_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/assignees",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/assignees?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listAssignees("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/repos/owner/repo/assignees", 2);
    }

    @Test
    void checkUserCanBeAssigned_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/assignees/assignee", 200);

        final boolean exists = call(api -> api.checkUserCanBeAssigned("owner", "repo", "assignee"));

        assertThat(exists).isTrue();
    }

    @Test
    void addAssignees_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(
                api -> api.addAssignees("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addAssigneesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/assignees");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addAssigneesPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/assignees", "Content-Type", "application/json");
    }

    @Test
    void addAssignees_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/assignees", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesAssigneesApi, Object> request =
                api -> api.addAssignees("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addAssigneesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void addAssigneesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.addAssignees("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/assignees");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void addAssigneesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/assignees", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesAssigneesApi, Object> request =
                api -> api.addAssignees("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void removeAssignees_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api ->
                api.removeAssignees("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeAssigneesPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/assignees");
        HTTP.verifyBody(
                DELETE,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.removeAssigneesPayload()));
        HTTP.verifyHeader(DELETE, "/repos/owner/repo/issues/3000000000/assignees", "Content-Type", "application/json");
    }

    @Test
    void removeAssignees_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/assignees", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesAssigneesApi, Object> request = api ->
                api.removeAssignees("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.removeAssigneesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void removeAssigneesWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/assignees",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.removeAssignees("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/assignees");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void removeAssigneesWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/assignees", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesAssigneesApi, Object> request =
                api -> api.removeAssignees("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/assignees");
    }

    @Test
    void checkUserCanBeAssignedToIssue_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/3000000000/assignees/assignee", 200);

        final boolean exists =
                call(api -> api.checkUserCanBeAssignedToIssue("owner", "repo", 3_000_000_000L, "assignee"));

        assertThat(exists).isTrue();
    }
}
