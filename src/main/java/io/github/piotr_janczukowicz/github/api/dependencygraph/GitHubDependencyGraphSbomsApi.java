package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.net.URI;
import java.util.Optional;

public final class GitHubDependencyGraphSbomsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate EXPORT_SBOM = PathTemplate.of("/repos/{owner}/{repo}/dependency-graph/sbom");
    private static final PathTemplate FETCH_SBOM_REPORT =
            PathTemplate.of("/repos/{owner}/{repo}/dependency-graph/sbom/fetch-report/{sbom_uuid}");
    private static final PathTemplate GENERATE_SBOM_REPORT =
            PathTemplate.of("/repos/{owner}/{repo}/dependency-graph/sbom/generate-report");

    public GitHubDependencyGraphSbomsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Export sbom ({@code GET /repos/{owner}/{repo}/dependency-graph/sbom}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = "2026-05-12")
    public GitHubDependencyGraphSpdxSbom exportSbom(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(EXPORT_SBOM, owner, repo), GitHubDependencyGraphSpdxSbom.class);
    }

    /**
     * Fetch sbom report ({@code GET /repos/{owner}/{repo}/dependency-graph/sbom/fetch-report/{sbom_uuid}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param sbomUuid the sbom uuid
     * @return the location of the result, or empty while GitHub is still computing it (HTTP 202)
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code sbomUuid} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws GitHubNotFoundException if GitHub answers 404
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<URI> fetchSbomReport(final String owner, final String repo, final String sbomUuid)
            throws IOException {
        requireFlavor("dependency-graph/fetch-sbom-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(sbomUuid, "sbomUuid");
        return caller.findLocation(get(FETCH_SBOM_REPORT, owner, repo, sbomUuid));
    }

    /**
     * Generate sbom report ({@code GET /repos/{owner}/{repo}/dependency-graph/sbom/generate-report}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubGenerateSbomReportResponse generateSbomReport(final String owner, final String repo)
            throws IOException {
        requireFlavor("dependency-graph/generate-sbom-report", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GENERATE_SBOM_REPORT, owner, repo), GitHubGenerateSbomReportResponse.class);
    }
}
