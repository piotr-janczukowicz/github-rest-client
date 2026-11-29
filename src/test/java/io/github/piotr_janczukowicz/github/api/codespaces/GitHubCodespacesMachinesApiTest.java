package io.github.piotr_janczukowicz.github.api.codespaces;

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
class GitHubCodespacesMachinesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespacesMachinesApi api() {
        return new GitHubCodespacesMachinesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesMachinesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesMachinesApi otherFlavor =
                new GitHubCodespacesMachinesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.repoMachinesForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesMachinesApi otherFlavor =
                new GitHubCodespacesMachinesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.repoMachinesForAuthenticatedUser("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespaceMachinesPage.class, "codespace-machines-page.json")));

        final GitHubCodespaceMachinesPage result = api().repoMachinesForAuthenticatedUser("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceMachinesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/machines");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().repoMachinesForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespaceMachinesPage.class, "codespace-machines-page.json")));

        api().repoMachinesForAuthenticatedUser(
                        "owner", "repo", CodespacesCatalogFixtures.repoMachinesForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("location", "WestUs2");
    }

    @Test
    void repoMachinesForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodespacesMachinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repoMachinesForAuthenticatedUser("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void repoMachinesForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesMachinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.repoMachinesForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesMachinesApi otherFlavor =
                new GitHubCodespacesMachinesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.codespaceMachinesForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesMachinesApi otherFlavor =
                new GitHubCodespacesMachinesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.codespaceMachinesForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCodespaceMachinesPage.class, "codespace-machines-page.json")));

        final GitHubCodespaceMachinesPage result = api().codespaceMachinesForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceMachinesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/codespaces/codespace_name/machines");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void codespaceMachinesForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().codespaceMachinesForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void codespaceMachinesForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespacesMachinesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.codespaceMachinesForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
