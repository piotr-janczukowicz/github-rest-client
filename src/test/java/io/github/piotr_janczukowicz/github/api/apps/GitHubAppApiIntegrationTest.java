package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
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
class GitHubAppApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAppApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAppApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAppApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAppApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/app",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIntegration.class, "integration.json")));

        final GitHubIntegration result = call(GitHubAppApi::getAuthenticated);

        assertThat(result).isEqualTo(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/app");
        HTTP.verifyNoQueryParam(GET, "/app", "client_id");
        HTTP.verifyAbsentBody(GET, "/app");
    }

    @Test
    void getAuthenticated_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/app", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = GitHubAppApi::getAuthenticated;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/app");
    }

    @Test
    void createFromManifest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/app-manifests/code/conversions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCreateFromManifestResponse.class, "create-from-manifest-response.json")));

        final GitHubCreateFromManifestResponse result = call(api -> api.createFromManifest("code"));

        assertThat(result).isEqualTo(AppsCatalogFixtures.createFromManifestResponse());
        HTTP.verifyRequested(POST, "/app-manifests/code/conversions");
        HTTP.verifyAbsentBody(POST, "/app-manifests/code/conversions");
    }

    @Test
    void createFromManifest_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/app-manifests/code/conversions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.createFromManifest("code");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/app-manifests/code/conversions");
    }

    @Test
    void listInstallationRequestsForAuthenticatedApp_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/app/installation-requests",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubIntegrationInstallationRequest.class,
                                        "integration-installation-request.json")
                                + "]")
                        .header("Link", "<" + base + "/app/installation-requests?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubIntegrationInstallationRequest.class, "integration-installation-request.json")
                        + "]"));

        final List<GitHubIntegrationInstallationRequest> items =
                call(api -> api.listInstallationRequestsForAuthenticatedApp().all());

        assertThat(items)
                .containsExactly(
                        AppsCatalogFixtures.integrationInstallationRequest(),
                        AppsCatalogFixtures.integrationInstallationRequest());
        HTTP.verifyRequested(GET, "/app/installation-requests", 2);
    }

    @Test
    void listInstallations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/app/installations",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]")
                        .header("Link", "<" + base + "/app/installations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]"));

        final List<GitHubInstallation> items =
                call(api -> api.listInstallations().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.installation(), CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/app/installations", 2);
    }

    @Test
    void getInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/app/installations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final Optional<GitHubInstallation> result = call(api -> api.getInstallation(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/app/installations/3000000000");
        HTTP.verifyAbsentBody(GET, "/app/installations/3000000000");
    }

    @Test
    void getInstallation_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/app/installations/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubInstallation> result = call(api -> api.getInstallation(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/app/installations/3000000000");
    }

    @Test
    void deleteInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/app/installations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteInstallation(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/app/installations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/app/installations/3000000000");
    }

    @Test
    void deleteInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/app/installations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppApi> request = api -> api.deleteInstallation(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/app/installations/3000000000");
    }

    @Test
    void createInstallationAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/app/installations/3000000000/access_tokens",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        final GitHubInstallationToken result = call(api -> api.createInstallationAccessToken(
                3_000_000_000L, AppsCatalogFixtures.createInstallationAccessTokenPayload()));

        assertThat(result).isEqualTo(AppsCatalogFixtures.installationToken());
        HTTP.verifyRequested(POST, "/app/installations/3000000000/access_tokens");
        HTTP.verifyNoQueryParam(POST, "/app/installations/3000000000/access_tokens", "client_id");
        HTTP.verifyBody(
                POST,
                "/app/installations/3000000000/access_tokens",
                GitHubApiStubSupport.json(AppsCatalogFixtures.createInstallationAccessTokenPayload()));
        HTTP.verifyHeader(POST, "/app/installations/3000000000/access_tokens", "Content-Type", "application/json");
    }

    @Test
    void createInstallationAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/app/installations/3000000000/access_tokens", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.createInstallationAccessToken(
                3_000_000_000L, AppsCatalogFixtures.createInstallationAccessTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/app/installations/3000000000/access_tokens");
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/app/installations/3000000000/access_tokens",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        final GitHubInstallationToken result = call(api -> api.createInstallationAccessToken(3_000_000_000L));

        assertThat(result).isEqualTo(AppsCatalogFixtures.installationToken());
        HTTP.verifyRequested(POST, "/app/installations/3000000000/access_tokens");
        HTTP.verifyNoQueryParam(POST, "/app/installations/3000000000/access_tokens", "client_id");
        HTTP.verifyAbsentBody(POST, "/app/installations/3000000000/access_tokens");
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/app/installations/3000000000/access_tokens", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.createInstallationAccessToken(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/app/installations/3000000000/access_tokens");
    }

    @Test
    void suspendInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/app/installations/3000000000/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.suspendInstallation(3_000_000_000L));

        HTTP.verifyRequested(PUT, "/app/installations/3000000000/suspended");
        HTTP.verifyAbsentBody(PUT, "/app/installations/3000000000/suspended");
    }

    @Test
    void suspendInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/app/installations/3000000000/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppApi> request = api -> api.suspendInstallation(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/app/installations/3000000000/suspended");
    }

    @Test
    void unsuspendInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/app/installations/3000000000/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.unsuspendInstallation(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/app/installations/3000000000/suspended");
        HTTP.verifyAbsentBody(DELETE, "/app/installations/3000000000/suspended");
    }

    @Test
    void unsuspendInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/app/installations/3000000000/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppApi> request = api -> api.unsuspendInstallation(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/app/installations/3000000000/suspended");
    }

    @Test
    void scopeToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/applications/client_id/token/scoped",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result =
                call(api -> api.scopeToken("client_id", AppsCatalogFixtures.scopeTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(POST, "/applications/client_id/token/scoped");
        HTTP.verifyBody(
                POST,
                "/applications/client_id/token/scoped",
                GitHubApiStubSupport.json(AppsCatalogFixtures.scopeTokenPayload()));
        HTTP.verifyHeader(POST, "/applications/client_id/token/scoped", "Content-Type", "application/json");
    }

    @Test
    void scopeToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/applications/client_id/token/scoped", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request =
                api -> api.scopeToken("client_id", AppsCatalogFixtures.scopeTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/applications/client_id/token/scoped");
    }

    @Test
    void getBySlug_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/apps/app_slug",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIntegration.class, "integration.json")));

        final Optional<GitHubIntegration> result = call(api -> api.getBySlug("app_slug"));

        assertThat(result).contains(CommonCatalogFixtures.integration());
        HTTP.verifyRequested(GET, "/apps/app_slug");
        HTTP.verifyAbsentBody(GET, "/apps/app_slug");
    }

    @Test
    void getBySlug_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/apps/app_slug", GitHubApiStubSupport.notFound());

        final Optional<GitHubIntegration> result = call(api -> api.getBySlug("app_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/apps/app_slug");
    }

    @Test
    void getOrgInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/installation",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = call(api -> api.getOrgInstallation("org"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/orgs/org/installation");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/installation", "client_id");
        HTTP.verifyAbsentBody(GET, "/orgs/org/installation");
    }

    @Test
    void getOrgInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/installation", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.getOrgInstallation("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/installation");
    }

    @Test
    void getRepoInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/installation",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = call(api -> api.getRepoInstallation("owner", "repo"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/repos/owner/repo/installation");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/installation", "client_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/installation");
    }

    @Test
    void getRepoInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/installation", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.getRepoInstallation("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/installation");
    }

    @Test
    void getUserInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/users/username/installation",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final Optional<GitHubInstallation> result = call(api -> api.getUserInstallation("username"));

        assertThat(result).contains(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/users/username/installation");
        HTTP.verifyNoQueryParam(GET, "/users/username/installation", "client_id");
        HTTP.verifyAbsentBody(GET, "/users/username/installation");
    }

    @Test
    void getUserInstallation_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/users/username/installation", GitHubApiStubSupport.notFound());

        final Optional<GitHubInstallation> result = call(api -> api.getUserInstallation("username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/users/username/installation");
    }

    @Test
    void getEnterpriseInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/installation",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = call(api -> api.getEnterpriseInstallation("enterprise"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/installation");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/installation");
    }

    @Test
    void getEnterpriseInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/installation", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppApi, Object> request = api -> api.getEnterpriseInstallation("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/installation");
    }
}
