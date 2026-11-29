package io.github.piotr_janczukowicz.github.api.copilot;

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
class GitHubCopilotTeamCustomizationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotTeamCustomizationsApi api() {
        return new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotTeamCustomizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCopilotTeamCustomizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotTeamCustomizations("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotTeamCustomizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotTeamCustomizations("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotTeamCustomizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotTeamCustomizationsResponse.class,
                                "get-copilot-team-customizations-response.json")));

        final Optional<GitHubGetCopilotTeamCustomizationsResponse> result =
                api().getCopilotTeamCustomizations("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CopilotCatalogFixtures.getCopilotTeamCustomizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/copilot/customizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotTeamCustomizations_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetCopilotTeamCustomizationsResponse> result =
                api().getCopilotTeamCustomizations("org", "team_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotTeamCustomizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotTeamCustomizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotTeamCustomizations(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotTeamCustomizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotTeamCustomizations(
                "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotTeamCustomizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotTeamCustomizations(
                "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotTeamCustomizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetCopilotTeamCustomizationsResponse.class,
                                "set-copilot-team-customizations-response.json")));

        final GitHubSetCopilotTeamCustomizationsResponse result = api().setCopilotTeamCustomizations(
                        "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.setCopilotTeamCustomizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/teams/team_slug/copilot/customizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pluginAssignments\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotTeamCustomizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotTeamCustomizations(
                        "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotTeamCustomizations_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotTeamCustomizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCopilotTeamCustomizations("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotTeamCustomizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotTeamCustomizationsApi api = api();
        final GitHubSetCopilotTeamCustomizationsPayload payload =
                CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload();

        final Throwable thrown = catchThrowable(() -> api.setCopilotTeamCustomizations(value, "team_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCopilotTeamCustomizations("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotTeamCustomizationsApi otherFlavor =
                new GitHubCopilotTeamCustomizationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCopilotTeamCustomizations("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCopilotTeamCustomizations("org", "team_slug");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/teams/team_slug/copilot/customizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCopilotTeamCustomizations("org", "team_slug"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCopilotTeamCustomizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotTeamCustomizationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCopilotTeamCustomizations(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
