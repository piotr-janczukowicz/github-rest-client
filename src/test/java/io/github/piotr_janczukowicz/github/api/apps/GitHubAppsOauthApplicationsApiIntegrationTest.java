package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAppsOauthApplicationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAppsOauthApplicationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAppsOauthApplicationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubAppsOauthApplicationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubAppsOauthApplicationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void deleteAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/applications/client_id/grant", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAuthorization("client_id", AppsCatalogFixtures.deleteAuthorizationPayload()));

        HTTP.verifyRequested(DELETE, "/applications/client_id/grant");
        HTTP.verifyBody(
                DELETE,
                "/applications/client_id/grant",
                GitHubApiStubSupport.json(AppsCatalogFixtures.deleteAuthorizationPayload()));
        HTTP.verifyHeader(DELETE, "/applications/client_id/grant", "Content-Type", "application/json");
    }

    @Test
    void deleteAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/applications/client_id/grant", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsOauthApplicationsApi> request =
                api -> api.deleteAuthorization("client_id", AppsCatalogFixtures.deleteAuthorizationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/applications/client_id/grant");
    }

    @Test
    void checkToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/applications/client_id/token",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result =
                call(api -> api.checkToken("client_id", AppsCatalogFixtures.checkTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(POST, "/applications/client_id/token");
        HTTP.verifyBody(
                POST,
                "/applications/client_id/token",
                GitHubApiStubSupport.json(AppsCatalogFixtures.checkTokenPayload()));
        HTTP.verifyHeader(POST, "/applications/client_id/token", "Content-Type", "application/json");
    }

    @Test
    void checkToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/applications/client_id/token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppsOauthApplicationsApi, Object> request =
                api -> api.checkToken("client_id", AppsCatalogFixtures.checkTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/applications/client_id/token");
    }

    @Test
    void resetToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/applications/client_id/token",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result =
                call(api -> api.resetToken("client_id", AppsCatalogFixtures.resetTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(PATCH, "/applications/client_id/token");
        HTTP.verifyBody(
                PATCH,
                "/applications/client_id/token",
                GitHubApiStubSupport.json(AppsCatalogFixtures.resetTokenPayload()));
        HTTP.verifyHeader(PATCH, "/applications/client_id/token", "Content-Type", "application/json");
    }

    @Test
    void resetToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/applications/client_id/token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubAppsOauthApplicationsApi, Object> request =
                api -> api.resetToken("client_id", AppsCatalogFixtures.resetTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/applications/client_id/token");
    }

    @Test
    void deleteToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/applications/client_id/token", GitHubApiStubSupport.noContent());

        run(api -> api.deleteToken("client_id", AppsCatalogFixtures.deleteTokenPayload()));

        HTTP.verifyRequested(DELETE, "/applications/client_id/token");
        HTTP.verifyBody(
                DELETE,
                "/applications/client_id/token",
                GitHubApiStubSupport.json(AppsCatalogFixtures.deleteTokenPayload()));
        HTTP.verifyHeader(DELETE, "/applications/client_id/token", "Content-Type", "application/json");
    }

    @Test
    void deleteToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/applications/client_id/token", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubAppsOauthApplicationsApi> request =
                api -> api.deleteToken("client_id", AppsCatalogFixtures.deleteTokenPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/applications/client_id/token");
    }
}
