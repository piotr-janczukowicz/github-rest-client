package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubUsersGpgKeysApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubUsersGpgKeysApi api() {
        return new GitHubUsersGpgKeysApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUsersGpgKeysApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listGpgKeysForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final GitHubPage<GitHubGpgKey> page = api().listGpgKeysForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGpgKeysForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final GitHubPage<GitHubGpgKey> page = api().listGpgKeysForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGpgKeysForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUsersGpgKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeysForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGpgKeysForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUsersGpgKeysApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeysForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createGpgKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGpgKey.class, "gpg-key.json")));

        final GitHubGpgKey result = api().createGpgKeyForAuthenticatedUser(UsersCatalogFixtures.createGpgKeyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /user/gpg_keys");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createGpgKeyForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createGpgKeyForAuthenticatedUser(UsersCatalogFixtures.createGpgKeyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createGpgKeyForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUsersGpgKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createGpgKeyForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getGpgKeyForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGpgKey.class, "gpg-key.json")));

        final Optional<GitHubGpgKey> result = api().getGpgKeyForAuthenticatedUser(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/gpg_keys/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getGpgKeyForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGpgKey> result = api().getGpgKeyForAuthenticatedUser(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void deleteGpgKeyForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteGpgKeyForAuthenticatedUser(3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/gpg_keys/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteGpgKeyForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteGpgKeyForAuthenticatedUser(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void listGpgKeysForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final GitHubPage<GitHubGpgKey> page = api().listGpgKeysForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listGpgKeysForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubGpgKey.class, "gpg-key.json") + "]"));

        final GitHubPage<GitHubGpgKey> page = api().listGpgKeysForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(UsersCatalogFixtures.gpgKey());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gpg_keys");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listGpgKeysForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUsersGpgKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeysForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listGpgKeysForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUsersGpgKeysApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeysForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listGpgKeysForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersGpgKeysApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listGpgKeysForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
