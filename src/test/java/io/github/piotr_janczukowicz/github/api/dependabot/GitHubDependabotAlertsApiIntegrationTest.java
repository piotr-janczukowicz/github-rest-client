package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependabotAlertsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependabotAlertsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependabotAlertsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAlertsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/dependabot/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]")
                        .header("Link", "<" + base + "/enterprises/enterprise/dependabot/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubDependabotAlertWithRepository.class, "dependabot-alert-with-repository.json")
                        + "]"));

        final List<GitHubDependabotAlertWithRepository> items =
                call(api -> api.listAlertsForEnterprise("enterprise").all());

        assertThat(items)
                .containsExactly(
                        DependabotCatalogFixtures.dependabotAlertWithRepository(),
                        DependabotCatalogFixtures.dependabotAlertWithRepository());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/dependabot/alerts", 2);
    }

    @Test
    void listAlertsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/dependabot/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubDependabotAlertWithRepository.class,
                                        "dependabot-alert-with-repository.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/dependabot/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubDependabotAlertWithRepository.class, "dependabot-alert-with-repository.json")
                        + "]"));

        final List<GitHubDependabotAlertWithRepository> items =
                call(api -> api.listAlertsForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        DependabotCatalogFixtures.dependabotAlertWithRepository(),
                        DependabotCatalogFixtures.dependabotAlertWithRepository());
        HTTP.verifyRequested(GET, "/orgs/org/dependabot/alerts", 2);
    }

    @Test
    void listAlertsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependabot/alerts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/dependabot/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json") + "]"));

        final List<GitHubDependabotAlert> items =
                call(api -> api.listAlertsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        DependabotCatalogFixtures.dependabotAlert(), DependabotCatalogFixtures.dependabotAlert());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/alerts", 2);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependabot/alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json")));

        final Optional<GitHubDependabotAlert> result = call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(DependabotCatalogFixtures.dependabotAlert());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/alerts/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependabot/alerts/3000000000");
    }

    @Test
    void getAlert_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/dependabot/alerts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDependabotAlert> result = call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/alerts/3000000000");
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/dependabot/alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotAlert.class, "dependabot-alert.json")));

        final GitHubDependabotAlert result = call(api ->
                api.updateAlert("owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.updateAlertPayload()));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotAlert());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dependabot/alerts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/dependabot/alerts/3000000000",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.updateAlertPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/dependabot/alerts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateAlert_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/dependabot/alerts/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotAlertsApi, Object> request =
                api -> api.updateAlert("owner", "repo", 3_000_000_000L, DependabotCatalogFixtures.updateAlertPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/dependabot/alerts/3000000000");
    }
}
