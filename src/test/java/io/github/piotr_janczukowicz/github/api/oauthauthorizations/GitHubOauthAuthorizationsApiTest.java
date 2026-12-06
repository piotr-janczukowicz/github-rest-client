package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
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
class GitHubOauthAuthorizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOauthAuthorizationsApi api() {
        return new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOauthAuthorizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listGrants_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listGrants);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listGrants_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listGrants);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listGrants_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]"));

        final GitHubPage<GitHubApplicationGrant> page = api().listGrants();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OauthAuthorizationsCatalogFixtures.applicationGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /applications/grants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGrants_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]"));

        final GitHubPage<GitHubApplicationGrant> page =
                api().listGrants(OauthAuthorizationsCatalogFixtures.listGrantsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OauthAuthorizationsCatalogFixtures.applicationGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /applications/grants");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("client_id", "client_id");
        });
    }

    @Test
    void listGrants_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]"));

        final GitHubPage<GitHubApplicationGrant> page = api().listGrants(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OauthAuthorizationsCatalogFixtures.applicationGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /applications/grants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGrants_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json") + "]"));

        final GitHubPage<GitHubApplicationGrant> page =
                api().listGrants(OauthAuthorizationsCatalogFixtures.listGrantsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OauthAuthorizationsCatalogFixtures.applicationGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /applications/grants");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("client_id", "client_id");
        });
    }

    @Test
    void listGrants_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGrants((GitHubListGrantsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGrants_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGrants((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGrants_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listGrants(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGrant_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGrant(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getGrant_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getGrant(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getGrant_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubApplicationGrant.class, "application-grant.json")));

        final Optional<GitHubApplicationGrant> result = api().getGrant(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OauthAuthorizationsCatalogFixtures.applicationGrant());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /applications/grants/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGrant_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubApplicationGrant> result = api().getGrant(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteGrant_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteGrant(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteGrant_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteGrant(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteGrant_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteGrant(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /applications/grants/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteGrant_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteGrant(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listAuthorizations);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::listAuthorizations);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAuthorizations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final GitHubPage<GitHubAuthorization> page = api().listAuthorizations();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /authorizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAuthorizations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final GitHubPage<GitHubAuthorization> page =
                api().listAuthorizations(OauthAuthorizationsCatalogFixtures.listAuthorizationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /authorizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("client_id", "client_id");
        });
    }

    @Test
    void listAuthorizations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final GitHubPage<GitHubAuthorization> page = api().listAuthorizations(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /authorizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAuthorizations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuthorization.class, "authorization.json") + "]"));

        final GitHubPage<GitHubAuthorization> page = api().listAuthorizations(
                        OauthAuthorizationsCatalogFixtures.listAuthorizationsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /authorizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("client_id", "client_id");
        });
    }

    @Test
    void listAuthorizations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAuthorizations((GitHubListAuthorizationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAuthorizations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAuthorizations((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAuthorizations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAuthorizations(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAuthorization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createAuthorization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result =
                api().createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /authorizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"scopes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createAuthorization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createAuthorization(OauthAuthorizationsCatalogFixtures.createAuthorizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createAuthorization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createAuthorization(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createAuthorizationWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::createAuthorization);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createAuthorizationWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(otherFlavor::createAuthorization);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createAuthorizationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().createAuthorization();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /authorizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createAuthorizationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createAuthorization());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrCreateAuthorizationForApp(
                "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrCreateAuthorizationForApp(
                "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().getOrCreateAuthorizationForApp(
                        "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /authorizations/clients/client_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"client_secret\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrCreateAuthorizationForApp(
                        "client_id", OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOrCreateAuthorizationForApp_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrCreateAuthorizationForApp("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrCreateAuthorizationForApp_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOauthAuthorizationsApi api = api();
        final GitHubGetOrCreateAuthorizationForAppPayload payload =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppPayload();

        final Throwable thrown = catchThrowable(() -> api.getOrCreateAuthorizationForApp(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrCreateAuthorizationForAppAndFingerprint(
                "client_id",
                "fingerprint",
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrCreateAuthorizationForAppAndFingerprint(
                "client_id",
                "fingerprint",
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().getOrCreateAuthorizationForAppAndFingerprint(
                        "client_id",
                        "fingerprint",
                        OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /authorizations/clients/client_id/fingerprint");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"client_secret\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrCreateAuthorizationForAppAndFingerprint(
                        "client_id",
                        "fingerprint",
                        OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getOrCreateAuthorizationForAppAndFingerprint_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getOrCreateAuthorizationForAppAndFingerprint("client_id", "fingerprint", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrCreateAuthorizationForAppAndFingerprint_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOauthAuthorizationsApi api = api();
        final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload payload =
                OauthAuthorizationsCatalogFixtures.getOrCreateAuthorizationForAppAndFingerprintPayload();

        final Throwable thrown =
                catchThrowable(() -> api.getOrCreateAuthorizationForAppAndFingerprint(value, "fingerprint", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAuthorization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAuthorization(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAuthorization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAuthorization(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final Optional<GitHubAuthorization> result = api().getAuthorization(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /authorizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAuthorization_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubAuthorization> result = api().getAuthorization(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void updateAuthorization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAuthorization(
                3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAuthorization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAuthorization(
                3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAuthorization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().updateAuthorization(
                        3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /authorizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"scopes\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAuthorization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAuthorization(
                        3_000_000_000L, OauthAuthorizationsCatalogFixtures.updateAuthorizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAuthorization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOauthAuthorizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAuthorization(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAuthorizationWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAuthorization(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateAuthorizationWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateAuthorization(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateAuthorizationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().updateAuthorization(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /authorizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateAuthorizationWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAuthorization(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteAuthorization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteAuthorization(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteAuthorization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOauthAuthorizationsApi otherFlavor =
                new GitHubOauthAuthorizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteAuthorization(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAuthorization(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /authorizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAuthorization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteAuthorization(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }
}
