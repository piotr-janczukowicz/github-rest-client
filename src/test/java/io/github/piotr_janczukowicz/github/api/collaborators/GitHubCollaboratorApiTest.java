package io.github.piotr_janczukowicz.github.api.collaborators;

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
class GitHubCollaboratorApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCollaboratorApi api() {
        return new GitHubCollaboratorApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCollaboratorApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listCollaborators_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]"));

        final GitHubPage<GitHubCollaborator> page = api().listCollaborators("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CollaboratorsCatalogFixtures.collaborator());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/collaborators");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCollaborators_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]"));

        final GitHubPage<GitHubCollaborator> page =
                api().listCollaborators("owner", "repo", CollaboratorsCatalogFixtures.listCollaboratorsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CollaboratorsCatalogFixtures.collaborator());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/collaborators");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("affiliation", "outside");
        });
    }

    @Test
    void listCollaborators_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]"));

        final GitHubPage<GitHubCollaborator> page =
                api().listCollaborators("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CollaboratorsCatalogFixtures.collaborator());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/collaborators");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCollaborators_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubCollaborator.class, "collaborator.json") + "]"));

        final GitHubPage<GitHubCollaborator> page = api().listCollaborators(
                        "owner",
                        "repo",
                        CollaboratorsCatalogFixtures.listCollaboratorsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CollaboratorsCatalogFixtures.collaborator());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/collaborators");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("affiliation", "outside");
        });
    }

    @Test
    void listCollaborators_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCollaborators("owner", "repo", (GitHubListCollaboratorsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCollaborators_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCollaborators("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCollaborators_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCollaboratorApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCollaborators("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCollaborators_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCollaborators(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkCollaborator_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkCollaborator("owner", "repo", "username");

        assertThat(exists).isTrue();
    }

    @Test
    void checkCollaborator_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkCollaborator("owner", "repo", "username");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkCollaborator_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkCollaborator(value, "repo", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCollaborator_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final Optional<GitHubRepositoryInvitation> result = api().addCollaborator(
                        "owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryInvitation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/collaborators/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"permission\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCollaborator_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCollaborator(
                        "owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCollaborator_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubRepositoryInvitation> result = api().addCollaborator(
                        "owner", "repo", "username", CollaboratorsCatalogFixtures.addCollaboratorPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void addCollaborator_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCollaborator("owner", "repo", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCollaborator_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();
        final GitHubAddCollaboratorPayload payload = CollaboratorsCatalogFixtures.addCollaboratorPayload();

        final Throwable thrown = catchThrowable(() -> api.addCollaborator(value, "repo", "username", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCollaboratorWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRepositoryInvitation.class, "repository-invitation.json")));

        final Optional<GitHubRepositoryInvitation> result = api().addCollaborator("owner", "repo", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryInvitation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/collaborators/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addCollaboratorWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCollaborator("owner", "repo", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCollaboratorWithoutBody_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubRepositoryInvitation> result = api().addCollaborator("owner", "repo", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCollaboratorWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCollaborator(value, "repo", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCollaborator_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeCollaborator("owner", "repo", "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/collaborators/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCollaborator_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeCollaborator("owner", "repo", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCollaborator_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeCollaborator(value, "repo", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCollaboratorPermissionLevel_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryCollaboratorPermission.class,
                                "repository-collaborator-permission.json")));

        final Optional<GitHubRepositoryCollaboratorPermission> result =
                api().getCollaboratorPermissionLevel("owner", "repo", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CollaboratorsCatalogFixtures.repositoryCollaboratorPermission());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/collaborators/username/permission");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCollaboratorPermissionLevel_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRepositoryCollaboratorPermission> result =
                api().getCollaboratorPermissionLevel("owner", "repo", "username");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCollaboratorPermissionLevel_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCollaboratorApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCollaboratorPermissionLevel(value, "repo", "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
