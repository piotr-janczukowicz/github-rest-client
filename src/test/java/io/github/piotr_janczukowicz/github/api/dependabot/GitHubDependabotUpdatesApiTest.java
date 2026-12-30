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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDependabotUpdatesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependabotUpdatesApi api() {
        return new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependabotUpdatesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void triggerVersionUpdate_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.triggerVersionUpdate(
                "owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void triggerVersionUpdate_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.triggerVersionUpdate(
                "owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void triggerVersionUpdate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubDependabotUpdateJob.class, "dependabot-update-job.json")));

        final GitHubDependabotUpdateJob result =
                api().triggerVersionUpdate("owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotUpdateJob());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/dependabot/updates");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"package_ecosystem\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void triggerVersionUpdate_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().triggerVersionUpdate("owner", "repo", DependabotCatalogFixtures.triggerVersionUpdatePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void triggerVersionUpdate_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependabotUpdatesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.triggerVersionUpdate("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void triggerVersionUpdate_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotUpdatesApi api = api();
        final GitHubTriggerVersionUpdatePayload payload = DependabotCatalogFixtures.triggerVersionUpdatePayload();

        final Throwable thrown = catchThrowable(() -> api.triggerVersionUpdate(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDependabotMultiEcosystemGroupUpdate.class,
                                "dependabot-multi-ecosystem-group-update.json")));

        final GitHubDependabotMultiEcosystemGroupUpdate result =
                api().triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotMultiEcosystemGroupUpdate());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/dependabot/updates/multi-ecosystem-groups/group_name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void triggerMultiEcosystemGroupUpdate_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().triggerMultiEcosystemGroupUpdate("owner", "repo", "group_name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void triggerMultiEcosystemGroupUpdate_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotUpdatesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.triggerMultiEcosystemGroupUpdate(value, "repo", "group_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getUpdateJob_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUpdateJob("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getUpdateJob_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependabotUpdatesApi otherFlavor =
                new GitHubDependabotUpdatesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getUpdateJob("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getUpdateJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubDependabotUpdateJob.class, "dependabot-update-job.json")));

        final Optional<GitHubDependabotUpdateJob> result = api().getUpdateJob("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DependabotCatalogFixtures.dependabotUpdateJob());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependabot/updates/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getUpdateJob_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDependabotUpdateJob> result = api().getUpdateJob("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getUpdateJob_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependabotUpdatesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getUpdateJob(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
