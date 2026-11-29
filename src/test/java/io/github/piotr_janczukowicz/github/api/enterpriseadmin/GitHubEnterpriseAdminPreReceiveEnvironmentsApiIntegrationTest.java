package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubEnterpriseAdminPreReceiveEnvironmentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminPreReceiveEnvironmentsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminPreReceiveEnvironmentsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminPreReceiveEnvironmentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPreReceiveEnvironments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/admin/pre-receive-environments",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]")
                        .header("Link", "<" + base + "/admin/pre-receive-environments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")
                                + "]"));

        final List<GitHubPreReceiveEnvironment> items =
                call(api -> api.listPreReceiveEnvironments().all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.preReceiveEnvironment(),
                        EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
        HTTP.verifyRequested(GET, "/admin/pre-receive-environments", 2);
    }

    @Test
    void createPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/pre-receive-environments",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result = call(api ->
                api.createPreReceiveEnvironment(EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
        HTTP.verifyRequested(POST, "/admin/pre-receive-environments");
        HTTP.verifyBody(
                POST,
                "/admin/pre-receive-environments",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload()));
        HTTP.verifyHeader(POST, "/admin/pre-receive-environments", "Content-Type", "application/json");
    }

    @Test
    void createPreReceiveEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/pre-receive-environments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveEnvironmentsApi, Object> request = api ->
                api.createPreReceiveEnvironment(EnterpriseAdminCatalogFixtures.createPreReceiveEnvironmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/pre-receive-environments");
    }

    @Test
    void getPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/admin/pre-receive-environments/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final Optional<GitHubPreReceiveEnvironment> result = call(api -> api.getPreReceiveEnvironment(3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
        HTTP.verifyRequested(GET, "/admin/pre-receive-environments/3000000000");
        HTTP.verifyAbsentBody(GET, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void getPreReceiveEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/admin/pre-receive-environments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubPreReceiveEnvironment> result = call(api -> api.getPreReceiveEnvironment(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void updatePreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/pre-receive-environments/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result = call(api -> api.updatePreReceiveEnvironment(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-environments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/admin/pre-receive-environments/3000000000",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload()));
        HTTP.verifyHeader(PATCH, "/admin/pre-receive-environments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updatePreReceiveEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/pre-receive-environments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveEnvironmentsApi, Object> request =
                api -> api.updatePreReceiveEnvironment(
                        3_000_000_000L, EnterpriseAdminCatalogFixtures.updatePreReceiveEnvironmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/pre-receive-environments/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPreReceiveEnvironment.class, "pre-receive-environment.json")));

        final GitHubPreReceiveEnvironment result = call(api -> api.updatePreReceiveEnvironment(3_000_000_000L));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironment());
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-environments/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void updatePreReceiveEnvironmentWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/pre-receive-environments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveEnvironmentsApi, Object> request =
                api -> api.updatePreReceiveEnvironment(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void deletePreReceiveEnvironment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/pre-receive-environments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deletePreReceiveEnvironment(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/admin/pre-receive-environments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void deletePreReceiveEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/pre-receive-environments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminPreReceiveEnvironmentsApi> request =
                api -> api.deletePreReceiveEnvironment(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/pre-receive-environments/3000000000");
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/pre-receive-environments/3000000000/downloads",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPreReceiveEnvironmentDownloadStatus.class,
                        "pre-receive-environment-download-status.json")));

        final GitHubPreReceiveEnvironmentDownloadStatus result =
                call(api -> api.startPreReceiveEnvironmentDownload(3_000_000_000L));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus());
        HTTP.verifyRequested(POST, "/admin/pre-receive-environments/3000000000/downloads");
        HTTP.verifyAbsentBody(POST, "/admin/pre-receive-environments/3000000000/downloads");
    }

    @Test
    void startPreReceiveEnvironmentDownload_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/pre-receive-environments/3000000000/downloads", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminPreReceiveEnvironmentsApi, Object> request =
                api -> api.startPreReceiveEnvironmentDownload(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/pre-receive-environments/3000000000/downloads");
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/admin/pre-receive-environments/3000000000/downloads/latest",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubPreReceiveEnvironmentDownloadStatus.class,
                        "pre-receive-environment-download-status.json")));

        final Optional<GitHubPreReceiveEnvironmentDownloadStatus> result =
                call(api -> api.getDownloadStatusForPreReceiveEnvironment(3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.preReceiveEnvironmentDownloadStatus());
        HTTP.verifyRequested(GET, "/admin/pre-receive-environments/3000000000/downloads/latest");
        HTTP.verifyAbsentBody(GET, "/admin/pre-receive-environments/3000000000/downloads/latest");
    }

    @Test
    void getDownloadStatusForPreReceiveEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/admin/pre-receive-environments/3000000000/downloads/latest", GitHubApiStubSupport.notFound());

        final Optional<GitHubPreReceiveEnvironmentDownloadStatus> result =
                call(api -> api.getDownloadStatusForPreReceiveEnvironment(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/admin/pre-receive-environments/3000000000/downloads/latest");
    }
}
