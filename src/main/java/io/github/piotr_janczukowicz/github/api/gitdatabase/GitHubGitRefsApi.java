package io.github.piotr_janczukowicz.github.api.gitdatabase;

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

public final class GitHubGitRefsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REF = "ref";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_MATCHING_REFS =
            PathTemplate.of("/repos/{owner}/{repo}/git/matching-refs/{+ref}");
    private static final PathTemplate GET_REF = PathTemplate.of("/repos/{owner}/{repo}/git/ref/{+ref}");
    private static final PathTemplate CREATE_REF = PathTemplate.of("/repos/{owner}/{repo}/git/refs");
    private static final PathTemplate UPDATE_REF = PathTemplate.of("/repos/{owner}/{repo}/git/refs/{+ref}");
    private static final JsonType<List<GitHubGitRef>> GIT_REF_LIST_TYPE = JsonTypes.listOf(GitHubGitRef.class);

    public GitHubGitRefsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List matching refs ({@code GET /repos/{owner}/{repo}/git/matching-refs/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubGitRef> listMatchingRefs(final String owner, final String repo, final String ref)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return caller.fetch(get(LIST_MATCHING_REFS, owner, repo, ref), GIT_REF_LIST_TYPE);
    }

    /**
     * Get ref ({@code GET /repos/{owner}/{repo}/git/ref/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitRef> getRef(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        return caller.find(get(GET_REF, owner, repo, ref), GitHubGitRef.class);
    }

    /**
     * Create ref ({@code POST /repos/{owner}/{repo}/git/refs}).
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
    public GitHubGitRef createRef(final String owner, final String repo, final GitHubCreateRefPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(CREATE_REF, owner, repo), payload), GitHubGitRef.class);
    }

    /**
     * Update ref ({@code PATCH /repos/{owner}/{repo}/git/refs/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubGitRef updateRef(
            final String owner, final String repo, final String ref, final GitHubUpdateRefPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(patch(UPDATE_REF, owner, repo, ref), payload), GitHubGitRef.class);
    }

    /**
     * Delete ref ({@code DELETE /repos/{owner}/{repo}/git/refs/{ref}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ref the ref
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code ref} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRef(final String owner, final String repo, final String ref) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(ref, PARAM_REF);
        caller.send(delete(UPDATE_REF, owner, repo, ref));
    }
}
