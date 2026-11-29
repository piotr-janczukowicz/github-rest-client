package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubGitTreesApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_TREE = PathTemplate.of("/repos/{owner}/{repo}/git/trees");
    private static final PathTemplate GET_TREE = PathTemplate.of("/repos/{owner}/{repo}/git/trees/{+tree_sha}");

    public GitHubGitTreesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create tree ({@code POST /repos/{owner}/{repo}/git/trees}).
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
    public GitHubGitTree createTree(final String owner, final String repo, final GitHubCreateTreePayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_TREE, owner, repo), payload), GitHubGitTree.class);
    }

    /**
     * Get tree ({@code GET /repos/{owner}/{repo}/git/trees/{tree_sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param treeSha the tree_sha
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code treeSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitTree> getTree(final String owner, final String repo, final String treeSha)
            throws IOException {
        return getTree(owner, repo, treeSha, GitHubGetTreeFilter.empty());
    }

    /**
     * Get tree ({@code GET /repos/{owner}/{repo}/git/trees/{tree_sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param treeSha the tree_sha
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code treeSha} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitTree> getTree(
            final String owner, final String repo, final String treeSha, final GitHubGetTreeFilter filter)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(treeSha, "treeSha");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_TREE, owner, repo, treeSha).withQuery(filter.toQueryParameters()), GitHubGitTree.class);
    }
}
