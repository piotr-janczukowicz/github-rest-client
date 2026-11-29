package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubDependencyGraphDependencyReviewApi extends GitHubResourceApi {
    private static final PathTemplate DIFF_RANGE =
            PathTemplate.of("/repos/{owner}/{repo}/dependency-graph/compare/{basehead}");
    private static final JsonType<List<GitHubDependencyGraphDiffEntry>> DEPENDENCY_GRAPH_DIFF_ENTRY_LIST_TYPE =
            JsonTypes.listOf(GitHubDependencyGraphDiffEntry.class);

    public GitHubDependencyGraphDependencyReviewApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Diff range ({@code GET /repos/{owner}/{repo}/dependency-graph/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubDependencyGraphDiffEntry> diffRange(final String owner, final String repo, final String basehead)
            throws IOException {
        return diffRange(owner, repo, basehead, GitHubDiffRangeFilter.empty());
    }

    /**
     * Diff range ({@code GET /repos/{owner}/{repo}/dependency-graph/compare/{basehead}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param basehead the basehead
     * @param filter the optional query parameters
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code basehead} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubDependencyGraphDiffEntry> diffRange(
            final String owner, final String repo, final String basehead, final GitHubDiffRangeFilter filter)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(basehead, "basehead");
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(DIFF_RANGE, owner, repo, basehead).withQuery(filter.toQueryParameters()),
                DEPENDENCY_GRAPH_DIFF_ENTRY_LIST_TYPE);
    }
}
