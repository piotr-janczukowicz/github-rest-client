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
class GitHubCopilotSpacesResourcesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotSpacesResourcesApi api() {
        return new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotSpacesResourcesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listResourcesForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listResourcesForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listResourcesForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listResourcesForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listResourcesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceResourcesPage.class, "copilot-space-resources-page.json")));

        final GitHubCopilotSpaceResourcesPage result = api().listResourcesForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot-spaces/3000000000/resources");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listResourcesForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listResourcesForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listResourcesForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listResourcesForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createResourceForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createResourceForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createResourceForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createResourceForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result =
                api().createResourceForOrg("org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/copilot-spaces/3000000000/resources");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"resource_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createResourceForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createResourceForOrg(
                        "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createResourceForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createResourceForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createResourceForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();
        final GitHubCreateResourcePayload payload = CopilotSpacesCatalogFixtures.createResourcePayload();

        final Throwable thrown = catchThrowable(() -> api.createResourceForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getResourceForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getResourceForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final Optional<GitHubCopilotSpaceResource> result =
                api().getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getResourceForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCopilotSpaceResource> result =
                api().getResourceForOrg("org", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getResourceForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getResourceForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateResourceForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateResourceForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateResourceForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateResourceForOrg(
                "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateResourceForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = api().updateResourceForOrg(
                        "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"metadata\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateResourceForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateResourceForOrg(
                        "org", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateResourceForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateResourceForOrg("org", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateResourceForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();
        final GitHubUpdateResourcePayload payload = CopilotSpacesCatalogFixtures.updateResourcePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateResourceForOrg(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteResourceForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteResourceForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteResourceForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteResourceForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteResourceForOrg("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteResourceForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteResourceForOrg(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listResourcesForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listResourcesForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listResourcesForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listResourcesForUser("username", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listResourcesForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotSpaceResourcesPage.class, "copilot-space-resources-page.json")));

        final GitHubCopilotSpaceResourcesPage result = api().listResourcesForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResourcesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/copilot-spaces/3000000000/resources");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listResourcesForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listResourcesForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listResourcesForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listResourcesForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createResourceForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createResourceForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createResourceForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createResourceForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = api().createResourceForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /users/username/copilot-spaces/3000000000/resources");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"resource_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createResourceForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createResourceForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.createResourcePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createResourceForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createResourceForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createResourceForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();
        final GitHubCreateResourcePayload payload = CopilotSpacesCatalogFixtures.createResourcePayload();

        final Throwable thrown = catchThrowable(() -> api.createResourceForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getResourceForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getResourceForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final Optional<GitHubCopilotSpaceResource> result =
                api().getResourceForUser("username", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getResourceForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCopilotSpaceResource> result =
                api().getResourceForUser("username", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getResourceForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getResourceForUser(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateResourceForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateResourceForUser(
                "username", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateResourceForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateResourceForUser(
                "username", 3_000_000_000L, 3_000_000_000L, CopilotSpacesCatalogFixtures.updateResourcePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateResourceForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCopilotSpaceResource.class, "copilot-space-resource.json")));

        final GitHubCopilotSpaceResource result = api().updateResourceForUser(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        CopilotSpacesCatalogFixtures.updateResourcePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpaceResource());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /users/username/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"metadata\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateResourceForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateResourceForUser(
                        "username",
                        3_000_000_000L,
                        3_000_000_000L,
                        CopilotSpacesCatalogFixtures.updateResourcePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateResourceForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateResourceForUser("username", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateResourceForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();
        final GitHubUpdateResourcePayload payload = CopilotSpacesCatalogFixtures.updateResourcePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateResourceForUser(value, 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteResourceForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteResourceForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpacesResourcesApi otherFlavor =
                new GitHubCopilotSpacesResourcesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteResourceForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/copilot-spaces/3000000000/resources/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteResourceForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteResourceForUser("username", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteResourceForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpacesResourcesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteResourceForUser(value, 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
