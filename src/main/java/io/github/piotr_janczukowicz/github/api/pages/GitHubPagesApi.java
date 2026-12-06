package io.github.piotr_janczukowicz.github.api.pages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubPagesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_PAGES = PathTemplate.of("/repos/{owner}/{repo}/pages");
    private static final PathTemplate LIST_PAGES_BUILDS = PathTemplate.of("/repos/{owner}/{repo}/pages/builds");
    private static final PathTemplate GET_LATEST_PAGES_BUILD =
            PathTemplate.of("/repos/{owner}/{repo}/pages/builds/latest");
    private static final PathTemplate GET_PAGES_BUILD =
            PathTemplate.of("/repos/{owner}/{repo}/pages/builds/{build_id}");
    private static final PathTemplate CREATE_PAGES_DEPLOYMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pages/deployments");
    private static final PathTemplate GET_PAGES_DEPLOYMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pages/deployments/{pages_deployment_id}");
    private static final PathTemplate CANCEL_PAGES_DEPLOYMENT =
            PathTemplate.of("/repos/{owner}/{repo}/pages/deployments/{pages_deployment_id}/cancel");
    private static final PathTemplate GET_PAGES_HEALTH_CHECK = PathTemplate.of("/repos/{owner}/{repo}/pages/health");
    private static final JsonType<List<GitHubPageBuild>> PAGE_BUILD_LIST_TYPE = JsonTypes.listOf(GitHubPageBuild.class);
    private static final GitHubListSpec<GitHubPageBuild> PAGE_BUILD_SPEC = GitHubListSpec.pages(PAGE_BUILD_LIST_TYPE);

    public GitHubPagesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get pages ({@code GET /repos/{owner}/{repo}/pages}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPagesSite> getPages(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_PAGES, owner, repo), GitHubPagesSite.class);
    }

    /**
     * Create pages site ({@code POST /repos/{owner}/{repo}/pages}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPagesSite createPagesSite(
            final String owner, final String repo, final GitHubCreatePagesSitePayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_PAGES, owner, repo), payload), GitHubPagesSite.class);
    }

    /**
     * Update information about pages site ({@code PUT /repos/{owner}/{repo}/pages}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void updateInformationAboutPagesSite(
            final String owner, final String repo, final GitHubUpdatePagesSitePayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_PAGES, owner, repo), payload));
    }

    /**
     * Delete pages site ({@code DELETE /repos/{owner}/{repo}/pages}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePagesSite(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_PAGES, owner, repo));
    }

    /**
     * List pages builds ({@code GET /repos/{owner}/{repo}/pages/builds}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPageBuild> listPagesBuilds(final String owner, final String repo) throws IOException {
        return listPagesBuilds(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List pages builds ({@code GET /repos/{owner}/{repo}/pages/builds}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPageBuild> listPagesBuilds(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return list(LIST_PAGES_BUILDS, Map.of(), request, PAGE_BUILD_SPEC, owner, repo);
    }

    /**
     * Request pages build ({@code POST /repos/{owner}/{repo}/pages/builds}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPageBuildStatus requestPagesBuild(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(post(LIST_PAGES_BUILDS, owner, repo), GitHubPageBuildStatus.class);
    }

    /**
     * Get latest pages build ({@code GET /repos/{owner}/{repo}/pages/builds/latest}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPageBuild getLatestPagesBuild(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_LATEST_PAGES_BUILD, owner, repo), GitHubPageBuild.class);
    }

    /**
     * Get pages build ({@code GET /repos/{owner}/{repo}/pages/builds/{build_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param buildId the build id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPageBuild> getPagesBuild(final String owner, final String repo, final long buildId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_PAGES_BUILD, owner, repo, buildId), GitHubPageBuild.class);
    }

    /**
     * Create pages deployment ({@code POST /repos/{owner}/{repo}/pages/deployments}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPagesDeployment createPagesDeployment(
            final String owner, final String repo, final GitHubCreatePagesDeploymentPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_PAGES_DEPLOYMENT, owner, repo), payload), GitHubPagesDeployment.class);
    }

    /**
     * Get pages deployment ({@code GET /repos/{owner}/{repo}/pages/deployments/{pages_deployment_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pagesDeploymentId the pages deployment id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code pagesDeploymentId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPagesDeploymentStatusResponse> getPagesDeployment(
            final String owner, final String repo, final String pagesDeploymentId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(pagesDeploymentId, "pagesDeploymentId");
        return caller.find(
                get(GET_PAGES_DEPLOYMENT, owner, repo, pagesDeploymentId), GitHubPagesDeploymentStatusResponse.class);
    }

    /**
     * Cancel pages deployment ({@code POST /repos/{owner}/{repo}/pages/deployments/{pages_deployment_id}/cancel}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pagesDeploymentId the pages deployment id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code pagesDeploymentId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void cancelPagesDeployment(final String owner, final String repo, final String pagesDeploymentId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(pagesDeploymentId, "pagesDeploymentId");
        caller.send(post(CANCEL_PAGES_DEPLOYMENT, owner, repo, pagesDeploymentId));
    }

    /**
     * Get pages health check ({@code GET /repos/{owner}/{repo}/pages/health}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty while the answer is still being computed (HTTP 202) or has no data
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubPagesHealthCheck> getPagesHealthCheck(final String owner, final String repo)
            throws IOException {
        requireFlavor("repos/get-pages-health-check", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(
                get(GET_PAGES_HEALTH_CHECK, owner, repo),
                GitHubPagesHealthCheck.class,
                HttpStatus.ACCEPTED,
                HttpStatus.NO_CONTENT);
    }

    /**
     * Get pages health check ({@code GET /repos/{owner}/{repo}/pages/health}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public HttpComputed<GitHubPagesHealthCheck> getPagesHealthCheck(
            final String owner, final String repo, final HttpAcceptedPolling polling) throws IOException {
        requireFlavor("repos/get-pages-health-check", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(polling, "polling");
        return caller.awaitFetch(get(GET_PAGES_HEALTH_CHECK, owner, repo), GitHubPagesHealthCheck.class, polling);
    }
}
