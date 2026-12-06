package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubGitCommitsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_COMMIT = PathTemplate.of("/repos/{owner}/{repo}/git/commits");
    private static final PathTemplate GET_COMMIT = PathTemplate.of("/repos/{owner}/{repo}/git/commits/{+commit_sha}");

    public GitHubGitCommitsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create commit ({@code POST /repos/{owner}/{repo}/git/commits}).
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
    public GitHubGitCommit createCommit(final String owner, final String repo, final GitHubCreateCommitPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_COMMIT, owner, repo), payload), GitHubGitCommit.class);
    }

    /**
     * Get commit ({@code GET /repos/{owner}/{repo}/git/commits/{commit_sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param commitSha the commit sha
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code commitSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitCommit> getCommit(final String owner, final String repo, final String commitSha)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(commitSha, "commitSha");
        return caller.find(get(GET_COMMIT, owner, repo, commitSha), GitHubGitCommit.class);
    }
}
