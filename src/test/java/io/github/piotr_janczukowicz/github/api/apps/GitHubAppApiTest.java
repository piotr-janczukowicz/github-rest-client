package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubAppApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAppApi api() {
        return new GitHubAppApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAppApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIntegration.class, "integration.json")));

        final GitHubIntegration result = api().getAuthenticated();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAuthenticated_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getAuthenticated());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getAuthenticated_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIntegration.class, "integration.json")));

        api().getAuthenticated(AppsCatalogFixtures.getAuthenticatedFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void getAuthenticated_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAuthenticated(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createFromManifest_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateFromManifestResponse.class, "create-from-manifest-response.json")));

        final GitHubCreateFromManifestResponse result = api().createFromManifest("code");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AppsCatalogFixtures.createFromManifestResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /app-manifests/code/conversions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createFromManifest_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createFromManifest("code"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createFromManifest_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createFromManifest(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("code");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallationRequestsForAuthenticatedApp_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubIntegrationInstallationRequest.class,
                                        "integration-installation-request.json")
                                + "]"));

        final GitHubPage<GitHubIntegrationInstallationRequest> page =
                api().listInstallationRequestsForAuthenticatedApp();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.integrationInstallationRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installation-requests");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInstallationRequestsForAuthenticatedApp_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubIntegrationInstallationRequest.class,
                                        "integration-installation-request.json")
                                + "]"));

        final GitHubPage<GitHubIntegrationInstallationRequest> page =
                api().listInstallationRequestsForAuthenticatedApp(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.integrationInstallationRequest());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installation-requests");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInstallationRequestsForAuthenticatedApp_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInstallationRequestsForAuthenticatedApp(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallationRequestsForAuthenticatedApp_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubAppApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listInstallationRequestsForAuthenticatedApp(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]"));

        final GitHubPage<GitHubInstallation> page = api().listInstallations();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInstallations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]"));

        final GitHubPage<GitHubInstallation> page =
                api().listInstallations(AppsCatalogFixtures.listInstallationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listInstallations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]"));

        final GitHubPage<GitHubInstallation> page = api().listInstallations(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInstallations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubInstallation.class, "installation.json") + "]"));

        final GitHubPage<GitHubInstallation> page =
                api().listInstallations(AppsCatalogFixtures.listInstallationsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listInstallations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInstallations((GitHubListInstallationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInstallations((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInstallations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listInstallations(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final Optional<GitHubInstallation> result = api().getInstallation(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /app/installations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getInstallation_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubInstallation> result = api().getInstallation(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteInstallation(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /app/installations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteInstallation(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createInstallationAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        final GitHubInstallationToken result = api().createInstallationAccessToken(
                        3_000_000_000L, AppsCatalogFixtures.createInstallationAccessTokenPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AppsCatalogFixtures.installationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /app/installations/3000000000/access_tokens");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createInstallationAccessToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createInstallationAccessToken(
                        3_000_000_000L, AppsCatalogFixtures.createInstallationAccessTokenPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createInstallationAccessToken_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        api().createInstallationAccessToken(
                        3_000_000_000L,
                        AppsCatalogFixtures.createInstallationAccessTokenPayload(),
                        AppsCatalogFixtures.createInstallationAccessTokenFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void createInstallationAccessToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.createInstallationAccessToken(3_000_000_000L, (GitHubCreateInstallationAccessTokenPayload) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createInstallationAccessToken_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();
        final GitHubCreateInstallationAccessTokenPayload payload =
                AppsCatalogFixtures.createInstallationAccessTokenPayload();

        final Throwable thrown = catchThrowable(() -> api.createInstallationAccessToken(3_000_000_000L, payload, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        final GitHubInstallationToken result = api().createInstallationAccessToken(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AppsCatalogFixtures.installationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /app/installations/3000000000/access_tokens");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createInstallationAccessToken(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubInstallationToken.class, "installation-token.json")));

        api().createInstallationAccessToken(3_000_000_000L, AppsCatalogFixtures.createInstallationAccessTokenFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void createInstallationAccessTokenWithoutBody_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.createInstallationAccessToken(3_000_000_000L, (GitHubCreateInstallationAccessTokenFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void suspendInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().suspendInstallation(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /app/installations/3000000000/suspended");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void suspendInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().suspendInstallation(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void unsuspendInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unsuspendInstallation(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /app/installations/3000000000/suspended");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unsuspendInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unsuspendInstallation(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void scopeToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().scopeToken("client_id", AppsCatalogFixtures.scopeTokenPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /applications/client_id/token/scoped");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void scopeToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().scopeToken("client_id", AppsCatalogFixtures.scopeTokenPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void scopeToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.scopeToken("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void scopeToken_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();
        final GitHubScopeTokenPayload payload = AppsCatalogFixtures.scopeTokenPayload();

        final Throwable thrown = catchThrowable(() -> api.scopeToken(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getBySlug_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubIntegration.class, "integration.json")));

        final Optional<GitHubIntegration> result = api().getBySlug("app_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.integration());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /apps/app_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getBySlug_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubIntegration> result = api().getBySlug("app_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getBySlug_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getBySlug(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("appSlug");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = api().getOrgInstallation("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/installation");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrgInstallation("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOrgInstallation_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        api().getOrgInstallation("org", AppsCatalogFixtures.getOrgInstallationFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void getOrgInstallation_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgInstallation("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgInstallation(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = api().getRepoInstallation("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/installation");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRepoInstallation("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getRepoInstallation_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        api().getRepoInstallation("owner", "repo", AppsCatalogFixtures.getRepoInstallationFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void getRepoInstallation_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoInstallation("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoInstallation(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUserInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final Optional<GitHubInstallation> result = api().getUserInstallation("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/installation");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUserInstallation_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubInstallation> result = api().getUserInstallation("username");

        assertThat(result).isEmpty();
    }

    @Test
    void getUserInstallation_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        api().getUserInstallation("username", AppsCatalogFixtures.getUserInstallationFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("client_id", "client_id");
    }

    @Test
    void getUserInstallation_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserInstallation("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUserInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUserInstallation(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppApi otherFlavor = new GitHubAppApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseInstallation("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppApi otherFlavor = new GitHubAppApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseInstallation("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = api().getEnterpriseInstallation("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /enterprises/enterprise/installation");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseInstallation("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseInstallation(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
