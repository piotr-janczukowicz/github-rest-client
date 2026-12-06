package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubCodespacesOrganizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespacesOrganizationsApi api() {
        return new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespacesOrganizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listInOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listInOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listInOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listInOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listInOrganization_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listInOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/codespaces");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInOrganization_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listInOrganization("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/codespaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInOrganization_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInOrganization_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listInOrganization("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listInOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCodespacesAccess_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCodespacesAccess_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCodespacesAccess_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/codespaces/access");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"visibility\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCodespacesAccess_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().setCodespacesAccess("org", CodespacesCatalogFixtures.setCodespacesAccessPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCodespacesAccess_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCodespacesAccess("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCodespacesAccess_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();
        final GitHubSetCodespacesAccessPayload payload = CodespacesCatalogFixtures.setCodespacesAccessPayload();

        final Throwable thrown = catchThrowable(() -> api.setCodespacesAccess(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCodespacesAccessUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCodespacesAccessUsers(
                "org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCodespacesAccessUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCodespacesAccessUsers(
                "org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCodespacesAccessUsers_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setCodespacesAccessUsers("org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/codespaces/access/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCodespacesAccessUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().setCodespacesAccessUsers("org", CodespacesCatalogFixtures.setCodespacesAccessUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCodespacesAccessUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCodespacesAccessUsers("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCodespacesAccessUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();
        final GitHubSetCodespacesAccessUsersPayload payload =
                CodespacesCatalogFixtures.setCodespacesAccessUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.setCodespacesAccessUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCodespacesAccessUsers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCodespacesAccessUsers(
                "org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCodespacesAccessUsers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCodespacesAccessUsers(
                "org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCodespacesAccessUsers_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCodespacesAccessUsers("org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/codespaces/access/selected_users");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_usernames\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void deleteCodespacesAccessUsers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCodespacesAccessUsers(
                        "org", CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void deleteCodespacesAccessUsers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCodespacesAccessUsers("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCodespacesAccessUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();
        final GitHubDeleteCodespacesAccessUsersPayload payload =
                CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload();

        final Throwable thrown = catchThrowable(() -> api.deleteCodespacesAccessUsers(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCodespacesForUserInOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCodespacesForUserInOrg("org", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCodespacesForUserInOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCodespacesForUserInOrg("org", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCodespacesForUserInOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().getCodespacesForUserInOrg("org", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/members/username/codespaces");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getCodespacesForUserInOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page =
                api().getCodespacesForUserInOrg("org", "username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/members/username/codespaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getCodespacesForUserInOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCodespacesForUserInOrg("org", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCodespacesForUserInOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getCodespacesForUserInOrg("org", "username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCodespacesForUserInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCodespacesForUserInOrg(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteFromOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteFromOrganization("org", "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteFromOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteFromOrganization("org", "username", "codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteFromOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteFromOrganization("org", "username", "codespace_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/members/username/codespaces/codespace_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteFromOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteFromOrganization("org", "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteFromOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteFromOrganization(value, "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopInOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.stopInOrganization("org", "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void stopInOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespacesOrganizationsApi otherFlavor =
                new GitHubCodespacesOrganizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.stopInOrganization("org", "username", "codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void stopInOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().stopInOrganization("org", "username", "codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/members/username/codespaces/codespace_name/stop");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void stopInOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopInOrganization("org", "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void stopInOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespacesOrganizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.stopInOrganization(value, "username", "codespace_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
