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
import java.util.Map;

public final class GitHubCollaboratorsInvitationsApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_INVITATIONS = PathTemplate.of("/repos/{owner}/{repo}/invitations");
    private static final PathTemplate UPDATE_INVITATION =
            PathTemplate.of("/repos/{owner}/{repo}/invitations/{invitation_id}");
    private static final PathTemplate LIST_INVITATIONS_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/repository_invitations");
    private static final PathTemplate ACCEPT_INVITATION_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/repository_invitations/{invitation_id}");
    private static final JsonType<List<GitHubRepositoryInvitation>> REPOSITORY_INVITATION_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryInvitation.class);
    private static final GitHubListSpec<GitHubRepositoryInvitation> REPOSITORY_INVITATION_SPEC =
            GitHubListSpec.pages(REPOSITORY_INVITATION_LIST_TYPE);

    public GitHubCollaboratorsInvitationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List invitations ({@code GET /repos/{owner}/{repo}/invitations}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryInvitation> listInvitations(final String owner, final String repo)
            throws IOException {
        return listInvitations(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List invitations ({@code GET /repos/{owner}/{repo}/invitations}).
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
    public GitHubPage<GitHubRepositoryInvitation> listInvitations(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, "request");
        return pageList(LIST_INVITATIONS, Map.of(), request, REPOSITORY_INVITATION_SPEC, owner, repo);
    }

    /**
     * Update invitation ({@code PATCH /repos/{owner}/{repo}/invitations/{invitation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param invitationId the invitation_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryInvitation updateInvitation(
            final String owner,
            final String repo,
            final long invitationId,
            final GitHubUpdateRepositoryInvitationPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(UPDATE_INVITATION, owner, repo, invitationId), payload),
                GitHubRepositoryInvitation.class);
    }

    /**
     * Update invitation ({@code PATCH /repos/{owner}/{repo}/invitations/{invitation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param invitationId the invitation_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryInvitation updateInvitation(final String owner, final String repo, final long invitationId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(patch(UPDATE_INVITATION, owner, repo, invitationId), GitHubRepositoryInvitation.class);
    }

    /**
     * Delete invitation ({@code DELETE /repos/{owner}/{repo}/invitations/{invitation_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param invitationId the invitation_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteInvitation(final String owner, final String repo, final long invitationId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(UPDATE_INVITATION, owner, repo, invitationId));
    }

    /**
     * List invitations for authenticated user ({@code GET /user/repository_invitations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryInvitation> listInvitationsForAuthenticatedUser() throws IOException {
        return listInvitationsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List invitations for authenticated user ({@code GET /user/repository_invitations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryInvitation> listInvitationsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, "request");
        return pageList(LIST_INVITATIONS_FOR_AUTHENTICATED_USER, Map.of(), request, REPOSITORY_INVITATION_SPEC);
    }

    /**
     * Accept invitation for authenticated user ({@code PATCH /user/repository_invitations/{invitation_id}}).
     *
     * @param invitationId the invitation_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void acceptInvitationForAuthenticatedUser(final long invitationId) throws IOException {
        caller.send(patch(ACCEPT_INVITATION_FOR_AUTHENTICATED_USER, invitationId));
    }

    /**
     * Decline invitation for authenticated user ({@code DELETE /user/repository_invitations/{invitation_id}}).
     *
     * @param invitationId the invitation_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void declineInvitationForAuthenticatedUser(final long invitationId) throws IOException {
        caller.send(delete(ACCEPT_INVITATION_FOR_AUTHENTICATED_USER, invitationId));
    }
}
