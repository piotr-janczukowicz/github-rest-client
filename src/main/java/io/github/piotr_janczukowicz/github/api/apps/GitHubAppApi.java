package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorization;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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

public final class GitHubAppApi extends GitHubResourceApi {
    private static final PathTemplate GET_AUTHENTICATED = PathTemplate.of("/app");
    private static final PathTemplate CREATE_FROM_MANIFEST = PathTemplate.of("/app-manifests/{code}/conversions");
    private static final PathTemplate LIST_INSTALLATION_REQUESTS_FOR_AUTHENTIC =
            PathTemplate.of("/app/installation-requests");
    private static final PathTemplate LIST_INSTALLATIONS = PathTemplate.of("/app/installations");
    private static final PathTemplate GET_INSTALLATION = PathTemplate.of("/app/installations/{installation_id}");
    private static final PathTemplate CREATE_INSTALLATION_ACCESS_TOKEN =
            PathTemplate.of("/app/installations/{installation_id}/access_tokens");
    private static final PathTemplate SUSPEND_INSTALLATION =
            PathTemplate.of("/app/installations/{installation_id}/suspended");
    private static final PathTemplate SCOPE_TOKEN = PathTemplate.of("/applications/{client_id}/token/scoped");
    private static final PathTemplate GET_BY_SLUG = PathTemplate.of("/apps/{app_slug}");
    private static final PathTemplate GET_ORG_INSTALLATION = PathTemplate.of("/orgs/{org}/installation");
    private static final PathTemplate GET_REPO_INSTALLATION = PathTemplate.of("/repos/{owner}/{repo}/installation");
    private static final PathTemplate GET_USER_INSTALLATION = PathTemplate.of("/users/{username}/installation");
    private static final PathTemplate GET_ENTERPRISE_INSTALLATION =
            PathTemplate.of("/enterprises/{enterprise}/installation");
    private static final JsonType<List<GitHubIntegrationInstallationRequest>>
            INTEGRATION_INSTALLATION_REQUEST_LIST_TYPE = JsonTypes.listOf(GitHubIntegrationInstallationRequest.class);
    private static final JsonType<List<GitHubInstallation>> INSTALLATION_LIST_TYPE =
            JsonTypes.listOf(GitHubInstallation.class);
    private static final GitHubListSpec<GitHubIntegrationInstallationRequest> INTEGRATION_INSTALLATION_REQUEST_SPEC =
            GitHubListSpec.pages(INTEGRATION_INSTALLATION_REQUEST_LIST_TYPE);
    private static final GitHubListSpec<GitHubInstallation> INSTALLATION_SINCE_SPEC =
            GitHubListSpec.since(INSTALLATION_LIST_TYPE);

    public GitHubAppApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get authenticated ({@code GET /app}).
     *
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubIntegration getAuthenticated() throws IOException {
        return caller.fetch(get(GET_AUTHENTICATED), GitHubIntegration.class);
    }

