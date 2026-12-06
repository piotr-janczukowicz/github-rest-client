package io.github.piotr_janczukowicz.github.api.repositories;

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
import java.util.Optional;

public final class GitHubRepositoriesAutolinksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_AUTOLINKS = PathTemplate.of("/repos/{owner}/{repo}/autolinks");
    private static final PathTemplate GET_AUTOLINK = PathTemplate.of("/repos/{owner}/{repo}/autolinks/{autolink_id}");
    private static final JsonType<List<GitHubAutolink>> AUTOLINK_LIST_TYPE = JsonTypes.listOf(GitHubAutolink.class);

    public GitHubRepositoriesAutolinksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List autolinks ({@code GET /repos/{owner}/{repo}/autolinks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubAutolink> listAutolinks(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(LIST_AUTOLINKS, owner, repo), AUTOLINK_LIST_TYPE);
    }

    /**
     * Create autolink ({@code POST /repos/{owner}/{repo}/autolinks}).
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
    public GitHubAutolink createAutolink(
            final String owner, final String repo, final GitHubCreateAutolinkPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(LIST_AUTOLINKS, owner, repo), payload), GitHubAutolink.class);
    }

    /**
     * Get autolink ({@code GET /repos/{owner}/{repo}/autolinks/{autolink_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param autolinkId the autolink id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubAutolink> getAutolink(final String owner, final String repo, final long autolinkId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_AUTOLINK, owner, repo, autolinkId), GitHubAutolink.class);
    }

    /**
     * Delete autolink ({@code DELETE /repos/{owner}/{repo}/autolinks/{autolink_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param autolinkId the autolink id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteAutolink(final String owner, final String repo, final long autolinkId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_AUTOLINK, owner, repo, autolinkId));
    }
}
