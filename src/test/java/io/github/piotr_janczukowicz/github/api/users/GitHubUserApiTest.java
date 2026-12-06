package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubSinceRequest;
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
class GitHubUserApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubUserApi api() {
        return new GitHubUserApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUserApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUserView.class, "user.json")));

        final GitHubUserView result = api().getAuthenticated();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(UsersCatalogFixtures.user());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user");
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
    void updateAuthenticated_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubAuthenticatedUser.class, "authenticated-user.json")));

        final GitHubAuthenticatedUser result =
                api().updateAuthenticated(UsersCatalogFixtures.updateAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(UsersCatalogFixtures.authenticatedUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /user");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateAuthenticated_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().updateAuthenticated(UsersCatalogFixtures.updateAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateAuthenticated_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateAuthenticated(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateAuthenticatedWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubAuthenticatedUser.class, "authenticated-user.json")));

        final GitHubAuthenticatedUser result = api().updateAuthenticated();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(UsersCatalogFixtures.authenticatedUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /user");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateAuthenticatedWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateAuthenticated());

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void getById_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUserView.class, "user.json")));

        final Optional<GitHubUserView> result = api().getById(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UsersCatalogFixtures.user());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getById_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubUserView> result = api().getById(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().list();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().list(GitHubSinceRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUserApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getByUsername_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUserView.class, "user.json")));

        final Optional<GitHubUserView> result = api().getByUsername("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UsersCatalogFixtures.user());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getByUsername_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubUserView> result = api().getByUsername("username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getByUsername_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getByUsername(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getContextForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUserContext.class, "user-context.json")));

        final Optional<GitHubUserContext> result = api().getContextForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(UsersCatalogFixtures.userContext());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/hovercard");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getContextForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubUserContext> result = api().getContextForUser("username");

        assertThat(result).isEmpty();
    }

    @Test
    void getContextForUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubUserContext.class, "user-context.json")));

        api().getContextForUser("username", UsersCatalogFixtures.getUserContextFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("subject_type", "organization");
    }

    @Test
    void getContextForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContextForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getContextForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUserApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContextForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
