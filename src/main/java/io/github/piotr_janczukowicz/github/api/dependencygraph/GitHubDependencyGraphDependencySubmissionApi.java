package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubDependencyGraphDependencySubmissionApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_REPOSITORY_SNAPSHOT =
            PathTemplate.of("/repos/{owner}/{repo}/dependency-graph/snapshots");

    public GitHubDependencyGraphDependencySubmissionApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create repository snapshot ({@code POST /repos/{owner}/{repo}/dependency-graph/snapshots}).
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
    public GitHubCreateRepositorySnapshotResponse createRepositorySnapshot(
            final String owner, final String repo, final GitHubCreateRepositorySnapshotPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_REPOSITORY_SNAPSHOT, owner, repo), payload),
                GitHubCreateRepositorySnapshotResponse.class);
    }
}