    /**
     * Create from manifest ({@code POST /app-manifests/{code}/conversions}).
     *
     * @param code the code
     * @return the resource
     * @throws IllegalArgumentException if {@code code} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubCreateFromManifestResponse createFromManifest(final String code) throws IOException {
        requireNotBlank(code, "code");
        return caller.fetch(post(CREATE_FROM_MANIFEST, code), GitHubCreateFromManifestResponse.class);
    }

    /**
     * List installation requests for authenticated app ({@code GET /app/installation-requests}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIntegrationInstallationRequest> listInstallationRequestsForAuthenticatedApp()
            throws IOException {
        return listInstallationRequestsForAuthenticatedApp(GitHubPageRequest.byPage());
    }

    /**
     * List installation requests for authenticated app ({@code GET /app/installation-requests}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubIntegrationInstallationRequest> listInstallationRequestsForAuthenticatedApp(
            final GitHubPageRequest request) throws IOException {
        requireNonNull(request, "request");
        return pageList(
                LIST_INSTALLATION_REQUESTS_FOR_AUTHENTIC, Map.of(), request, INTEGRATION_INSTALLATION_REQUEST_SPEC);
    }

    /**
     * List installations ({@code GET /app/installations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallations() throws IOException {
        return listInstallations(GitHubListInstallationsFilter.empty(), GitHubPageRequest.bySince());
    }

    /**
     * List installations ({@code GET /app/installations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallations(final GitHubPageRequest request) throws IOException {
        return listInstallations(GitHubListInstallationsFilter.empty(), request);
    }

    /**
     * List installations ({@code GET /app/installations}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallations(final GitHubListInstallationsFilter filter)
            throws IOException {
        return listInstallations(filter, GitHubPageRequest.bySince());
    }

    /**
     * List installations ({@code GET /app/installations}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallations(
            final GitHubListInstallationsFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_INSTALLATIONS, filter.toQueryParameters(), request, INSTALLATION_SINCE_SPEC);
    }

    /**
     * Get installation ({@code GET /app/installations/{installation_id}}).
     *
     * @param installationId the installation_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubInstallation> getInstallation(final long installationId) throws IOException {
        return caller.find(get(GET_INSTALLATION, installationId), GitHubInstallation.class);
    }

    /**
     * Delete installation ({@code DELETE /app/installations/{installation_id}}).
     *
     * @param installationId the installation_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteInstallation(final long installationId) throws IOException {
        caller.send(delete(GET_INSTALLATION, installationId));
    }

    /**
     * Create installation access token ({@code POST /app/installations/{installation_id}/access_tokens}).
     *
     * @param installationId the installation_id
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubInstallationToken createInstallationAccessToken(
            final long installationId, final GitHubCreateInstallationAccessTokenPayload payload) throws IOException {
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_INSTALLATION_ACCESS_TOKEN, installationId), payload),
                GitHubInstallationToken.class);
    }

    /**
     * Create installation access token ({@code POST /app/installations/{installation_id}/access_tokens}).
     *
     * @param installationId the installation_id
     * @return the resource
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubInstallationToken createInstallationAccessToken(final long installationId) throws IOException {
        return caller.fetch(post(CREATE_INSTALLATION_ACCESS_TOKEN, installationId), GitHubInstallationToken.class);
    }

    /**
     * Suspend installation ({@code PUT /app/installations/{installation_id}/suspended}).
     *
     * @param installationId the installation_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void suspendInstallation(final long installationId) throws IOException {
        caller.send(put(SUSPEND_INSTALLATION, installationId));
    }

    /**
     * Unsuspend installation ({@code DELETE /app/installations/{installation_id}/suspended}).
     *
     * @param installationId the installation_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void unsuspendInstallation(final long installationId) throws IOException {
        caller.send(delete(SUSPEND_INSTALLATION, installationId));
    }

    /**
     * Scope token ({@code POST /applications/{client_id}/token/scoped}).
     *
     * @param clientId the client_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code clientId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubAuthorization scopeToken(final String clientId, final GitHubScopeTokenPayload payload)
            throws IOException {
        requireNotBlank(clientId, "clientId");
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(SCOPE_TOKEN, clientId), payload), GitHubAuthorization.class);
    }

    /**
     * Get by slug ({@code GET /apps/{app_slug}}).
     *
     * @param appSlug the app_slug
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code appSlug} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubIntegration> getBySlug(final String appSlug) throws IOException {
        requireNotBlank(appSlug, "appSlug");
        return caller.find(get(GET_BY_SLUG, appSlug), GitHubIntegration.class);
    }

    /**
     * Get org installation ({@code GET /orgs/{org}/installation}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubInstallation getOrgInstallation(final String org) throws IOException {
        requireNotBlank(org, "org");
        return caller.fetch(get(GET_ORG_INSTALLATION, org), GitHubInstallation.class);
    }

    /**
     * Get repo installation ({@code GET /repos/{owner}/{repo}/installation}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubInstallation getRepoInstallation(final String owner, final String repo) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(GET_REPO_INSTALLATION, owner, repo), GitHubInstallation.class);
    }

    /**
     * Get user installation ({@code GET /users/{username}/installation}).
     *
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubInstallation> getUserInstallation(final String username) throws IOException {
        requireNotBlank(username, "username");
        return caller.find(get(GET_USER_INSTALLATION, username), GitHubInstallation.class);
    }

    /**
     * Get enterprise installation ({@code GET /enterprises/{enterprise}/installation}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubInstallation getEnterpriseInstallation(final String enterprise) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, "enterprise");
        return caller.fetch(get(GET_ENTERPRISE_INSTALLATION, enterprise), GitHubInstallation.class);
    }
}
