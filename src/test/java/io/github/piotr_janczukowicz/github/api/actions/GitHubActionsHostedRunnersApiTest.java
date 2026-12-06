package io.github.piotr_janczukowicz.github.api.actions;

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
class GitHubActionsHostedRunnersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsHostedRunnersApi api() {
        return new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsHostedRunnersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listHostedRunnersForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listHostedRunnersForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listHostedRunnersForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listHostedRunnersForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listHostedRunnersForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunners.class, "actions-hosted-runners.json")));

        final GitHubPage<GitHubActionsHostedRunner> page = api().listHostedRunnersForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsHostedRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listHostedRunnersForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunners.class, "actions-hosted-runners.json")));

        final GitHubPage<GitHubActionsHostedRunner> page =
                api().listHostedRunnersForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsHostedRunners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listHostedRunnersForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listHostedRunnersForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listHostedRunnersForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createHostedRunnerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createHostedRunnerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result =
                api().createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/actions/hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createHostedRunnerForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createHostedRunnerForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubCreateHostedRunnerForOrgPayload payload = ActionsCatalogFixtures.createHostedRunnerForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.createHostedRunnerForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomImagesForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomImagesForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImagesForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsCustomImages.class, "actions-custom-images.json")));

        final GitHubActionsCustomImages result = api().listCustomImagesForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImages());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/custom");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCustomImagesForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCustomImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomImagesForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCustomImagesForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomImageForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomImageForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomImageForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomImageForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomImageForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerCustomImage.class,
                                "actions-hosted-runner-custom-image.json")));

        final Optional<GitHubActionsHostedRunnerCustomImage> result = api().getCustomImageForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/custom/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomImageForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunnerCustomImage> result = api().getCustomImageForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomImageForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCustomImageForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomImageFromOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomImageFromOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomImageFromOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomImageFromOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomImageFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomImageFromOrg("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/hosted-runners/images/custom/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomImageFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCustomImageFromOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomImageFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomImageFromOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomImageVersionsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImageVersionsForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomImageVersionsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImageVersionsForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomImageVersionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCustomImageVersions.class, "actions-custom-image-versions.json")));

        final GitHubActionsCustomImageVersions result = api().listCustomImageVersionsForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImageVersions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/custom/3000000000/versions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCustomImageVersionsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCustomImageVersionsForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomImageVersionsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCustomImageVersionsForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomImageVersionForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCustomImageVersionForOrg("org", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomImageVersionForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCustomImageVersionForOrg("org", 3_000_000_000L, "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomImageVersionForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerCustomImageVersion.class,
                                "actions-hosted-runner-custom-image-version.json")));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                api().getCustomImageVersionForOrg("org", 3_000_000_000L, "version");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomImageVersionForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                api().getCustomImageVersionForOrg("org", 3_000_000_000L, "version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomImageVersionForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getCustomImageVersionForOrg(value, 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomImageVersionFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteCustomImageVersionFromOrg(value, 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersGithubOwnedImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersGithubOwnedImagesForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerImages.class, "actions-hosted-runner-images.json")));

        final GitHubActionsHostedRunnerImages result = api().getHostedRunnersGithubOwnedImagesForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerImages());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/github-owned");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersGithubOwnedImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersGithubOwnedImagesForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersGithubOwnedImagesForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPartnerImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPartnerImagesForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerImages.class, "actions-hosted-runner-images.json")));

        final GitHubActionsHostedRunnerImages result = api().getHostedRunnersPartnerImagesForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerImages());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/images/partner");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersPartnerImagesForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersPartnerImagesForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersPartnerImagesForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersLimitsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersLimitsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerLimits.class, "actions-hosted-runner-limits.json")));

        final GitHubActionsHostedRunnerLimits result = api().getHostedRunnersLimitsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerLimits());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersLimitsForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersLimitsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersLimitsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersMachineSpecsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersMachineSpecsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerMachineSpecs.class,
                                "actions-hosted-runner-machine-specs.json")));

        final GitHubActionsHostedRunnerMachineSpecs result = api().getHostedRunnersMachineSpecsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerMachineSpecs());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/machine-sizes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersMachineSpecsForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersMachineSpecsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersMachineSpecsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPlatformsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPlatformsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerPlatforms.class, "actions-hosted-runner-platforms.json")));

        final GitHubActionsHostedRunnerPlatforms result = api().getHostedRunnersPlatformsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerPlatforms());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/platforms");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersPlatformsForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersPlatformsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersPlatformsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnerForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final Optional<GitHubActionsHostedRunner> result = api().getHostedRunnerForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnerForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunner> result = api().getHostedRunnerForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnerForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateHostedRunnerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateHostedRunnerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = api().updateHostedRunnerForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateHostedRunnerForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateHostedRunnerForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateHostedRunnerForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubUpdateHostedRunnerForOrgPayload payload = ActionsCatalogFixtures.updateHostedRunnerForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.updateHostedRunnerForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteHostedRunnerForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteHostedRunnerForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteHostedRunnerForOrg("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = api().deleteHostedRunnerForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteHostedRunnerForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listHostedRunnersForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listHostedRunnersForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listHostedRunnersForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listHostedRunnersForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnersForEnterprise.class,
                                "actions-hosted-runners-for-enterprise.json")));

        final GitHubPage<GitHubActionsHostedRunner> page = api().listHostedRunnersForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.actionsHostedRunnersForEnterprise()
                            .runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnersForEnterprise.class,
                                "actions-hosted-runners-for-enterprise.json")));

        final GitHubPage<GitHubActionsHostedRunner> page =
                api().listHostedRunnersForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.actionsHostedRunnersForEnterprise()
                            .runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listHostedRunnersForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listHostedRunnersForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listHostedRunnersForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listHostedRunnersForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createHostedRunnerForEnterprise(
                "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createHostedRunnerForEnterprise(
                "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = api().createHostedRunnerForEnterprise(
                        "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/hosted-runners");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createHostedRunnerForEnterprise(
                        "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createHostedRunnerForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createHostedRunnerForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubCreateHostedRunnerForEnterprisePayload payload =
                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.createHostedRunnerForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomImagesForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomImagesForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomImagesForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCustomImagesForEnterprise.class,
                                "actions-custom-images-for-enterprise.json")));

        final GitHubActionsCustomImagesForEnterprise result = api().listCustomImagesForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImagesForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/images/custom");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCustomImagesForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCustomImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomImagesForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCustomImagesForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomImageForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCustomImageForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomImageForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCustomImageForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomImageForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerCustomImage.class,
                                "actions-hosted-runner-custom-image.json")));

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                api().getCustomImageForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomImageForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                api().getCustomImageForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomImageForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCustomImageForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomImageFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomImageFromEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsCustomImageVersionsForEnterprise.class,
                                "actions-custom-image-versions-for-enterprise.json")));

        final GitHubActionsCustomImageVersionsForEnterprise result =
                api().listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImageVersionsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomImageVersionsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCustomImageVersionsForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerCustomImageVersion.class,
                                "actions-hosted-runner-custom-image-version.json")));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                api().getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                api().getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomImageVersionForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getCustomImageVersionForEnterprise(value, 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomImageVersionFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteCustomImageVersionFromEnterprise(value, 3_000_000_000L, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersGithubOwnedImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersGithubOwnedImagesForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsGitHubOwnedImagesForEnterprise.class,
                                "actions-git-hub-owned-images-for-enterprise.json")));

        final GitHubActionsGitHubOwnedImagesForEnterprise result =
                api().getHostedRunnersGithubOwnedImagesForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGitHubOwnedImagesForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/images/github-owned");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().getHostedRunnersGithubOwnedImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersGithubOwnedImagesForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersPartnerImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersPartnerImagesForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsPartnerImagesForEnterprise.class,
                                "actions-partner-images-for-enterprise.json")));

        final GitHubActionsPartnerImagesForEnterprise result =
                api().getHostedRunnersPartnerImagesForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPartnerImagesForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/images/partner");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersPartnerImagesForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersPartnerImagesForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersPartnerImagesForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersLimitsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersLimitsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerLimits.class, "actions-hosted-runner-limits.json")));

        final GitHubActionsHostedRunnerLimits result = api().getHostedRunnersLimitsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerLimits());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/limits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersLimitsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersLimitsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersLimitsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersMachineSpecsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnersMachineSpecsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerMachineSpecsForEnterprise.class,
                                "actions-hosted-runner-machine-specs-for-enterprise.json")));

        final GitHubActionsHostedRunnerMachineSpecsForEnterprise result =
                api().getHostedRunnersMachineSpecsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerMachineSpecsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/machine-sizes");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersMachineSpecsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersMachineSpecsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersMachineSpecsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPlatformsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getHostedRunnersPlatformsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubActionsHostedRunnerPlatformsForEnterprise.class,
                                "actions-hosted-runner-platforms-for-enterprise.json")));

        final GitHubActionsHostedRunnerPlatformsForEnterprise result =
                api().getHostedRunnersPlatformsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerPlatformsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/platforms");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getHostedRunnersPlatformsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnersPlatformsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnersPlatformsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final Optional<GitHubActionsHostedRunner> result =
                api().getHostedRunnerForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getHostedRunnerForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsHostedRunner> result =
                api().getHostedRunnerForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getHostedRunnerForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateHostedRunnerForEnterprise(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateHostedRunnerForEnterprise(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = api().updateHostedRunnerForEnterprise(
                        "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateHostedRunnerForEnterprise(
                        "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateHostedRunnerForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();
        final GitHubUpdateHostedRunnerForEnterprisePayload payload =
                ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateHostedRunnerForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsHostedRunnersApi otherFlavor =
                new GitHubActionsHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = api().deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/hosted-runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteHostedRunnerForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
