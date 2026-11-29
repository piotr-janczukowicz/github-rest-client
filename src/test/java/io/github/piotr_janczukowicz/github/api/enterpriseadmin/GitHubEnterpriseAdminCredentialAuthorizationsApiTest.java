package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminCredentialAuthorizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminCredentialAuthorizationsApi api() {
        return new GitHubEnterpriseAdminCredentialAuthorizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminCredentialAuthorizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void grantCredentialAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.grantCredentialAuthorizations(
                "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void grantCredentialAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.grantCredentialAuthorizations(
                "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void grantCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGrantCredentialAuthorizationsResponse.class,
                                "grant-credential-authorizations-response-classic-pat.json")));

        final GitHubGrantCredentialAuthorizationsResponse result = api().grantCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"credential_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void grantCredentialAuthorizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().grantCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void grantCredentialAuthorizations_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.grantCredentialAuthorizations("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void grantCredentialAuthorizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();
        final GitHubGrantCredentialAuthorizationsPayload payload =
                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsPayload();

        final Throwable thrown = catchThrowable(() -> api.grantCredentialAuthorizations(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeDelegatedCredentialAuthorizations("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeDelegatedCredentialAuthorizations("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeDelegatedCredentialAuthorizationsResponse.class,
                                "revoke-delegated-credential-authorizations-response.json")));

        final GitHubRevokeDelegatedCredentialAuthorizationsResponse result =
                api().revokeDelegatedCredentialAuthorizations("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/credential-authorizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeDelegatedCredentialAuthorizations("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeDelegatedCredentialAuthorizationsResponse.class,
                                "revoke-delegated-credential-authorizations-response.json")));

        api().revokeDelegatedCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeDelegatedCredentialAuthorizationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("integration_id", "3000000000");
    }

    @Test
    void revokeDelegatedCredentialAuthorizations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeDelegatedCredentialAuthorizations("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeDelegatedCredentialAuthorizations_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeDelegatedCredentialAuthorizations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations(
                "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations(
                "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeAllCredentialAuthorizationsResponse.class,
                                "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result = api().revokeAllCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations/revoke-all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"revoke_credentials\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeAllCredentialAuthorizations(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeAllCredentialAuthorizations("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeAllCredentialAuthorizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();
        final GitHubRevokeAllCredentialAuthorizationsPayload payload =
                EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsPayload();

        final Throwable thrown = catchThrowable(() -> api.revokeAllCredentialAuthorizations(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeAllCredentialAuthorizationsResponse.class,
                                "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result =
                api().revokeAllCredentialAuthorizations("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations/revoke-all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeAllCredentialAuthorizationsWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeAllCredentialAuthorizations("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeAllCredentialAuthorizationsWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeAllCredentialAuthorizations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialTypeForEnterpriseResponse.class,
                                "revoke-credential-type-for-enterprise-response.json")));

        final GitHubRevokeCredentialTypeForEnterpriseResponse result = api().revokeCredentialTypeForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterpriseResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations/revoke-credential-type");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"credential_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeCredentialTypeForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeCredentialTypeForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialTypeForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();
        final GitHubRevokeCredentialTypeForEnterprisePayload payload =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser(
                "enterprise",
                "username",
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser(
                "enterprise",
                "username",
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                                "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result = api().revokeCredentialAuthorizationsForUser(
                        "enterprise",
                        "username",
                        EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations/username/revoke");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"revoke_credentials\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeCredentialAuthorizationsForUser(
                        "enterprise",
                        "username",
                        EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.revokeCredentialAuthorizationsForUser("enterprise", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialAuthorizationsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();
        final GitHubRevokeCredentialAuthorizationsForUserPayload payload =
                EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserPayload();

        final Throwable thrown =
                catchThrowable(() -> api.revokeCredentialAuthorizationsForUser(value, "username", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser("enterprise", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser("enterprise", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                                "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result =
                api().revokeCredentialAuthorizationsForUser("enterprise", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/credential-authorizations/username/revoke");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().revokeCredentialAuthorizationsForUser("enterprise", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialAuthorizationsForUserWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialAuthorizationsForUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialTypeForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForUser(
                "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialTypeForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi otherFlavor =
                new GitHubEnterpriseAdminCredentialAuthorizationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForUser(
                "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialTypeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialTypeForUserResponse.class,
                                "revoke-credential-type-for-user-response.json")));

        final GitHubRevokeCredentialTypeForUserResponse result = api().revokeCredentialTypeForUser(
                        "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "POST /enterprises/enterprise/credential-authorizations/username/revoke-credential-type");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"credential_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeCredentialTypeForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeCredentialTypeForUser(
                        "enterprise", "username", EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeCredentialTypeForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForUser("enterprise", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialTypeForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminCredentialAuthorizationsApi api = api();
        final GitHubRevokeCredentialTypeForUserPayload payload =
                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForUser(value, "username", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
