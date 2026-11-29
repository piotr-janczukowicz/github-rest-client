package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubPagesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubPagesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubPagesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubPagesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubPagesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getPages_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPagesSite.class, "pages-site.json")));

        final Optional<GitHubPagesSite> result = call(api -> api.getPages("owner", "repo"));

        assertThat(result).contains(PagesCatalogFixtures.pagesSite());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages");
    }

    @Test
    void getPages_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pages", GitHubApiStubSupport.notFound());

        final Optional<GitHubPagesSite> result = call(api -> api.getPages("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages");
    }

    @Test
    void createPagesSite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pages",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPagesSite.class, "pages-site.json")));

        final GitHubPagesSite result =
                call(api -> api.createPagesSite("owner", "repo", PagesCatalogFixtures.createPagesSitePayload()));

        assertThat(result).isEqualTo(PagesCatalogFixtures.pagesSite());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pages",
                GitHubApiStubSupport.json(PagesCatalogFixtures.createPagesSitePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pages", "Content-Type", "application/json");
    }

    @Test
    void createPagesSite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pages", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPagesApi, Object> request =
                api -> api.createPagesSite("owner", "repo", PagesCatalogFixtures.createPagesSitePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages");
    }

    @Test
    void updateInformationAboutPagesSite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/pages", GitHubApiStubSupport.noContent());

        run(api -> api.updateInformationAboutPagesSite("owner", "repo", PagesCatalogFixtures.updatePagesSitePayload()));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/pages");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/pages",
                GitHubApiStubSupport.json(PagesCatalogFixtures.updatePagesSitePayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/pages", "Content-Type", "application/json");
    }

    @Test
    void updateInformationAboutPagesSite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/pages", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPagesApi> request = api ->
                api.updateInformationAboutPagesSite("owner", "repo", PagesCatalogFixtures.updatePagesSitePayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/pages");
    }

    @Test
    void deletePagesSite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/pages", GitHubApiStubSupport.noContent());

        run(api -> api.deletePagesSite("owner", "repo"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pages");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pages");
    }

    @Test
    void deletePagesSite_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/pages", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPagesApi> request = api -> api.deletePagesSite("owner", "repo");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pages");
    }

    @Test
    void listPagesBuilds_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/builds",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubPageBuild.class, "page-build.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/pages/builds?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPageBuild.class, "page-build.json") + "]"));

        final List<GitHubPageBuild> items =
                call(api -> api.listPagesBuilds("owner", "repo").all());

        assertThat(items).containsExactly(PagesCatalogFixtures.pageBuild(), PagesCatalogFixtures.pageBuild());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/builds", 2);
    }

    @Test
    void requestPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pages/builds",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPageBuildStatus.class, "page-build-status.json")));

        final GitHubPageBuildStatus result = call(api -> api.requestPagesBuild("owner", "repo"));

        assertThat(result).isEqualTo(PagesCatalogFixtures.pageBuildStatus());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/builds");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pages/builds");
    }

    @Test
    void requestPagesBuild_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pages/builds", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPagesApi, Object> request = api -> api.requestPagesBuild("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/builds");
    }

    @Test
    void getLatestPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/builds/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPageBuild.class, "page-build.json")));

        final GitHubPageBuild result = call(api -> api.getLatestPagesBuild("owner", "repo"));

        assertThat(result).isEqualTo(PagesCatalogFixtures.pageBuild());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/builds/latest");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/builds/latest");
    }

    @Test
    void getLatestPagesBuild_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/pages/builds/latest", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPagesApi, Object> request = api -> api.getLatestPagesBuild("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/builds/latest");
    }

    @Test
    void getPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/builds/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubPageBuild.class, "page-build.json")));

        final Optional<GitHubPageBuild> result = call(api -> api.getPagesBuild("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(PagesCatalogFixtures.pageBuild());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/builds/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/builds/3000000000");
    }

    @Test
    void getPagesBuild_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pages/builds/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPageBuild> result = call(api -> api.getPagesBuild("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/builds/3000000000");
    }

    @Test
    void createPagesDeployment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pages/deployments",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPagesDeployment.class, "pages-deployment.json")));

        final GitHubPagesDeployment result = call(
                api -> api.createPagesDeployment("owner", "repo", PagesCatalogFixtures.createPagesDeploymentPayload()));

        assertThat(result).isEqualTo(PagesCatalogFixtures.pagesDeployment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/deployments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pages/deployments",
                GitHubApiStubSupport.json(PagesCatalogFixtures.createPagesDeploymentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/pages/deployments", "Content-Type", "application/json");
    }

    @Test
    void createPagesDeployment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pages/deployments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubPagesApi, Object> request =
                api -> api.createPagesDeployment("owner", "repo", PagesCatalogFixtures.createPagesDeploymentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/deployments");
    }

    @Test
    void getPagesDeployment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/deployments/pages_deployment_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPagesDeploymentStatusResponse.class, "pages-deployment-status-response.json")));

        final Optional<GitHubPagesDeploymentStatusResponse> result =
                call(api -> api.getPagesDeployment("owner", "repo", "pages_deployment_id"));

        assertThat(result).contains(PagesCatalogFixtures.pagesDeploymentStatusResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/deployments/pages_deployment_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/deployments/pages_deployment_id");
    }

    @Test
    void getPagesDeployment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pages/deployments/pages_deployment_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubPagesDeploymentStatusResponse> result =
                call(api -> api.getPagesDeployment("owner", "repo", "pages_deployment_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/deployments/pages_deployment_id");
    }

    @Test
    void cancelPagesDeployment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pages/deployments/pages_deployment_id/cancel",
                GitHubApiStubSupport.noContent());

        run(api -> api.cancelPagesDeployment("owner", "repo", "pages_deployment_id"));

        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/deployments/pages_deployment_id/cancel");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/pages/deployments/pages_deployment_id/cancel");
    }

    @Test
    void cancelPagesDeployment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pages/deployments/pages_deployment_id/cancel",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubPagesApi> request =
                api -> api.cancelPagesDeployment("owner", "repo", "pages_deployment_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pages/deployments/pages_deployment_id/cancel");
    }

    @Test
    void getPagesHealthCheck_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/health",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPagesHealthCheck.class, "pages-health-check.json")));

        final Optional<GitHubPagesHealthCheck> result = call(api -> api.getPagesHealthCheck("owner", "repo"));

        assertThat(result).contains(PagesCatalogFixtures.pagesHealthCheck());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/health");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/health");
    }

    @Test
    void getPagesHealthCheck_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pages/health", StubHttpServer.status(202));

        final Optional<GitHubPagesHealthCheck> result = call(api -> api.getPagesHealthCheck("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/health");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/health");
    }

    @Test
    void getPagesHealthCheck_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/pages/health",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPagesHealthCheck.class, "pages-health-check.json")));

        final HttpComputed<GitHubPagesHealthCheck> result =
                call(api -> api.getPagesHealthCheck("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(PagesCatalogFixtures.pagesHealthCheck()));
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/health");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/health");
    }

    @Test
    void getPagesHealthCheck_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/pages/health", StubHttpServer.status(202));

        final HttpComputed<GitHubPagesHealthCheck> result =
                call(api -> api.getPagesHealthCheck("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/pages/health");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/pages/health");
    }
}
