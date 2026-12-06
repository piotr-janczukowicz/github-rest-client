package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubPullRequestsAgentMergeApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_AGENT_MERGE_ENROLLMENT =
            PathTemplate.of("/agents/repos/{owner}/{repo}/pulls/{pull_number}/agent-merge");

    public GitHubPullRequestsAgentMergeApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get agent merge enrollment ({@code GET /agents/repos/{owner}/{repo}/pulls/{pull_number}/agent-merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubGetAgentMergeEnrollmentResponse> getAgentMergeEnrollment(
            final String owner, final String repo, final long pullNumber) throws IOException {
        requireFlavor("agent-merge/get-agent-merge-enrollment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_AGENT_MERGE_ENROLLMENT, owner, repo, pullNumber), GitHubGetAgentMergeEnrollmentResponse.class);
    }

    /**
     * Put agent merge enrollment ({@code PUT /agents/repos/{owner}/{repo}/pulls/{pull_number}/agent-merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPutAgentMergeEnrollmentResponse putAgentMergeEnrollment(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubPutAgentMergeEnrollmentPayload payload)
            throws IOException {
        requireFlavor("agent-merge/put-agent-merge-enrollment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_AGENT_MERGE_ENROLLMENT, owner, repo, pullNumber), payload),
                GitHubPutAgentMergeEnrollmentResponse.class);
    }

    /**
     * Delete agent merge enrollment ({@code DELETE /agents/repos/{owner}/{repo}/pulls/{pull_number}/agent-merge}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param pullNumber the pull number
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteAgentMergeEnrollment(final String owner, final String repo, final long pullNumber)
            throws IOException {
        requireFlavor("agent-merge/delete-agent-merge-enrollment", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_AGENT_MERGE_ENROLLMENT, owner, repo, pullNumber));
    }
}
