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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCodespaceApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodespaceApi api() {
        return new GitHubCodespaceApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodespaceApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listInRepositoryForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listInRepositoryForAuthenticatedUser("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listInRepositoryForAuthenticatedUser("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codespaces");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page =
                api().listInRepositoryForAuthenticatedUser("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codespaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInRepositoryForAuthenticatedUser("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listInRepositoryForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listInRepositoryForAuthenticatedUser("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listInRepositoryForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listInRepositoryForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createWithRepoForAuthenticatedUser(
                "owner", "repo", CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createWithRepoForAuthenticatedUser(
                "owner", "repo", CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().createWithRepoForAuthenticatedUser(
                        "owner",
                        "repo",
                        CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/codespaces");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ref\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWithRepoForAuthenticatedUser(
                        "owner",
                        "repo",
                        CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createWithRepoForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWithRepoForAuthenticatedUser("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWithRepoForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.createCodespaceWithRepoForAuthenticatedUserPayload();

        final Throwable thrown = catchThrowable(() -> api.createWithRepoForAuthenticatedUser(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubDevcontainersPage.class, "devcontainers-page.json")));

        final GitHubPage<GitHubDevcontainer> page =
                api().listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.devcontainersPage().devcontainers());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/devcontainers");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubDevcontainersPage.class, "devcontainers-page.json")));

        final GitHubPage<GitHubDevcontainer> page =
                api().listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.devcontainersPage().devcontainers());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/devcontainers");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listDevcontainersInRepositoryForAuthenticatedUser("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDevcontainersInRepositoryForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDevcontainersInRepositoryForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.preFlightWithRepoForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.preFlightWithRepoForAuthenticatedUser("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPreFlightWithRepoForAuthenticatedUserResponse.class,
                                "pre-flight-with-repo-for-authenticated-user-response.json")));

        final GitHubPreFlightWithRepoForAuthenticatedUserResponse result =
                api().preFlightWithRepoForAuthenticatedUser("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/codespaces/new");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().preFlightWithRepoForAuthenticatedUser("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPreFlightWithRepoForAuthenticatedUserResponse.class,
                                "pre-flight-with-repo-for-authenticated-user-response.json")));

        api().preFlightWithRepoForAuthenticatedUser(
                        "owner", "repo", CodespacesCatalogFixtures.preFlightWithRepoForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "main");
    }

    @Test
    void preFlightWithRepoForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.preFlightWithRepoForAuthenticatedUser("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void preFlightWithRepoForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.preFlightWithRepoForAuthenticatedUser(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkPermissionsForDevcontainer_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkPermissionsForDevcontainer(
                "owner",
                "repo",
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json")));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void checkPermissionsForDevcontainer_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.checkPermissionsForDevcontainer(
                "owner",
                "repo",
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json")));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void checkPermissionsForDevcontainer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespacesPermissionsCheckForDevcontainer.class,
                                "codespaces-permissions-check-for-devcontainer.json")));

        final GitHubCodespacesPermissionsCheckForDevcontainer result = api().checkPermissionsForDevcontainer(
                        "owner",
                        "repo",
                        GitHubCheckPermissionsForDevcontainerFilter.of(
                                "master", ".devcontainer/example/devcontainer.json"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespacesPermissionsCheckForDevcontainer());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/codespaces/permissions_check");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
            softly.assertThat(request.uri()).hasParameter("ref", "master");
        });
    }

    @Test
    void checkPermissionsForDevcontainer_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().checkPermissionsForDevcontainer(
                        "owner",
                        "repo",
                        GitHubCheckPermissionsForDevcontainerFilter.of(
                                "master", ".devcontainer/example/devcontainer.json")));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void checkPermissionsForDevcontainer_shouldSendTheFilter_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespacesPermissionsCheckForDevcontainer.class,
                                "codespaces-permissions-check-for-devcontainer.json")));

        api().checkPermissionsForDevcontainer(
                        "owner", "repo", CodespacesCatalogFixtures.checkPermissionsForDevcontainerFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("ref", "master");
    }

    @Test
    void checkPermissionsForDevcontainer_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkPermissionsForDevcontainer("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkPermissionsForDevcontainer_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubCheckPermissionsForDevcontainerFilter filter =
                GitHubCheckPermissionsForDevcontainerFilter.of("master", ".devcontainer/example/devcontainer.json");

        final Throwable thrown = catchThrowable(() -> api.checkPermissionsForDevcontainer(value, "repo", filter));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createWithPrForAuthenticatedUser(
                "owner",
                "repo",
                3_000_000_000L,
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createWithPrForAuthenticatedUser(
                "owner",
                "repo",
                3_000_000_000L,
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().createWithPrForAuthenticatedUser(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/codespaces");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"location\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWithPrForAuthenticatedUser(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createWithPrForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createWithPrForAuthenticatedUser("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWithPrForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubCreateCodespaceWithPrForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.createCodespaceWithPrForAuthenticatedUserPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createWithPrForAuthenticatedUser(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page =
                api().listForAuthenticatedUser(CodespacesCatalogFixtures.listCodespacesForAuthenticatedUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespacesPage.class, "codespaces-page.json")));

        final GitHubPage<GitHubCodespace> page = api().listForAuthenticatedUser(
                        CodespacesCatalogFixtures.listCodespacesForAuthenticatedUserFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CodespacesCatalogFixtures.codespacesPage().codespaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("repository_id", "3000000000");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForAuthenticatedUser((GitHubListCodespacesForAuthenticatedUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createForAuthenticatedUser(
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createForAuthenticatedUser(
                CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().createForAuthenticatedUser(
                        CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /user/codespaces");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isNotEmpty();
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForAuthenticatedUser(
                        CodespacesCatalogFixtures.createCodespaceForAuthenticatedUserRepositoryPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final Optional<GitHubCodespace> result = api().getForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/codespaces/codespace_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodespace> result = api().getForAuthenticatedUser("codespace_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().updateForAuthenticatedUser(
                        "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /user/codespaces/codespace_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"machine\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateForAuthenticatedUser(
                        "codespace_name", CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateForAuthenticatedUser("codespace_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubUpdateCodespaceForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.updateCodespaceForAuthenticatedUserPayload();

        final Throwable thrown = catchThrowable(() -> api.updateForAuthenticatedUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().updateForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /user/codespaces/codespace_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateForAuthenticatedUserWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateForAuthenticatedUserWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForAuthenticatedUser("codespace_name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /user/codespaces/codespace_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void exportForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.exportForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void exportForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.exportForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void exportForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubCodespaceExportDetails.class, "codespace-export-details.json")));

        final GitHubCodespaceExportDetails result = api().exportForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceExportDetails());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/codespaces/codespace_name/exports");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void exportForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().exportForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void exportForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.exportForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getExportDetailsForAuthenticatedUser("codespace_name", "export_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getExportDetailsForAuthenticatedUser("codespace_name", "export_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubCodespaceExportDetails.class, "codespace-export-details.json")));

        final Optional<GitHubCodespaceExportDetails> result =
                api().getExportDetailsForAuthenticatedUser("codespace_name", "export_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CodespacesCatalogFixtures.codespaceExportDetails());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /user/codespaces/codespace_name/exports/export_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getExportDetailsForAuthenticatedUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodespaceExportDetails> result =
                api().getExportDetailsForAuthenticatedUser("codespace_name", "export_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getExportDetailsForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getExportDetailsForAuthenticatedUser(value, "export_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void publishForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.publishForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void publishForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.publishForAuthenticatedUser(
                "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void publishForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCodespaceWithFullRepository.class, "codespace-with-full-repository.json")));

        final GitHubCodespaceWithFullRepository result = api().publishForAuthenticatedUser(
                        "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespaceWithFullRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/codespaces/codespace_name/publish");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void publishForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().publishForAuthenticatedUser(
                        "codespace_name", CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void publishForAuthenticatedUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.publishForAuthenticatedUser("codespace_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void publishForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();
        final GitHubPublishCodespaceForAuthenticatedUserPayload payload =
                CodespacesCatalogFixtures.publishCodespaceForAuthenticatedUserPayload();

        final Throwable thrown = catchThrowable(() -> api.publishForAuthenticatedUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void startForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.startForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void startForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.startForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void startForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().startForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/codespaces/codespace_name/start");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void startForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().startForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void startForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.startForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void stopForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.stopForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void stopForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCodespaceApi otherFlavor =
                new GitHubCodespaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.stopForAuthenticatedUser("codespace_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void stopForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodespace.class, "codespace.json")));

        final GitHubCodespace result = api().stopForAuthenticatedUser("codespace_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CodespacesCatalogFixtures.codespace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /user/codespaces/codespace_name/stop");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void stopForAuthenticatedUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().stopForAuthenticatedUser("codespace_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void stopForAuthenticatedUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodespaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.stopForAuthenticatedUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codespaceName");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
