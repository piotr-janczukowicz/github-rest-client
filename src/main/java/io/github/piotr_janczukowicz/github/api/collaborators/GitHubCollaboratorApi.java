package io.github.piotr_janczukowicz.github.api.collaborators;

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
import java.util.Optional;

public final class GitHubCollaboratorApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_COLLABORATORS = PathTemplate.of("/repos/{owner}/{repo}/collaborators");
    private static final PathTemplate CHECK_COLLABORATOR =
            PathTemplate.of("/repos/{owner}/{repo}/collaborators/{username}");
    private static final PathTemplate GET_COLLABORATOR_PERMISSION_LEVEL =
            PathTemplate.of("/repos/{owner}/{repo}/collaborators/{username}/permission");
    private static final JsonType<List<GitHubCollaborator>> COLLABORATOR_LIST_TYPE =
            JsonTypes.listOf(GitHubCollaborator.class);
    private static final GitHubListSpec<GitHubCollaborator> COLLABORATOR_SPEC =
            GitHubListSpec.pages(COLLABORATOR_LIST_TYPE);

    public GitHubCollaboratorApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List collaborators ({@code GET /repos/{owner}/{repo}/collaborators}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCollaborator> listCollaborators(final String owner, final String repo) throws IOException {
        return listCollaborators(owner, repo, GitHubListCollaboratorsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List collaborators ({@code GET /repos/{owner}/{repo}/collaborators}).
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
    public GitHubPage<GitHubCollaborator> listCollaborators(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listCollaborators(owner, repo, GitHubListCollaboratorsFilter.empty(), request);
    }

    /**
     * List collaborators ({@code GET /repos/{owner}/{repo}/collaborators}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCollaborator> listCollaborators(
            final String owner, final String repo, final GitHubListCollaboratorsFilter filter) throws IOException {
        return listCollaborators(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List collaborators ({@code GET /repos/{owner}/{repo}/collaborators}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubCollaborator> listCollaborators(
            final String owner,
            final String repo,
            final GitHubListCollaboratorsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_COLLABORATORS, filter.toQueryParameters(), request, COLLABORATOR_SPEC, owner, repo);
    }

    /**
     * Check collaborator ({@code GET /repos/{owner}/{repo}/collaborators/{username}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param username the username
     * @return whether the resource exists
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public boolean checkCollaborator(final String owner, final String repo, final String username) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.exists(get(CHECK_COLLABORATOR, owner, repo, username));
    }

    /**
     * Add collaborator ({@code PUT /repos/{owner}/{repo}/collaborators/{username}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param username the username
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryInvitation> addCollaborator(
            final String owner, final String repo, final String username, final GitHubAddCollaboratorPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        return caller.fetchOptional(
                caller.json(put(CHECK_COLLABORATOR, owner, repo, username), payload), GitHubRepositoryInvitation.class);
    }

    /**
     * Add collaborator ({@code PUT /repos/{owner}/{repo}/collaborators/{username}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param username the username
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryInvitation> addCollaborator(
            final String owner, final String repo, final String username) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetchOptional(put(CHECK_COLLABORATOR, owner, repo, username), GitHubRepositoryInvitation.class);
    }

    /**
     * Remove collaborator ({@code DELETE /repos/{owner}/{repo}/collaborators/{username}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param username the username
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeCollaborator(final String owner, final String repo, final String username) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CHECK_COLLABORATOR, owner, repo, username));
    }

    /**
     * Get collaborator permission level ({@code GET /repos/{owner}/{repo}/collaborators/{username}/permission}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryCollaboratorPermission> getCollaboratorPermissionLevel(
            final String owner, final String repo, final String username) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(
                get(GET_COLLABORATOR_PERMISSION_LEVEL, owner, repo, username),
                GitHubRepositoryCollaboratorPermission.class);
    }
}
