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
import java.util.Optional;
import java.util.Set;

public final class GitHubCodespaceApi extends GitHubResourceApi {
    private static final String PARAM_CODESPACENAME = "codespaceName";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_IN_REPOSITORY_FOR_AUTHENTICATED_USE =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces");
    private static final PathTemplate LIST_DEVCONTAINERS_IN_REPOSITORY_FOR_AUT =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/devcontainers");
    private static final PathTemplate PRE_FLIGHT_WITH_REPO_FOR_AUTHENTICATED_U =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/new");
    private static final PathTemplate CHECK_PERMISSIONS_FOR_DEVCONTAINER =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/permissions_check");
    private static final PathTemplate CREATE_WITH_PR_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/repos/{owner}/{repo}/pulls/{pull_number}/codespaces");
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/codespaces");
    private static final PathTemplate GET_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/codespaces/{codespace_name}");
    private static final PathTemplate EXPORT_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/{codespace_name}/exports");
    private static final PathTemplate GET_EXPORT_DETAILS_FOR_AUTHENTICATED_USE =
            PathTemplate.of("/user/codespaces/{codespace_name}/exports/{export_id}");
    private static final PathTemplate PUBLISH_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/{codespace_name}/publish");
    private static final PathTemplate START_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/{codespace_name}/start");
    private static final PathTemplate STOP_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/codespaces/{codespace_name}/stop");
    private static final GitHubListSpec<GitHubCodespace> CODESPACES_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubCodespacesPage.class,
            GitHubCodespacesPage::codespaces,
            GitHubCodespacesPage::totalCount);
    private static final GitHubListSpec<GitHubDevcontainer> DEVCONTAINERS_PAGE_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubDevcontainersPage.class,
            GitHubDevcontainersPage::devcontainers,
            GitHubDevcontainersPage::totalCount);

    public GitHubCodespaceApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List in repository for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listInRepositoryForAuthenticatedUser(final String owner, final String repo)
            throws IOException {
        return listInRepositoryForAuthenticatedUser(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List in repository for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listInRepositoryForAuthenticatedUser(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor("codespaces/list-in-repository-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_IN_REPOSITORY_FOR_AUTHENTICATED_USE, Map.of(), request, CODESPACES_PAGE_SPEC, owner, repo);
    }

    /**
     * Create with repo for authenticated user ({@code POST /repos/{owner}/{repo}/codespaces}).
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
    public GitHubCodespace createWithRepoForAuthenticatedUser(
            final String owner,
            final String repo,
            final GitHubCreateCodespaceWithRepoForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor("codespaces/create-with-repo-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_IN_REPOSITORY_FOR_AUTHENTICATED_USE, owner, repo), payload),
                GitHubCodespace.class);
    }

    /**
     * List devcontainers in repository for authenticated user ({@code GET
     * /repos/{owner}/{repo}/codespaces/devcontainers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubDevcontainer> listDevcontainersInRepositoryForAuthenticatedUser(
            final String owner, final String repo) throws IOException {
        return listDevcontainersInRepositoryForAuthenticatedUser(owner, repo, GitHubPageRequest.byPage());
    }

    /**
     * List devcontainers in repository for authenticated user ({@code GET
     * /repos/{owner}/{repo}/codespaces/devcontainers}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubDevcontainer> listDevcontainersInRepositoryForAuthenticatedUser(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "codespaces/list-devcontainers-in-repository-for-authenticated-user",
                GitHubFlavor.CLOUD,
                GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_DEVCONTAINERS_IN_REPOSITORY_FOR_AUT, Map.of(), request, DEVCONTAINERS_PAGE_SPEC, owner, repo);
    }

    /**
     * Pre flight with repo for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces/new}).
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
    public GitHubPreFlightWithRepoForAuthenticatedUserResponse preFlightWithRepoForAuthenticatedUser(
            final String owner, final String repo) throws IOException {
        return preFlightWithRepoForAuthenticatedUser(
                owner, repo, GitHubPreFlightWithRepoForAuthenticatedUserFilter.empty());
    }

    /**
     * Pre flight with repo for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces/new}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPreFlightWithRepoForAuthenticatedUserResponse preFlightWithRepoForAuthenticatedUser(
            final String owner, final String repo, final GitHubPreFlightWithRepoForAuthenticatedUserFilter filter)
            throws IOException {
        requireFlavor("codespaces/pre-flight-with-repo-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(PRE_FLIGHT_WITH_REPO_FOR_AUTHENTICATED_U, owner, repo).withQuery(filter.toQueryParameters()),
                GitHubPreFlightWithRepoForAuthenticatedUserResponse.class);
    }

    /**
     * Check permissions for devcontainer ({@code GET /repos/{owner}/{repo}/codespaces/permissions_check}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespacesPermissionsCheckForDevcontainer checkPermissionsForDevcontainer(
            final String owner, final String repo, final GitHubCheckPermissionsForDevcontainerFilter filter)
            throws IOException {
        requireFlavor("codespaces/check-permissions-for-devcontainer", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(CHECK_PERMISSIONS_FOR_DEVCONTAINER, owner, repo).withQuery(filter.toQueryParameters()),
                GitHubCodespacesPermissionsCheckForDevcontainer.class);
    }

    /**
     * Create with pr for authenticated user ({@code POST /repos/{owner}/{repo}/pulls/{pull_number}/codespaces}).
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
    public GitHubCodespace createWithPrForAuthenticatedUser(
            final String owner,
            final String repo,
            final long pullNumber,
            final GitHubCreateCodespaceWithPrForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor("codespaces/create-with-pr-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_WITH_PR_FOR_AUTHENTICATED_USER, owner, repo, pullNumber), payload),
                GitHubCodespace.class);
    }

    /**
     * List for authenticated user ({@code GET /user/codespaces}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(
                GitHubListCodespacesForAuthenticatedUserFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/codespaces}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listForAuthenticatedUser(final GitHubPageRequest request) throws IOException {
        return listForAuthenticatedUser(GitHubListCodespacesForAuthenticatedUserFilter.empty(), request);
    }

    /**
     * List for authenticated user ({@code GET /user/codespaces}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listForAuthenticatedUser(
            final GitHubListCodespacesForAuthenticatedUserFilter filter) throws IOException {
        return listForAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/codespaces}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCodespace> listForAuthenticatedUser(
            final GitHubListCodespacesForAuthenticatedUserFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("codespaces/list-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_AUTHENTICATED_USER, filter.toQueryParameters(), request, CODESPACES_PAGE_SPEC);
    }

    /**
     * Create for authenticated user ({@code POST /user/codespaces}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace createForAuthenticatedUser(final GitHubCreateCodespaceForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor("codespaces/create-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_AUTHENTICATED_USER), payload), GitHubCodespace.class);
    }

    /**
     * Get for authenticated user ({@code GET /user/codespaces/{codespace_name}}).
     *
     * @param codespaceName the codespace name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodespace> getForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/get-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        return caller.find(get(GET_FOR_AUTHENTICATED_USER, codespaceName), GitHubCodespace.class);
    }

    /**
     * Update for authenticated user ({@code PATCH /user/codespaces/{codespace_name}}).
     *
     * @param codespaceName the codespace name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace updateForAuthenticatedUser(
            final String codespaceName, final GitHubUpdateCodespaceForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor("codespaces/update-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_FOR_AUTHENTICATED_USER, codespaceName), payload), GitHubCodespace.class);
    }

    /**
     * Update for authenticated user ({@code PATCH /user/codespaces/{codespace_name}}).
     *
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace updateForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/update-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        return caller.fetch(patch(GET_FOR_AUTHENTICATED_USER, codespaceName), GitHubCodespace.class);
    }

    /**
     * Delete for authenticated user ({@code DELETE /user/codespaces/{codespace_name}}).
     *
     * @param codespaceName the codespace name
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/delete-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        caller.send(delete(GET_FOR_AUTHENTICATED_USER, codespaceName));
    }

    /**
     * Export for authenticated user ({@code POST /user/codespaces/{codespace_name}/exports}).
     *
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespaceExportDetails exportForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/export-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        return caller.fetch(post(EXPORT_FOR_AUTHENTICATED_USER, codespaceName), GitHubCodespaceExportDetails.class);
    }

    /**
     * Get export details for authenticated user ({@code GET /user/codespaces/{codespace_name}/exports/{export_id}}).
     *
     * @param codespaceName the codespace name
     * @param exportId the export id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code codespaceName} or {@code exportId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCodespaceExportDetails> getExportDetailsForAuthenticatedUser(
            final String codespaceName, final String exportId) throws IOException {
        requireFlavor("codespaces/get-export-details-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        requireNotBlank(exportId, "exportId");
        return caller.find(
                get(GET_EXPORT_DETAILS_FOR_AUTHENTICATED_USE, codespaceName, exportId),
                GitHubCodespaceExportDetails.class);
    }

    /**
     * Publish for authenticated user ({@code POST /user/codespaces/{codespace_name}/publish}).
     *
     * @param codespaceName the codespace name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespaceWithFullRepository publishForAuthenticatedUser(
            final String codespaceName, final GitHubPublishCodespaceForAuthenticatedUserPayload payload)
            throws IOException {
        requireFlavor("codespaces/publish-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(PUBLISH_FOR_AUTHENTICATED_USER, codespaceName), payload),
                GitHubCodespaceWithFullRepository.class);
    }

    /**
     * Start for authenticated user ({@code POST /user/codespaces/{codespace_name}/start}).
     *
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace startForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/start-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        return caller.fetch(post(START_FOR_AUTHENTICATED_USER, codespaceName), GitHubCodespace.class);
    }

    /**
     * Stop for authenticated user ({@code POST /user/codespaces/{codespace_name}/stop}).
     *
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespace stopForAuthenticatedUser(final String codespaceName) throws IOException {
        requireFlavor("codespaces/stop-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, PARAM_CODESPACENAME);
        return caller.fetch(post(STOP_FOR_AUTHENTICATED_USER, codespaceName), GitHubCodespace.class);
    }
}
