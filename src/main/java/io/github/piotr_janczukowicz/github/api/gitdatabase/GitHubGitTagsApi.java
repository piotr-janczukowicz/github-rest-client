package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubGitTagsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_TAG = PathTemplate.of("/repos/{owner}/{repo}/git/tags");
    private static final PathTemplate GET_TAG = PathTemplate.of("/repos/{owner}/{repo}/git/tags/{tag_sha}");

    public GitHubGitTagsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create tag ({@code POST /repos/{owner}/{repo}/git/tags}).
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
    public GitHubGitTag createTag(final String owner, final String repo, final GitHubCreateTagPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_TAG, owner, repo), payload), GitHubGitTag.class);
    }

    /**
     * Get tag ({@code GET /repos/{owner}/{repo}/git/tags/{tag_sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param tagSha the tag_sha
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code tagSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitTag> getTag(final String owner, final String repo, final String tagSha)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(tagSha, "tagSha");
        return caller.find(get(GET_TAG, owner, repo, tagSha), GitHubGitTag.class);
    }
}
