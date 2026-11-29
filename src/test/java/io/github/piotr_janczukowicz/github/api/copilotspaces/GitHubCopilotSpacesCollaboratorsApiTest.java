package io.github.piotr_janczukowicz.github.api.copilotspaces;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotSpacesCollaboratorsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotSpacesCollaboratorsApi api() {
        return new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotSpacesCollaboratorsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listCollaboratorsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCollaboratorsForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCollaboratorsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCollaboratorsForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCollaboratorsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaboratorsPage.class, "copilot-space-collaborators-page.json")));

        final GitHubCopilotSpaceCollaboratorsPage result = api().listCollaboratorsForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot-spaces/3000000000/collaborators");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCollaboratorsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCollaboratorsForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCollaboratorsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCollaboratorsForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCollaboratorForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCollaboratorForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCollaboratorForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCollaboratorForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCollaboratorForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final GitHubCopilotSpaceCollaborator result = api().addCollaboratorForOrg(
                        "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/copilot-spaces/3000000000/collaborators");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"actor_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCollaboratorForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCollaboratorForOrg(
                        "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCollaboratorForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCollaboratorForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCollaboratorForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();
        final GitHubAddCollaboratorForOrgPayload payload = CopilotSpacesCatalogFixtures.addCollaboratorForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.addCollaboratorForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCollaboratorForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCollaboratorForOrg(
                "org",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCollaboratorForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCollaboratorForOrg(
                "org",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCollaboratorForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final Optional<GitHubCopilotSpaceCollaborator> result = api().updateCollaboratorForOrg(
                        "org",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"role\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCollaboratorForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCollaboratorForOrg(
                        "org",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCollaboratorForOrg_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotSpaceCollaborator> result = api().updateCollaboratorForOrg(
                        "org",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void updateCollaboratorForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCollaboratorForOrg(
                "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCollaboratorForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();
        final GitHubUpdateCollaboratorPayload payload = CopilotSpacesCatalogFixtures.updateCollaboratorPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCollaboratorForOrg(
                value, 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCollaboratorForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeCollaboratorForOrg(
                "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeCollaboratorForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeCollaboratorForOrg(
                "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeCollaboratorForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeCollaboratorForOrg("org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot-spaces/3000000000/collaborators/User/actor_identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCollaboratorForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeCollaboratorForOrg(
                        "org", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCollaboratorForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeCollaboratorForOrg(
                value, 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCollaboratorsForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCollaboratorsForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCollaboratorsForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCollaboratorsForUser("username", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCollaboratorsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaboratorsPage.class, "copilot-space-collaborators-page.json")));

        final GitHubCopilotSpaceCollaboratorsPage result = api().listCollaboratorsForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceCollaboratorsPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/copilot-spaces/3000000000/collaborators");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCollaboratorsForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCollaboratorsForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCollaboratorsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCollaboratorsForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCollaboratorForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCollaboratorForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCollaboratorForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCollaboratorForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCollaboratorForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final GitHubCopilotSpaceCollaborator result = api().addCollaboratorForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/copilot-spaces/3000000000/collaborators");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"actor_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCollaboratorForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCollaboratorForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCollaboratorForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addCollaboratorForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCollaboratorForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();
        final GitHubAddCollaboratorForUserPayload payload =
                CopilotSpacesCatalogFixtures.addCollaboratorForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.addCollaboratorForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCollaboratorForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCollaboratorForUser(
                "username",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCollaboratorForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCollaboratorForUser(
                "username",
                3_000_000_000L,
                GitHubCopilotSpaceActorType.USER,
                "actor_identifier",
                CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCollaboratorForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceCollaborator.class, "copilot-space-user-collaborator.json")));

        final Optional<GitHubCopilotSpaceCollaborator> result = api().updateCollaboratorForUser(
                        "username",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceUserCollaborator());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"role\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCollaboratorForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCollaboratorForUser(
                        "username",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCollaboratorForUser_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final Optional<GitHubCopilotSpaceCollaborator> result = api().updateCollaboratorForUser(
                        "username",
                        3_000_000_000L,
                        GitHubCopilotSpaceActorType.USER,
                        "actor_identifier",
                        CopilotSpacesCatalogFixtures.updateCollaboratorPayload());

        assertThat(result).isEmpty();
    }

    @Test
    void updateCollaboratorForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCollaboratorForUser(
                "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCollaboratorForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();
        final GitHubUpdateCollaboratorPayload payload = CopilotSpacesCatalogFixtures.updateCollaboratorPayload();

        final Throwable thrown = catchThrowable(() -> api.updateCollaboratorForUser(
                value, 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCollaboratorForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeCollaboratorForUser(
                "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeCollaboratorForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi otherFlavor =
                new GitHubCopilotSpacesCollaboratorsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeCollaboratorForUser(
                "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeCollaboratorForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeCollaboratorForUser(
                        "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/copilot-spaces/3000000000/collaborators/User/actor_identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCollaboratorForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeCollaboratorForUser(
                        "username", 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCollaboratorForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesCollaboratorsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeCollaboratorForUser(
                value, 3_000_000_000L, GitHubCopilotSpaceActorType.USER, "actor_identifier"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
