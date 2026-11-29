package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminUsersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminUsersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminUsersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminUsersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminUsersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPublicKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/admin/keys",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubPublicKeyFull.class, "public-key-full.json") + "]")
                        .header("Link", "<" + base + "/admin/keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPublicKeyFull.class, "public-key-full.json") + "]"));

        final List<GitHubPublicKeyFull> items = call(api -> api.listPublicKeys().all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.publicKeyFull(), EnterpriseAdminCatalogFixtures.publicKeyFull());
        HTTP.verifyRequested(GET, "/admin/keys", 2);
    }

    @Test
    void deletePublicKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/keys/key_ids", GitHubApiStubSupport.noContent());

        run(api -> api.deletePublicKey("key_ids"));

        HTTP.verifyRequested(DELETE, "/admin/keys/key_ids");
        HTTP.verifyAbsentBody(DELETE, "/admin/keys/key_ids");
    }

    @Test
    void deletePublicKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/keys/key_ids", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.deletePublicKey("key_ids");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/keys/key_ids");
    }

    @Test
    void listPersonalAccessTokens_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/admin/tokens",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]")
                        .header("Link", "<" + base + "/admin/tokens?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final List<GitHubAuthorization> items =
                call(api -> api.listPersonalAccessTokens().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.authorization(), CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(GET, "/admin/tokens", 2);
    }

    @Test
    void deletePersonalAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/tokens/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deletePersonalAccessToken(3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/admin/tokens/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/admin/tokens/3000000000");
    }

    @Test
    void deletePersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/tokens/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.deletePersonalAccessToken(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/tokens/3000000000");
    }

    @Test
    void createUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/users",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubSimpleUser.class, "simple-user.json")));

        final GitHubSimpleUser result = call(api -> api.createUser(EnterpriseAdminCatalogFixtures.createUserPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(POST, "/admin/users");
        HTTP.verifyBody(
                POST, "/admin/users", GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createUserPayload()));
        HTTP.verifyHeader(POST, "/admin/users", "Content-Type", "application/json");
    }

    @Test
    void createUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/users", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminUsersApi, Object> request =
                api -> api.createUser(EnterpriseAdminCatalogFixtures.createUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/users");
    }

    @Test
    void updateUsernameForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/users/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateUsernameForUserResponse.class, "update-username-for-user-response.json")));

        final GitHubUpdateUsernameForUserResponse result = call(api ->
                api.updateUsernameForUser("username", EnterpriseAdminCatalogFixtures.updateUsernameForUserPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateUsernameForUserResponse());
        HTTP.verifyRequested(PATCH, "/admin/users/username");
        HTTP.verifyBody(
                PATCH,
                "/admin/users/username",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateUsernameForUserPayload()));
        HTTP.verifyHeader(PATCH, "/admin/users/username", "Content-Type", "application/json");
    }

    @Test
    void updateUsernameForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/users/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminUsersApi, Object> request = api ->
                api.updateUsernameForUser("username", EnterpriseAdminCatalogFixtures.updateUsernameForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/users/username");
    }

    @Test
    void deleteUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/users/username", GitHubApiStubSupport.noContent());

        run(api -> api.deleteUser("username"));

        HTTP.verifyRequested(DELETE, "/admin/users/username");
        HTTP.verifyAbsentBody(DELETE, "/admin/users/username");
    }

    @Test
    void deleteUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/users/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.deleteUser("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/users/username");
    }

    @Test
    void createImpersonationOAuthToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/users/username/authorizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = call(api -> api.createImpersonationOAuthToken(
                "username", EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
        HTTP.verifyRequested(POST, "/admin/users/username/authorizations");
        HTTP.verifyBody(
                POST,
                "/admin/users/username/authorizations",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload()));
        HTTP.verifyHeader(POST, "/admin/users/username/authorizations", "Content-Type", "application/json");
    }

    @Test
    void createImpersonationOAuthToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/users/username/authorizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminUsersApi, Object> request = api -> api.createImpersonationOAuthToken(
                "username", EnterpriseAdminCatalogFixtures.createImpersonationOAuthTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/users/username/authorizations");
    }

    @Test
    void deleteImpersonationOAuthToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/admin/users/username/authorizations", GitHubApiStubSupport.noContent());

        run(api -> api.deleteImpersonationOAuthToken("username"));

        HTTP.verifyRequested(DELETE, "/admin/users/username/authorizations");
        HTTP.verifyAbsentBody(DELETE, "/admin/users/username/authorizations");
    }

    @Test
    void deleteImpersonationOAuthToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/admin/users/username/authorizations", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.deleteImpersonationOAuthToken("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/admin/users/username/authorizations");
    }

    @Test
    void promoteUserToBeSiteAdministrator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/users/username/site_admin", GitHubApiStubSupport.noContent());

        run(api -> api.promoteUserToBeSiteAdministrator("username"));

        HTTP.verifyRequested(PUT, "/users/username/site_admin");
        HTTP.verifyAbsentBody(PUT, "/users/username/site_admin");
    }

    @Test
    void promoteUserToBeSiteAdministrator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/users/username/site_admin", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request =
                api -> api.promoteUserToBeSiteAdministrator("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/site_admin");
    }

    @Test
    void demoteSiteAdministrator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/site_admin", GitHubApiStubSupport.noContent());

        run(api -> api.demoteSiteAdministrator("username"));

        HTTP.verifyRequested(DELETE, "/users/username/site_admin");
        HTTP.verifyAbsentBody(DELETE, "/users/username/site_admin");
    }

    @Test
    void demoteSiteAdministrator_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/site_admin", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.demoteSiteAdministrator("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/site_admin");
    }

    @Test
    void suspendUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/users/username/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.suspendUser("username", EnterpriseAdminCatalogFixtures.suspendUserPayload()));

        HTTP.verifyRequested(PUT, "/users/username/suspended");
        HTTP.verifyBody(
                PUT,
                "/users/username/suspended",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.suspendUserPayload()));
        HTTP.verifyHeader(PUT, "/users/username/suspended", "Content-Type", "application/json");
    }

    @Test
    void suspendUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/users/username/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request =
                api -> api.suspendUser("username", EnterpriseAdminCatalogFixtures.suspendUserPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/suspended");
    }

    @Test
    void suspendUserWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/users/username/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.suspendUser("username"));

        HTTP.verifyRequested(PUT, "/users/username/suspended");
        HTTP.verifyAbsentBody(PUT, "/users/username/suspended");
    }

    @Test
    void suspendUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/users/username/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.suspendUser("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/users/username/suspended");
    }

    @Test
    void unsuspendUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.unsuspendUser("username", EnterpriseAdminCatalogFixtures.unsuspendUserPayload()));

        HTTP.verifyRequested(DELETE, "/users/username/suspended");
        HTTP.verifyBody(
                DELETE,
                "/users/username/suspended",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.unsuspendUserPayload()));
        HTTP.verifyHeader(DELETE, "/users/username/suspended", "Content-Type", "application/json");
    }

    @Test
    void unsuspendUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request =
                api -> api.unsuspendUser("username", EnterpriseAdminCatalogFixtures.unsuspendUserPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/suspended");
    }

    @Test
    void unsuspendUserWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/users/username/suspended", GitHubApiStubSupport.noContent());

        run(api -> api.unsuspendUser("username"));

        HTTP.verifyRequested(DELETE, "/users/username/suspended");
        HTTP.verifyAbsentBody(DELETE, "/users/username/suspended");
    }

    @Test
    void unsuspendUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/users/username/suspended", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminUsersApi> request = api -> api.unsuspendUser("username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/users/username/suspended");
    }
}
