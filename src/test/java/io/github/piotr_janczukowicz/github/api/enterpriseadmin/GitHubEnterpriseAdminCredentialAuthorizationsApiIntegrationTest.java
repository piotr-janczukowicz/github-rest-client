package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminCredentialAuthorizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminCredentialAuthorizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void grantCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGrantCredentialAuthorizationsResponse.class,
                        "grant-credential-authorizations-response-classic-pat.json")));

        final GitHubGrantCredentialAuthorizationsResponse result = call(api -> api.grantCredentialAuthorizations(
                "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credential-authorizations",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/credential-authorizations", "Content-Type", "application/json");
    }

    @Test
    void grantCredentialAuthorizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/credential-authorizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.grantCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations");
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/credential-authorizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeDelegatedCredentialAuthorizationsResponse.class,
                        "revoke-delegated-credential-authorizations-response.json")));

        final GitHubRevokeDelegatedCredentialAuthorizationsResponse result =
                call(api -> api.revokeDelegatedCredentialAuthorizations("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsResponse());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/credential-authorizations");
        HTTP.verifyNoQueryParam(DELETE, "/enterprises/enterprise/credential-authorizations", "integration_id");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/credential-authorizations");
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/credential-authorizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeDelegatedCredentialAuthorizations("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/credential-authorizations");
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-all",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeAllCredentialAuthorizationsResponse.class,
                        "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result =
                call(api -> api.revokeAllCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-all");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-all",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-all",
                "Content-Type",
                "application/json");
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/enterprises/enterprise/credential-authorizations/revoke-all", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeAllCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-all");
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-all",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeAllCredentialAuthorizationsResponse.class,
                        "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result =
                call(api -> api.revokeAllCredentialAuthorizations("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-all");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/credential-authorizations/revoke-all");
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/enterprises/enterprise/credential-authorizations/revoke-all", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeAllCredentialAuthorizations("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-all");
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-credential-type",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialTypeForEnterpriseResponse.class,
                        "revoke-credential-type-for-enterprise-response.json")));

        final GitHubRevokeCredentialTypeForEnterpriseResponse result =
                call(api -> api.revokeCredentialTypeForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterpriseResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-credential-type");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-credential-type",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-credential-type",
                "Content-Type",
                "application/json");
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/revoke-credential-type",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeCredentialTypeForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/revoke-credential-type");
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                        "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result =
                call(api -> api.revokeCredentialAuthorizationsForUser(
                        "enterprise",
                        "username",
                        EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                "Content-Type",
                "application/json");
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeCredentialAuthorizationsForUser(
                        "enterprise",
                        "username",
                        EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke");
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                        "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result =
                call(api -> api.revokeCredentialAuthorizationsForUser("enterprise", "username"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/credential-authorizations/username/revoke");
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeCredentialAuthorizationsForUser("enterprise", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke");
    }

    @Test
    void revokeCredentialTypeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialTypeForUserResponse.class,
                        "revoke-credential-type-for-user-response.json")));

        final GitHubRevokeCredentialTypeForUserResponse result = call(api -> api.revokeCredentialTypeForUser(
                "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserResponse());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type",
                "Content-Type",
                "application/json");
    }

    @Test
    void revokeCredentialTypeForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCredentialAuthorizationsApi, Object> request =
                api -> api.revokeCredentialTypeForUser(
                        "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credential-authorizations/username/revoke-credential-type");
    }
}
