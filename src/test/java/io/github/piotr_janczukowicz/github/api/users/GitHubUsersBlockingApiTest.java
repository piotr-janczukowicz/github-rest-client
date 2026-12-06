package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubUsersBlockingApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubUsersBlockingApi api() {
        return new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubUsersBlockingApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listBlockedByAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listBlockedByAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().listBlockedByAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/blocks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final GitHubPage<GitHubSimpleUser> page = api().listBlockedByAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.simpleUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/blocks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubUsersBlockingApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listBlockedByAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listBlockedByAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubUsersBlockingApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listBlockedByAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkBlocked_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkBlocked("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void checkBlocked_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkBlocked("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void checkBlocked_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkBlocked("username");

        assertThat(exists).isTrue();
    }

    @Test
    void checkBlocked_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkBlocked("username");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkBlocked_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersBlockingApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkBlocked(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void block_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.block("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void block_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.block("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void block_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().block("username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /user/blocks/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void block_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().block("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void block_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersBlockingApi api = api();

        final Throwable thrown = catchThrowable(() -> api.block(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unblock_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.unblock("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void unblock_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubUsersBlockingApi otherFlavor =
                new GitHubUsersBlockingApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.unblock("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void unblock_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unblock("username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/blocks/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unblock_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unblock("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unblock_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubUsersBlockingApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unblock(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
