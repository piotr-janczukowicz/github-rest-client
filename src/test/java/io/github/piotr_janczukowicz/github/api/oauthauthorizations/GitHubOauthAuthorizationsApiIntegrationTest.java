package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOauthAuthorizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOauthAuthorizationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOauthAuthorizationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOauthAuthorizationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOauthAuthorizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listGrants_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/applications/grants",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]")
                        .header("Link", "<" + base + "/applications/grants?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]"));

        final List<GitHubApplicationGrant> items = call(api -> api.listGrants().all());

        assertThat(items)
                .containsExactly(
                        OauthAuthorizationsCatalogFixtures.applicationGrant(),
                        OauthAuthorizationsCatalogFixtures.applicationGrant());
        HTTP.verifyRequested(GET, "/applications/grants", 2);
    }

    @Test
    void getGrant_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/applications/grants/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json")));

        final Optional<GitHubApplicationGrant> result = call(api -> api.getGrant(3_000_000_000L));

        assertThat(result).contains(OauthAuthorizationsCatalogFixtures.applicationGrant());
        HTTP.verifyRequested(GET, "/applications/grants/3000000000");
        HTTP.verifyAbsentBody(GET, "/applications/grants/3000000000");
    }

    @Test
    void getGrant_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/applications/grants/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubApplicationGrant> result = call(api -> api.getGrant(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/applications/grants/3000000000");
    }

    @Test
    void deleteGrant_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/applications/grants/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteGrant(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/applications/grants/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/applications/grants/3000000000");
    }

    @Test
    void deleteGrant_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/applications/grants/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOauthAuthorizationsApi> request = api -> api.deleteGrant(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/applications/grants/3000000000");
    }

    @Test
    void listAuthorizations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/authorizations",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]")
                        .header("Link", "<" + base + "/authorizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final List<GitHubAuthorization> items =
                call(api -> api.listAuthorizations().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.authorization(), CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(GET, "/authorizations", 2);
    }

    @Test
    void createAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/authorizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result =
                call(api -> api.createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(POST, "/authorizations");
        HTTP.verifyBody(
                POST,
                "/authorizations",
                GitHubApiStubSupport.json(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload()));
        HTTP.verifyHeader(POST, "/authorizations", "Content-Type", "application/json");
    }

    @Test
    void createAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/authorizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request =
                api -> api.createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/authorizations");
    }

    @Test
    void createAuthorizationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/authorizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(GitHubOauthAuthorizationsApi::createAuthorization);

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(POST, "/authorizations");
        HTTP.verifyAbsentBody(POST, "/authorizations");
    }

    @Test
    void createAuthorizationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/authorizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request =
                GitHubOauthAuthorizationsApi::createAuthorization;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/authorizations");
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/authorizations/clients/client_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(api -> api.getOrCreateAuthorizationForApp(
                "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(PUT, "/authorizations/clients/client_id");
        HTTP.verifyBody(
                PUT,
                "/authorizations/clients/client_id",
                GitHubApiStubSupport.json(OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload()));
        HTTP.verifyHeader(PUT, "/authorizations/clients/client_id", "Content-Type", "application/json");
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/authorizations/clients/client_id", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request = api -> api.getOrCreateAuthorizationForApp(
                "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/authorizations/clients/client_id");
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/authorizations/clients/client_id/fingerprint",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(api -> api.getOrCreateAuthorizationForAppAndFingerprint(
                "client_id",
                "fingerprint",
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(PUT, "/authorizations/clients/client_id/fingerprint");
        HTTP.verifyBody(
                PUT,
                "/authorizations/clients/client_id/fingerprint",
                GitHubApiStubSupport.json(
                        OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload()));
        HTTP.verifyHeader(PUT, "/authorizations/clients/client_id/fingerprint", "Content-Type", "application/json");
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/authorizations/clients/client_id/fingerprint", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request =
                api -> api.getOrCreateAuthorizationForAppAndFingerprint(
                        "client_id",
                        "fingerprint",
                        OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/authorizations/clients/client_id/fingerprint");
    }

    @Test
    void getAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/authorizations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final Optional<GitHubAuthorization> result = call(api -> api.getAuthorization(3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(GET, "/authorizations/3000000000");
        HTTP.verifyAbsentBody(GET, "/authorizations/3000000000");
    }

    @Test
    void getAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/authorizations/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubAuthorization> result = call(api -> api.getAuthorization(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/authorizations/3000000000");
    }

    @Test
    void updateAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/authorizations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(api -> api.updateAuthorization(
                3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(PATCH, "/authorizations/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/authorizations/3000000000",
                GitHubApiStubSupport.json(OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload()));
        HTTP.verifyHeader(PATCH, "/authorizations/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/authorizations/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request = api -> api.updateAuthorization(
                3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/authorizations/3000000000");
    }

    @Test
    void updateAuthorizationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/authorizations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(api -> api.updateAuthorization(3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(PATCH, "/authorizations/3000000000");
        HTTP.verifyAbsentBody(PATCH, "/authorizations/3000000000");
    }

    @Test
    void updateAuthorizationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/authorizations/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOauthAuthorizationsApi, Object> request = api -> api.updateAuthorization(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/authorizations/3000000000");
    }

    @Test
    void deleteAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/authorizations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAuthorization(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/authorizations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/authorizations/3000000000");
    }

    @Test
    void deleteAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/authorizations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOauthAuthorizationsApi> request = api -> api.deleteAuthorization(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/authorizations/3000000000");
    }
}
