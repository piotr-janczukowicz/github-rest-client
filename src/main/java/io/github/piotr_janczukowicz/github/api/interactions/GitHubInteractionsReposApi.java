package io.github.piotr_janczukowicz.github.api.interactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubInteractionsReposApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_RESTRICTIONS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/interaction-limits");
    private static final PathTemplate GET_PULL_REQUEST_BYPASS_LIST_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/interaction-limits/pulls/bypass-list");
    private static final PathTemplate GET_PULL_REQUEST_CREATION_CAP_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/interaction-limits/pulls/creation-cap");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);

    public GitHubInteractionsReposApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get restrictions for repo ({@code GET /repos/{owner}/{repo}/interaction-limits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource, or empty when GitHub answers with the empty object
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubInteractionLimitResponse> getRestrictionsForRepo(final String owner, final String repo)
            throws IOException {
        requireFlavor("interactions/get-restrictions-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetchExcept(get(GET_RESTRICTIONS_FOR_REPO, owner, repo), GitHubInteractionLimitResponse.class);
    }

    /**
     * Set restrictions for repo ({@code PUT /repos/{owner}/{repo}/interaction-limits}).
     *
     * @param owner the owner
     * @param repo the repo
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
    @SuppressWarnings("PMD.LinguisticNaming")
    public GitHubInteractionLimitResponse setRestrictionsForRepo(
            final String owner, final String repo, final GitHubInteractionLimit payload) throws IOException {
        requireFlavor("interactions/set-restrictions-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_RESTRICTIONS_FOR_REPO, owner, repo), payload),
                GitHubInteractionLimitResponse.class);
    }

    /**
     * Remove restrictions for repo ({@code DELETE /repos/{owner}/{repo}/interaction-limits}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeRestrictionsForRepo(final String owner, final String repo) throws IOException {
        requireFlavor("interactions/remove-restrictions-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_RESTRICTIONS_FOR_REPO, owner, repo));
    }

    /**
     * Get pull request bypass list for repo ({@code GET /repos/{owner}/{repo}/interaction-limits/pulls/bypass-list}).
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
    public List<GitHubSimpleUser> getPullRequestBypassListForRepo(final String owner, final String repo)
            throws IOException {
        requireFlavor("interactions/get-pull-request-bypass-list-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_PULL_REQUEST_BYPASS_LIST_FOR_REPO, owner, repo), SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Set pull request bypass list for repo ({@code PUT /repos/{owner}/{repo}/interaction-limits/pulls/bypass-list}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setPullRequestBypassListForRepo(
            final String owner, final String repo, final GitHubInteractionLimitPullRequestBypassList payload)
            throws IOException {
        requireFlavor("interactions/set-pull-request-bypass-list-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_PULL_REQUEST_BYPASS_LIST_FOR_REPO, owner, repo), payload));
    }

    /**
     * Remove pull request bypass list for repo ({@code DELETE
     * /repos/{owner}/{repo}/interaction-limits/pulls/bypass-list}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removePullRequestBypassListForRepo(
            final String owner, final String repo, final GitHubInteractionLimitPullRequestBypassList payload)
            throws IOException {
        requireFlavor("interactions/remove-pull-request-bypass-list-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(GET_PULL_REQUEST_BYPASS_LIST_FOR_REPO, owner, repo), payload));
    }

    /**
     * Get pull request creation cap for repo ({@code GET /repos/{owner}/{repo}/interaction-limits/pulls/creation-cap}).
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
    public GitHubPullRequestCreationCap getPullRequestCreationCapForRepo(final String owner, final String repo)
            throws IOException {
        requireFlavor("interactions/get-pull-request-creation-cap-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_PULL_REQUEST_CREATION_CAP_FOR_REPO, owner, repo), GitHubPullRequestCreationCap.class);
    }

    /**
     * Update pull request creation cap for repo ({@code PATCH
     * /repos/{owner}/{repo}/interaction-limits/pulls/creation-cap}).
     *
     * @param owner the owner
     * @param repo the repo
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
    public GitHubPullRequestCreationCap updatePullRequestCreationCapForRepo(
            final String owner, final String repo, final GitHubUpdatePullRequestCreationCapForOrgPayload payload)
            throws IOException {
        requireFlavor("interactions/update-pull-request-creation-cap-for-repo", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_PULL_REQUEST_CREATION_CAP_FOR_REPO, owner, repo), payload),
                GitHubPullRequestCreationCap.class);
    }
}
