package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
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

public final class GitHubOrganizationsOutsideCollaboratorsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_OUTSIDE_COLLABORATORS = PathTemplate.of("/orgs/{org}/outside_collaborators");
    private static final PathTemplate CONVERT_MEMBER_TO_OUTSIDE_COLLABORATOR =
            PathTemplate.of("/orgs/{org}/outside_collaborators/{username}");
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);
    private static final GitHubListSpec<GitHubSimpleUser> SIMPLE_USER_SPEC =
            GitHubListSpec.pages(SIMPLE_USER_LIST_TYPE);

    public GitHubOrganizationsOutsideCollaboratorsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List outside collaborators ({@code GET /orgs/{org}/outside_collaborators}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listOutsideCollaborators(final String org) throws IOException {
        return listOutsideCollaborators(
                org, GitHubOrganizationsOutsideCollaboratorsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List outside collaborators ({@code GET /orgs/{org}/outside_collaborators}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listOutsideCollaborators(final String org, final GitHubPageRequest request)
            throws IOException {
        return listOutsideCollaborators(org, GitHubOrganizationsOutsideCollaboratorsFilter.empty(), request);
    }

    /**
     * List outside collaborators ({@code GET /orgs/{org}/outside_collaborators}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listOutsideCollaborators(
            final String org, final GitHubOrganizationsOutsideCollaboratorsFilter filter) throws IOException {
        return listOutsideCollaborators(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List outside collaborators ({@code GET /orgs/{org}/outside_collaborators}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubSimpleUser> listOutsideCollaborators(
            final String org,
            final GitHubOrganizationsOutsideCollaboratorsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_OUTSIDE_COLLABORATORS, filter.toQueryParameters(), request, SIMPLE_USER_SPEC, org);
    }

    /**
     * Convert member to outside collaborator ({@code PUT /orgs/{org}/outside_collaborators/{username}}).
     *
     * @param org the org
     * @param username the username
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void convertMemberToOutsideCollaborator(
            final String org, final String username, final GitHubConvertMemberToOutsideCollaboratorPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        caller.send(caller.json(put(CONVERT_MEMBER_TO_OUTSIDE_COLLABORATOR, org, username), payload));
    }

    /**
     * Convert member to outside collaborator ({@code PUT /orgs/{org}/outside_collaborators/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void convertMemberToOutsideCollaborator(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(put(CONVERT_MEMBER_TO_OUTSIDE_COLLABORATOR, org, username));
    }

    /**
     * Remove outside collaborator ({@code DELETE /orgs/{org}/outside_collaborators/{username}}).
     *
     * @param org the org
     * @param username the username
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeOutsideCollaborator(final String org, final String username) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(CONVERT_MEMBER_TO_OUTSIDE_COLLABORATOR, org, username));
    }
}
