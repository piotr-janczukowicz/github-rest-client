package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.net.URI;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependencyGraphSbomsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependencyGraphSbomsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependencyGraphSbomsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void exportSbom_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependency-graph/sbom",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependencyGraphSpdxSbom.class, "dependency-graph-spdx-sbom.json")));

        final GitHubDependencyGraphSpdxSbom result = call(api -> api.exportSbom("owner", "repo"));

        assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.dependencyGraphSpdxSbom());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependency-graph/sbom");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependency-graph/sbom");
    }

    @Test
    void exportSbom_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/dependency-graph/sbom", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependencyGraphSbomsApi, Object> request = api -> api.exportSbom("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependency-graph/sbom");
    }

    @Test
    void fetchSbomReport_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/dependency-graph/sbom/fetch-report/sbom_uuid",
                "https://github.example.test/files/1",
                302);

        final Optional<URI> location = call(api -> api.fetchSbomReport("owner", "repo", "sbom_uuid"));

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void fetchSbomReport_shouldReturnEmpty_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/dependency-graph/sbom/fetch-report/sbom_uuid", StubHttpServer.status(202));

        final Optional<URI> location = call(api -> api.fetchSbomReport("owner", "repo", "sbom_uuid"));

        assertThat(location).isEmpty();
    }

    @Test
    void generateSbomReport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependency-graph/sbom/generate-report",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGenerateSbomReportResponse.class, "generate-sbom-report-response.json")));

        final GitHubGenerateSbomReportResponse result = call(api -> api.generateSbomReport("owner", "repo"));

        assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.generateSbomReportResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependency-graph/sbom/generate-report");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependency-graph/sbom/generate-report");
    }

    @Test
    void generateSbomReport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/dependency-graph/sbom/generate-report", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependencyGraphSbomsApi, Object> request =
                api -> api.generateSbomReport("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependency-graph/sbom/generate-report");
    }
}
