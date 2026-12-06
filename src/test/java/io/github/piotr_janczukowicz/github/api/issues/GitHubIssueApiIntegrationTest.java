package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubIssueApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssueApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssueApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssueApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssueApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/issues",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header("Link", "<" + base + "/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/issues", 2);
    }

    @Test
    void listForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/issues",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items = call(api -> api.listForOrg("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/orgs/org/issues", 2);
    }

    @Test
    void listForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items =
                call(api -> api.listForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.create("owner", "repo", IssuesCatalogFixtures.createIssuePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.createIssuePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.create("owner", "repo", IssuesCatalogFixtures.createIssuePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final Optional<GitHubIssue> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/issues/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubIssue> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/issues/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueUpdate.class, "issue-update.json")));

        final GitHubIssueUpdate result =
                call(api -> api.update("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateIssuePayload()));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueUpdate());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/issues/3000000000",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.updateIssuePayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/issues/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/issues/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.update("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateIssuePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/issues/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueUpdate.class, "issue-update.json")));

        final GitHubIssueUpdate result = call(api -> api.update("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueUpdate());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/repos/owner/repo/issues/3000000000");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/issues/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request = api -> api.update("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/3000000000");
    }

    @Test
    void lock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.noContent());

        run(api -> api.lock("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.lockIssuePayload()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/lock");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/issues/3000000000/lock",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.lockIssuePayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/issues/3000000000/lock", "Content-Type", "application/json");
    }

    @Test
    void lock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssueApi> request =
                api -> api.lock("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.lockIssuePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/lock");
    }

    @Test
    void lockWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.noContent());

        run(api -> api.lock("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/lock");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/issues/3000000000/lock");
    }

    @Test
    void lockWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssueApi> request = api -> api.lock("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/3000000000/lock");
    }

    @Test
    void unlock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.noContent());

        run(api -> api.unlock("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/lock");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/lock");
    }

    @Test
    void unlock_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/lock", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssueApi> request = api -> api.unlock("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/lock");
    }

    @Test
    void listRelatesTo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/relates_to",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/relates_to?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items =
                call(api -> api.listRelatesTo("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/relates_to", 2);
    }

    @Test
    void addRelatesTo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/relates_to",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(
                api -> api.addRelatesTo("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addRelatesToPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/relates_to");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/relates_to",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.addRelatesToPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/relates_to", "Content-Type", "application/json");
    }

    @Test
    void addRelatesTo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/relates_to", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.addRelatesTo("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.addRelatesToPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/relates_to");
    }

    @Test
    void removeRelatesTo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/3000000000/relates_to/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssue.class, "issue.json")));

        final GitHubIssue result = call(api -> api.removeRelatesTo("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issue());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/relates_to/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/relates_to/3000000000");
    }

    @Test
    void removeRelatesTo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/relates_to/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.removeRelatesTo("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/relates_to/3000000000");
    }

    @Test
    void listSuggestions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/suggestions",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueSuggestion.class, "issue-suggestion.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/suggestions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueSuggestion.class, "issue-suggestion.json") + "]"));

        final List<GitHubIssueSuggestion> items =
                call(api -> api.listSuggestions("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(IssuesCatalogFixtures.issueSuggestion(), IssuesCatalogFixtures.issueSuggestion());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/suggestions", 2);
    }

    @Test
    void approveSuggestion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/suggestions/3000000000/approve",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubIssueSuggestion.class, "issue-suggestion.json")));

        final GitHubIssueSuggestion result =
                call(api -> api.approveSuggestion("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueSuggestion());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/approve");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/approve");
    }

    @Test
    void approveSuggestion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/suggestions/3000000000/approve",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.approveSuggestion("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/approve");
    }

    @Test
    void dismissSuggestion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/suggestions/3000000000/dismiss",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubIssueSuggestion.class, "issue-suggestion.json")));

        final GitHubIssueSuggestion result =
                call(api -> api.dismissSuggestion("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(IssuesCatalogFixtures.issueSuggestion());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/dismiss");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/dismiss");
    }

    @Test
    void dismissSuggestion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/suggestions/3000000000/dismiss",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssueApi, Object> request =
                api -> api.dismissSuggestion("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/suggestions/3000000000/dismiss");
    }

    @Test
    void listForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/issues",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]")
                        .header("Link", "<" + base + "/user/issues?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubIssue.class, "issue.json") + "]"));

        final List<GitHubIssue> items =
                call(api -> api.listForAuthenticatedUser().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issue(), CommonCatalogFixtures.issue());
        HTTP.verifyRequested(GET, "/user/issues", 2);
    }
}
