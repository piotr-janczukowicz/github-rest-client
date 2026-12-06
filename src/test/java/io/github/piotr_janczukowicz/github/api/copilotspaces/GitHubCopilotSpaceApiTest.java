package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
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
class GitHubCopilotSpaceApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotSpaceApi api() {
        return new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotSpaceApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final GitHubPage<GitHubCopilotSpace> page = api().listForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot-spaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final GitHubPage<GitHubCopilotSpace> page = api().listForOrg("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot-spaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result =
                api().createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/copilot-spaces");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createForOrg("org", CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubCreateCopilotSpaceForOrgPayload payload =
                CopilotSpacesCatalogFixtures.createCopilotSpaceForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.createForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final Optional<GitHubCopilotSpace> result = api().getForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCopilotSpace> result = api().getForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForOrg(
                "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result = api().updateForOrg(
                        "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateForOrg(
                        "org", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubUpdateCopilotSpaceForOrgPayload payload =
                CopilotSpacesCatalogFixtures.updateCopilotSpaceForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updateForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForOrg("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listForUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listForUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final GitHubPage<GitHubCopilotSpace> page = api().listForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/copilot-spaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubCopilotSpacesPage.class, "copilot-spaces-page.json")));

        final GitHubPage<GitHubCopilotSpace> page = api().listForUser("username", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotSpacesCatalogFixtures.copilotSpacesPage().spaces());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/copilot-spaces");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void listForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result =
                api().createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /users/username/copilot-spaces");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createForUser("username", CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubCreateCopilotSpaceForUserPayload payload =
                CopilotSpacesCatalogFixtures.createCopilotSpaceForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.createForUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getForUser("username", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final Optional<GitHubCopilotSpace> result = api().getForUser("username", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /users/username/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getForUser_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCopilotSpace> result = api().getForUser("username", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateForUser(
                "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCopilotSpace.class, "copilot-space.json")));

        final GitHubCopilotSpace result = api().updateForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotSpacesCatalogFixtures.copilotSpace());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /users/username/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateForUser(
                        "username", 3_000_000_000L, CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateForUser("username", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();
        final GitHubUpdateCopilotSpaceForUserPayload payload =
                CopilotSpacesCatalogFixtures.updateCopilotSpaceForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.updateForUser(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotSpaceApi otherFlavor =
                new GitHubCopilotSpaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteForUser("username", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForUser("username", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /users/username/copilot-spaces/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteForUser("username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotSpaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteForUser(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
