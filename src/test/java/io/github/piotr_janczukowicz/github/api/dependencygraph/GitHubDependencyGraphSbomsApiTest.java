package io.github.piotr_janczukowicz.github.api.dependencygraph;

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
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDependencyGraphSbomsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependencyGraphSbomsApi api() {
        return new GitHubDependencyGraphSbomsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependencyGraphSbomsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void exportSbom_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDependencyGraphSpdxSbom.class, "dependency-graph-spdx-sbom.json")));

        final GitHubDependencyGraphSpdxSbom result = api().exportSbom("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.dependencyGraphSpdxSbom());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependency-graph/sbom");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void exportSbom_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().exportSbom("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void exportSbom_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphSbomsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.exportSbom(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void fetchSbomReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependencyGraphSbomsApi otherFlavor =
                new GitHubDependencyGraphSbomsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.fetchSbomReport("owner", "repo", "sbom_uuid"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void fetchSbomReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependencyGraphSbomsApi otherFlavor =
                new GitHubDependencyGraphSbomsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.fetchSbomReport("owner", "repo", "sbom_uuid"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void fetchSbomReport_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(302, null, "Location", "https://github.example.test/files/1"));

        final Optional<URI> location = api().fetchSbomReport("owner", "repo", "sbom_uuid");

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void fetchSbomReport_shouldReturnEmpty_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final Optional<URI> location = api().fetchSbomReport("owner", "repo", "sbom_uuid");

        assertThat(location).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void fetchSbomReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphSbomsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.fetchSbomReport(value, "repo", "sbom_uuid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void generateSbomReport_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubDependencyGraphSbomsApi otherFlavor =
                new GitHubDependencyGraphSbomsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.generateSbomReport("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void generateSbomReport_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubDependencyGraphSbomsApi otherFlavor =
                new GitHubDependencyGraphSbomsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.generateSbomReport("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void generateSbomReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGenerateSbomReportResponse.class, "generate-sbom-report-response.json")));

        final GitHubGenerateSbomReportResponse result = api().generateSbomReport("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.generateSbomReportResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/dependency-graph/sbom/generate-report");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void generateSbomReport_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().generateSbomReport("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void generateSbomReport_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphSbomsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.generateSbomReport(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
