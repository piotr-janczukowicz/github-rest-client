package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubGitBlobsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_BLOB = PathTemplate.of("/repos/{owner}/{repo}/git/blobs");
    private static final PathTemplate GET_BLOB = PathTemplate.of("/repos/{owner}/{repo}/git/blobs/{file_sha}");

    public GitHubGitBlobsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create blob ({@code POST /repos/{owner}/{repo}/git/blobs}).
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
    public GitHubShortBlob createBlob(final String owner, final String repo, final GitHubCreateBlobPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_BLOB, owner, repo), payload), GitHubShortBlob.class);
    }

    /**
     * Get blob ({@code GET /repos/{owner}/{repo}/git/blobs/{file_sha}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param fileSha the file sha
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code fileSha} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubBlob> getBlob(final String owner, final String repo, final String fileSha)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNotBlank(fileSha, "fileSha");
        return caller.find(get(GET_BLOB, owner, repo, fileSha), GitHubBlob.class);
    }
}
