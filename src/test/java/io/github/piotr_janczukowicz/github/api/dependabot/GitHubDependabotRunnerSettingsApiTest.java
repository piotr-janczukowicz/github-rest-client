package io.github.piotr_janczukowicz.github.api.dependabot;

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
class GitHubDependabotRunnerSettingsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependabotRunnerSettingsApi api() {
        return new GitHubDependabotRunnerSettingsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependabotRunnerSettingsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getRepositoryRunnerSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotRunnerSettingsApi otherFlavor =
                new GitHubDependabotRunnerSettingsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryRunnerSettings("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepositoryRunnerSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotRunnerSettingsApi otherFlavor =
                new GitHubDependabotRunnerSettingsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryRunnerSettings("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepositoryRunnerSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDependabotRunnerSettings.class, "dependabot-runner-settings.json")));

        final GitHubDependabotRunnerSettings result = api().getRepositoryRunnerSettings("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRunnerSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependabot/runner-settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryRunnerSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRepositoryRunnerSettings("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryRunnerSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRunnerSettingsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryRunnerSettings(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setRepositoryRunnerSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotRunnerSettingsApi otherFlavor =
                new GitHubDependabotRunnerSettingsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoryRunnerSettings(
                "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setRepositoryRunnerSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotRunnerSettingsApi otherFlavor =
                new GitHubDependabotRunnerSettingsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setRepositoryRunnerSettings(
                "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setRepositoryRunnerSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDependabotRunnerSettings.class, "dependabot-runner-settings.json")));

        final GitHubDependabotRunnerSettings result = api().setRepositoryRunnerSettings(
                        "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRunnerSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/dependabot/runner-settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"runner_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setRepositoryRunnerSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setRepositoryRunnerSettings(
                        "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setRepositoryRunnerSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotRunnerSettingsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setRepositoryRunnerSettings("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setRepositoryRunnerSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotRunnerSettingsApi api = api();
        final GitHubSetRepositoryRunnerSettingsPayload payload =
                DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload();

        final Throwable thrown = catchThrowable(() -> api.setRepositoryRunnerSettings(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
