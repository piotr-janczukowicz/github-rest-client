package io.github.piotr_janczukowicz.github.api.pages;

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
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Duration;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubPagesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPagesApi api() {
        return new GitHubPagesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPagesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getPages_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPagesSite.class, "pages-site.json")));

        final Optional<GitHubPagesSite> result = api().getPages("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PagesCatalogFixtures.pagesSite());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pages");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPages_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPagesSite> result = api().getPages("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPages_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPages(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPagesSite_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPagesSite.class, "pages-site.json")));

        final GitHubPagesSite result =
                api().createPagesSite("owner", "repo", PagesCatalogFixtures.createPagesSitePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PagesCatalogFixtures.pagesSite());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/pages");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"source\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPagesSite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createPagesSite("owner", "repo", PagesCatalogFixtures.createPagesSitePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPagesSite_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPagesSite("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPagesSite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();
        final GitHubCreatePagesSitePayload payload = PagesCatalogFixtures.createPagesSitePayload();

        final Throwable thrown = catchThrowable(() -> api.createPagesSite(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateInformationAboutPagesSite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateInformationAboutPagesSite("owner", "repo", PagesCatalogFixtures.updatePagesSitePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /repos/owner/repo/pages");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"build_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateInformationAboutPagesSite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateInformationAboutPagesSite("owner", "repo", PagesCatalogFixtures.updatePagesSitePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateInformationAboutPagesSite_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateInformationAboutPagesSite("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateInformationAboutPagesSite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();
        final GitHubUpdatePagesSitePayload payload = PagesCatalogFixtures.updatePagesSitePayload();

        final Throwable thrown = catchThrowable(() -> api.updateInformationAboutPagesSite(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePagesSite_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePagesSite("owner", "repo");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo/pages");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePagesSite_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deletePagesSite("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePagesSite_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deletePagesSite(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPagesBuilds_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPageBuild.class, "page-build.json") + "]"));

        final GitHubPage<GitHubPageBuild> page = api().listPagesBuilds("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PagesCatalogFixtures.pageBuild());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pages/builds");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPagesBuilds_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubPageBuild.class, "page-build.json") + "]"));

        final GitHubPage<GitHubPageBuild> page = api().listPagesBuilds("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PagesCatalogFixtures.pageBuild());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pages/builds");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPagesBuilds_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPagesBuilds("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPagesBuilds_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPagesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPagesBuilds("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPagesBuilds_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPagesBuilds(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void requestPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPageBuildStatus.class, "page-build-status.json")));

        final GitHubPageBuildStatus result = api().requestPagesBuild("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PagesCatalogFixtures.pageBuildStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/pages/builds");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void requestPagesBuild_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().requestPagesBuild("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void requestPagesBuild_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.requestPagesBuild(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getLatestPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPageBuild.class, "page-build.json")));

        final GitHubPageBuild result = api().getLatestPagesBuild("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PagesCatalogFixtures.pageBuild());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pages/builds/latest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getLatestPagesBuild_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getLatestPagesBuild("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getLatestPagesBuild_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getLatestPagesBuild(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPagesBuild_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPageBuild.class, "page-build.json")));

        final Optional<GitHubPageBuild> result = api().getPagesBuild("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PagesCatalogFixtures.pageBuild());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pages/builds/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPagesBuild_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPageBuild> result = api().getPagesBuild("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPagesBuild_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPagesBuild(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createPagesDeployment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubPagesDeployment.class, "pages-deployment.json")));

        final GitHubPagesDeployment result =
                api().createPagesDeployment("owner", "repo", PagesCatalogFixtures.createPagesDeploymentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PagesCatalogFixtures.pagesDeployment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/pages/deployments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"artifact_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createPagesDeployment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createPagesDeployment("owner", "repo", PagesCatalogFixtures.createPagesDeploymentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createPagesDeployment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createPagesDeployment("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createPagesDeployment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();
        final GitHubCreatePagesDeploymentPayload payload = PagesCatalogFixtures.createPagesDeploymentPayload();

        final Throwable thrown = catchThrowable(() -> api.createPagesDeployment(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPagesDeployment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPagesDeploymentStatusResponse.class, "pages-deployment-status-response.json")));

        final Optional<GitHubPagesDeploymentStatusResponse> result =
                api().getPagesDeployment("owner", "repo", "pages_deployment_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PagesCatalogFixtures.pagesDeploymentStatusResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pages/deployments/pages_deployment_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPagesDeployment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPagesDeploymentStatusResponse> result =
                api().getPagesDeployment("owner", "repo", "pages_deployment_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPagesDeployment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPagesDeployment(value, "repo", "pages_deployment_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void cancelPagesDeployment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().cancelPagesDeployment("owner", "repo", "pages_deployment_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pages/deployments/pages_deployment_id/cancel");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void cancelPagesDeployment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().cancelPagesDeployment("owner", "repo", "pages_deployment_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void cancelPagesDeployment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.cancelPagesDeployment(value, "repo", "pages_deployment_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPagesHealthCheck_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPagesApi otherFlavor =
                new GitHubPagesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPagesHealthCheck("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPagesHealthCheck_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPagesApi otherFlavor =
                new GitHubPagesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getPagesHealthCheck("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPagesHealthCheck_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPagesHealthCheck.class, "pages-health-check.json")));

        final Optional<GitHubPagesHealthCheck> result = api().getPagesHealthCheck("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PagesCatalogFixtures.pagesHealthCheck());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pages/health");
        });
    }

    @Test
    void getPagesHealthCheck_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final Optional<GitHubPagesHealthCheck> result = api().getPagesHealthCheck("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getPagesHealthCheck_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPagesHealthCheck.class, "pages-health-check.json")));

        final HttpComputed<GitHubPagesHealthCheck> result =
                api().getPagesHealthCheck("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(PagesCatalogFixtures.pagesHealthCheck()));
    }

    @Test
    void getPagesHealthCheck_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<GitHubPagesHealthCheck> result =
                api().getPagesHealthCheck("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void getPagesHealthCheck_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPagesHealthCheck("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPagesHealthCheck_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPagesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPagesHealthCheck(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
