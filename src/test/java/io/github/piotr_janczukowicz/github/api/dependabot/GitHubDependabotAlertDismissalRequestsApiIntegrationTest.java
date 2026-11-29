package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
class GitHubDependabotAlertDismissalRequestsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependabotAlertDismissalRequestsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependabotAlertDismissalRequestsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDependabotAlertDismissalRequestsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDependabotAlertDismissalRequestsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDismissalRequestsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/dismissal-requests/dependabot",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/dismissal-requests/dependabot?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                        + "]"));

        final List<GitHubDependabotDismissalRequest> items =
                call(api -> api.listDismissalRequestsForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        DependabotCatalogFixtures.dependabotDismissalRequest(),
                        DependabotCatalogFixtures.dependabotDismissalRequest());
        HTTP.verifyRequested(GET, "/orgs/org/dismissal-requests/dependabot", 2);
    }

    @Test
    void listDismissalRequestsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/dependabot",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/dismissal-requests/dependabot?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")
                        + "]"));

        final List<GitHubDependabotDismissalRequest> items =
                call(api -> api.listDismissalRequestsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        DependabotCatalogFixtures.dependabotDismissalRequest(),
                        DependabotCatalogFixtures.dependabotDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/dependabot", 2);
    }

    @Test
    void getDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")));

        final Optional<GitHubDependabotDismissalRequest> result =
                call(api -> api.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(DependabotCatalogFixtures.dependabotDismissalRequest());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }

    @Test
    void getDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDependabotDismissalRequest> result =
                call(api -> api.getDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }

    @Test
    void createDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDependabotDismissalRequest.class, "dependabot-dismissal-request.json")));

        final GitHubDependabotDismissalRequest result = call(api -> api.createDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload()));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotDismissalRequest());
        HTTP.verifyRequested(POST, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.createDismissalRequestPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", "Content-Type", "application/json");
    }

    @Test
    void createDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotAlertDismissalRequestsApi, Object> request =
                api -> api.createDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.createDismissalRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }

    @Test
    void reviewDismissalRequestForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubReviewDismissalRequestResult.class, "review-dismissal-request-result.json")));

        final GitHubReviewDismissalRequestResult result = call(api -> api.reviewDismissalRequestForRepo(
                "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload()));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.reviewDismissalRequestResult());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.reviewDismissalRequestPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/repos/owner/repo/dismissal-requests/dependabot/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void reviewDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotAlertDismissalRequestsApi, Object> request =
                api -> api.reviewDismissalRequestForRepo(
                        "owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.reviewDismissalRequestPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }

    @Test
    void cancelDismissalRequestForRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }

    @Test
    void cancelDismissalRequestForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/repos/owner/repo/dismissal-requests/dependabot/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDependabotAlertDismissalRequestsApi> request =
                api -> api.cancelDismissalRequestForRepo("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/dismissal-requests/dependabot/3000000000");
    }
}
