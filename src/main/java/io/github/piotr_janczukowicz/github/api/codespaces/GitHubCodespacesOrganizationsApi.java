package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

public final class GitHubCodespacesOrganizationsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_IN_ORGANIZATION = PathTemplate.of("/orgs/{org}/codespaces");
    private static final PathTemplate SET_CODESPACES_ACCESS = PathTemplate.of("/orgs/{org}/codespaces/access");
    private static final PathTemplate SET_CODESPACES_ACCESS_USERS =
            PathTemplate.of("/orgs/{org}/codespaces/access/selected_users");
    private static final PathTemplate GET_CODESPACES_FOR_USER_IN_ORG =
            PathTemplate.of("/orgs/{org}/members/{username}/codespaces");
    private static final PathTemplate DELETE_FROM_ORGANIZATION =
            PathTemplate.of("/orgs/{org}/members/{username}/codespaces/{codespace_name}");
    private static final PathTemplate STOP_IN_ORGANIZATION =
            PathTemplate.of("/orgs/{org}/members/{username}/codespaces/{codespace_name}/stop");
    private static final GitHubListSpec<GitHubCodespace> CODESPACES_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubCodespacesPage.class,
            GitHubCodespacesPage::codespaces,
            GitHubCodespacesPage::totalCount);

    public GitHubCodespacesOrganizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List in organization ({@code GET /orgs/{org}/codespaces}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listInOrganization(final String org) throws IOException {
        return listInOrganization(org, GitHubPageRequest.byPage());
    }

    /**
     * List in organization ({@code GET /orgs/{org}/codespaces}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listInOrganization(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("codespaces/list-in-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_IN_ORGANIZATION, Map.of(), request, CODESPACES_PAGE_SPEC, org);
    }

    /**
     * Set codespaces access ({@code PUT /orgs/{org}/codespaces/access}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated
    public void setCodespacesAccess(final String org, final GitHubSetCodespacesAccessPayload payload)
            throws IOException {
        requireFlavor("codespaces/set-codespaces-access", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(SET_CODESPACES_ACCESS, org), payload));
    }

    /**
     * Set codespaces access users ({@code POST /orgs/{org}/codespaces/access/selected_users}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated
    public void setCodespacesAccessUsers(final String org, final GitHubSetCodespacesAccessUsersPayload payload)
            throws IOException {
        requireFlavor("codespaces/set-codespaces-access-users", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(SET_CODESPACES_ACCESS_USERS, org), payload));
    }

    /**
     * Delete codespaces access users ({@code DELETE /orgs/{org}/codespaces/access/selected_users}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     * @deprecated Deprecated in the API description.
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    @Deprecated
    public void deleteCodespacesAccessUsers(final String org, final GitHubDeleteCodespacesAccessUsersPayload payload)
            throws IOException {
        requireFlavor("codespaces/delete-codespaces-access-users", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(delete(SET_CODESPACES_ACCESS_USERS, org), payload));
    }

    /**
     * Get codespaces for user in org ({@code GET /orgs/{org}/members/{username}/codespaces}).
     *
     * @param org the org
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> getCodespacesForUserInOrg(final String org, final String username)
            throws IOException {
        return getCodespacesForUserInOrg(org, username, GitHubPageRequest.byPage());
    }

    /**
     * Get codespaces for user in org ({@code GET /orgs/{org}/members/{username}/codespaces}).
     *
     * @param org the org
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> getCodespacesForUserInOrg(
            final String org, final String username, final GitHubPageRequest request) throws IOException {
        requireFlavor("codespaces/get-codespaces-for-user-in-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, "request");
        return list(GET_CODESPACES_FOR_USER_IN_ORG, Map.of(), request, CODESPACES_PAGE_SPEC, org, username);
    }

    /**
     * Delete from organization ({@code DELETE /orgs/{org}/members/{username}/codespaces/{codespace_name}}).
     *
     * @param org the org
     * @param username the username
     * @param codespaceName the codespace name
     * @throws IllegalArgumentException if {@code org}, {@code username} or {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteFromOrganization(final String org, final String username, final String codespaceName)
            throws IOException {
        requireFlavor("codespaces/delete-from-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(codespaceName, "codespaceName");
        caller.send(delete(DELETE_FROM_ORGANIZATION, org, username, codespaceName));
    }

    /**
     * Stop in organization ({@code POST /orgs/{org}/members/{username}/codespaces/{codespace_name}/stop}).
     *
     * @param org the org
     * @param username the username
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code org}, {@code username} or {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace stopInOrganization(final String org, final String username, final String codespaceName)
            throws IOException {
        requireFlavor("codespaces/stop-in-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNotBlank(codespaceName, "codespaceName");
        return caller.fetch(post(STOP_IN_ORGANIZATION, org, username, codespaceName), GitHubCodespace.class);
    }
}
