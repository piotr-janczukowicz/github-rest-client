package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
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
class GitHubAppsOauthApplicationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAppsOauthApplicationsApi api() {
        return new GitHubAppsOauthApplicationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAppsOauthApplicationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void deleteAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAuthorization("client_id", AppsCatalogFixtures.deleteAuthorizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /applications/client_id/grant");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteAuthorization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteAuthorization("client_id", AppsCatalogFixtures.deleteAuthorizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteAuthorization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAuthorization("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAuthorization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();
        final GitHubDeleteAuthorizationPayload payload = AppsCatalogFixtures.deleteAuthorizationPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteAuthorization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().checkToken("client_id", AppsCatalogFixtures.checkTokenPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /applications/client_id/token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void checkToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().checkToken("client_id", AppsCatalogFixtures.checkTokenPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void checkToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkToken("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkToken_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();
        final GitHubCheckTokenPayload payload = AppsCatalogFixtures.checkTokenPayload();

        final Throwable thrown = catchThrowable(() -> api.checkToken(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void resetToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubAuthorization.class, "authorization.json")));

        final GitHubAuthorization result = api().resetToken("client_id", AppsCatalogFixtures.resetTokenPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.authorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /applications/client_id/token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void resetToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().resetToken("client_id", AppsCatalogFixtures.resetTokenPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void resetToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.resetToken("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void resetToken_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();
        final GitHubResetTokenPayload payload = AppsCatalogFixtures.resetTokenPayload();

        final Throwable thrown = catchThrowable(() -> api.resetToken(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteToken("client_id", AppsCatalogFixtures.deleteTokenPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /applications/client_id/token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"access_token\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteToken_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteToken("client_id", AppsCatalogFixtures.deleteTokenPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteToken_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteToken("client_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteToken_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAppsOauthApplicationsApi api = api();
        final GitHubDeleteTokenPayload payload = AppsCatalogFixtures.deleteTokenPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteToken(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("clientId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
