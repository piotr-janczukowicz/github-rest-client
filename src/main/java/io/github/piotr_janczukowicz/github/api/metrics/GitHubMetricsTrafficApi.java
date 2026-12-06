package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubMetricsTrafficApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_CLONES = PathTemplate.of("/repos/{owner}/{repo}/traffic/clones");
    private static final PathTemplate GET_TOP_PATHS = PathTemplate.of("/repos/{owner}/{repo}/traffic/popular/paths");
    private static final PathTemplate GET_TOP_REFERRERS =
            PathTemplate.of("/repos/{owner}/{repo}/traffic/popular/referrers");
    private static final PathTemplate GET_VIEWS = PathTemplate.of("/repos/{owner}/{repo}/traffic/views");
    private static final JsonType<List<GitHubContentTraffic>> CONTENT_TRAFFIC_LIST_TYPE =
            JsonTypes.listOf(GitHubContentTraffic.class);
    private static final JsonType<List<GitHubReferrerTraffic>> REFERRER_TRAFFIC_LIST_TYPE =
            JsonTypes.listOf(GitHubReferrerTraffic.class);

    public GitHubMetricsTrafficApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get clones ({@code GET /repos/{owner}/{repo}/traffic/clones}).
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
    public GitHubCloneTraffic getClones(final String owner, final String repo) throws IOException {
        return getClones(owner, repo, GitHubGetClonesFilter.empty());
    }

    /**
     * Get clones ({@code GET /repos/{owner}/{repo}/traffic/clones}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCloneTraffic getClones(final String owner, final String repo, final GitHubGetClonesFilter filter)
            throws IOException {
        requireFlavor("repos/get-clones", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(GET_CLONES, owner, repo).withQuery(filter.toQueryParameters()), GitHubCloneTraffic.class);
    }

    /**
     * Get top paths ({@code GET /repos/{owner}/{repo}/traffic/popular/paths}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubContentTraffic> getTopPaths(final String owner, final String repo) throws IOException {
        requireFlavor("repos/get-top-paths", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_TOP_PATHS, owner, repo), CONTENT_TRAFFIC_LIST_TYPE);
    }

    /**
     * Get top referrers ({@code GET /repos/{owner}/{repo}/traffic/popular/referrers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubReferrerTraffic> getTopReferrers(final String owner, final String repo) throws IOException {
        requireFlavor("repos/get-top-referrers", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_TOP_REFERRERS, owner, repo), REFERRER_TRAFFIC_LIST_TYPE);
    }

    /**
     * Get views ({@code GET /repos/{owner}/{repo}/traffic/views}).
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
    public GitHubViewTraffic getViews(final String owner, final String repo) throws IOException {
        return getViews(owner, repo, GitHubGetClonesFilter.empty());
    }

    /**
     * Get views ({@code GET /repos/{owner}/{repo}/traffic/views}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubViewTraffic getViews(final String owner, final String repo, final GitHubGetClonesFilter filter)
            throws IOException {
        requireFlavor("repos/get-views", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        return caller.fetch(get(GET_VIEWS, owner, repo).withQuery(filter.toQueryParameters()), GitHubViewTraffic.class);
    }
}
