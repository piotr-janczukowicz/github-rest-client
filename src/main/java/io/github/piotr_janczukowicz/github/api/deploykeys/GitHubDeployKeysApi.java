package io.github.piotr_janczukowicz.github.api.deploykeys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubDeployKeysApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DEPLOY_KEYS = PathTemplate.of("/repos/{owner}/{repo}/keys");
    private static final PathTemplate GET_DEPLOY_KEY = PathTemplate.of("/repos/{owner}/{repo}/keys/{key_id}");
    private static final JsonType<List<GitHubDeployKey>> DEPLOY_KEY_LIST_TYPE = JsonTypes.listOf(GitHubDeployKey.class);
    private static final GitHubListSpec<GitHubDeployKey> DEPLOY_KEY_SPEC = GitHubListSpec.pages(DEPLOY_KEY_LIST_TYPE);

    public GitHubDeployKeysApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List deploy keys ({@code GET /repos/{owner}/{repo}/keys}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeployKey> listDeployKeys(final String owner, final String repo) throws IOException {
        return listDeployKeys(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List deploy keys ({@code GET /repos/{owner}/{repo}/keys}).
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
    public GitHubPage<GitHubDeployKey> listDeployKeys(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_DEPLOY_KEYS, Map.of(), request, DEPLOY_KEY_SPEC, owner, repo);
    }

    /**
     * Create deploy key ({@code POST /repos/{owner}/{repo}/keys}).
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
    public GitHubDeployKey createDeployKey(
            final String owner, final String repo, final GitHubCreateDeployKeyPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_DEPLOY_KEYS, owner, repo), payload), GitHubDeployKey.class);
    }

    /**
     * Get deploy key ({@code GET /repos/{owner}/{repo}/keys/{key_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param keyId the key_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeployKey> getDeployKey(final String owner, final String repo, final long keyId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_DEPLOY_KEY, owner, repo, keyId), GitHubDeployKey.class);
    }

    /**
     * Delete deploy key ({@code DELETE /repos/{owner}/{repo}/keys/{key_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param keyId the key_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteDeployKey(final String owner, final String repo, final long keyId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_DEPLOY_KEY, owner, repo, keyId));
    }
}
