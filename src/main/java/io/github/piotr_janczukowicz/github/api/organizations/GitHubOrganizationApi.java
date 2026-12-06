package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuditLogEvent;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubOrganizationApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST = PathTemplate.of("/organizations");
    private static final PathTemplate GET = PathTemplate.of("/orgs/{org}");
    private static final PathTemplate LIST_APP_INSTALLATIONS = PathTemplate.of("/orgs/{org}/installations");
    private static final PathTemplate GET_IMMUTABLE_RELEASES_SETTINGS =
            PathTemplate.of("/orgs/{org}/settings/immutable-releases");
    private static final PathTemplate GET_IMMUTABLE_RELEASES_SETTINGS_REPOSITO =
            PathTemplate.of("/orgs/{org}/settings/immutable-releases/repositories");
    private static final PathTemplate ENABLE_SELECTED_REPOSITORY_IMMUTABLE_REL =
            PathTemplate.of("/orgs/{org}/settings/immutable-releases/repositories/{repository_id}");
    private static final PathTemplate ENABLE_OR_DISABLE_SECURITY_PRODUCT_ON_AL =
            PathTemplate.of("/orgs/{org}/{security_product}/{enablement}");
    private static final PathTemplate LIST_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/orgs");
    private static final PathTemplate LIST_FOR_USER = PathTemplate.of("/users/{username}/orgs");
    private static final PathTemplate GET_AUDIT_LOG = PathTemplate.of("/orgs/{org}/audit-log");
    private static final PathTemplate LIST_SAML_SSO_AUTHORIZATIONS =
            PathTemplate.of("/orgs/{org}/credential-authorizations");
    private static final PathTemplate REVOKE_ALL_CREDENTIAL_AUTHORIZATIONS =
            PathTemplate.of("/orgs/{org}/credential-authorizations/revoke-all");
    private static final PathTemplate REVOKE_CREDENTIAL_TYPE =
            PathTemplate.of("/orgs/{org}/credential-authorizations/revoke-credential-type");
    private static final PathTemplate REMOVE_SAML_SSO_AUTHORIZATION =
            PathTemplate.of("/orgs/{org}/credential-authorizations/{credential_id}");
    private static final PathTemplate REVOKE_CREDENTIAL_AUTHORIZATIONS_FOR_USE =
            PathTemplate.of("/orgs/{org}/credential-authorizations/{username}/revoke");
    private static final PathTemplate REVOKE_CREDENTIAL_TYPE_FOR_USER =
            PathTemplate.of("/orgs/{org}/credential-authorizations/{username}/revoke-credential-type");
    private static final JsonType<List<GitHubOrganizationSimple>> ORGANIZATION_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationSimple.class);
    private static final JsonType<List<GitHubAuditLogEvent>> AUDIT_LOG_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitHubAuditLogEvent.class);
    private static final JsonType<List<GitHubCredentialAuthorization>> CREDENTIAL_AUTHORIZATION_LIST_TYPE =
            JsonTypes.listOf(GitHubCredentialAuthorization.class);
    private static final GitHubListSpec<GitHubOrganizationSimple> ORGANIZATION_SIMPLE_SINCE_SPEC =
            GitHubListSpec.since(ORGANIZATION_SIMPLE_LIST_TYPE);
    private static final GitHubListSpec<GitHubInstallation> ORGANIZATION_INSTALLATIONS_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubOrganizationInstallationsPage.class,
                    GitHubOrganizationInstallationsPage::installations,
                    GitHubOrganizationInstallationsPage::totalCount);
    private static final GitHubListSpec<GitHubMinimalRepository> IMMUTABLE_RELEASES_SELECTED_REPOSITORIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubImmutableReleasesSelectedRepositoriesPage.class,
                    GitHubImmutableReleasesSelectedRepositoriesPage::repositories,
                    GitHubImmutableReleasesSelectedRepositoriesPage::totalCount);
    private static final GitHubListSpec<GitHubOrganizationSimple> ORGANIZATION_SIMPLE_SPEC =
            GitHubListSpec.pages(ORGANIZATION_SIMPLE_LIST_TYPE);
    private static final GitHubListSpec<GitHubAuditLogEvent> AUDIT_LOG_EVENT_CURSOR_SPEC =
            GitHubListSpec.array(Set.of(GitHubPageRequestKind.CURSOR), AUDIT_LOG_EVENT_LIST_TYPE);
    private static final GitHubListSpec<GitHubCredentialAuthorization> CREDENTIAL_AUTHORIZATION_SPEC =
            GitHubListSpec.pages(CREDENTIAL_AUTHORIZATION_LIST_TYPE);

    public GitHubOrganizationApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List ({@code GET /organizations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> list() throws IOException {
        return list(GitHubPageRequest.bySince());
    }

    /**
     * List ({@code GET /organizations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> list(final GitHubPageRequest request) throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST, Map.of(), request, ORGANIZATION_SIMPLE_SINCE_SPEC);
    }

    /**
     * Get ({@code GET /orgs/{org}}).
     *
     * @param org the org
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubOrganizationFull> get(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET, org), GitHubOrganizationFull.class);
    }

    /**
     * Update ({@code PATCH /orgs/{org}}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrganizationFull update(final String org, final GitHubUpdateOrganizationPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET, org), payload), GitHubOrganizationFull.class);
    }

    /**
     * Update ({@code PATCH /orgs/{org}}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubOrganizationFull update(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(patch(GET, org), GitHubOrganizationFull.class);
    }

    /**
     * Delete ({@code DELETE /orgs/{org}}).
     *
     * @param org the org
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void delete(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET, org));
    }

    /**
     * List app installations ({@code GET /orgs/{org}/installations}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listAppInstallations(final String org) throws IOException {
        return listAppInstallations(org, GitHubPageRequest.byPage());
    }

    /**
     * List app installations ({@code GET /orgs/{org}/installations}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listAppInstallations(final String org, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_APP_INSTALLATIONS, Map.of(), request, ORGANIZATION_INSTALLATIONS_PAGE_SPEC, org);
    }

    /**
     * Get immutable releases settings ({@code GET /orgs/{org}/settings/immutable-releases}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubImmutableReleasesOrganizationSettings getImmutableReleasesSettings(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_IMMUTABLE_RELEASES_SETTINGS, org), GitHubImmutableReleasesOrganizationSettings.class);
    }

    /**
     * Set immutable releases settings ({@code PUT /orgs/{org}/settings/immutable-releases}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setImmutableReleasesSettings(final String org, final GitHubSetImmutableReleasesSettingsPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_IMMUTABLE_RELEASES_SETTINGS, org), payload));
    }

    /**
     * Get immutable releases settings repositories ({@code GET /orgs/{org}/settings/immutable-releases/repositories}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> getImmutableReleasesSettingsRepositories(final String org)
            throws IOException {
        return getImmutableReleasesSettingsRepositories(org, GitHubPageRequest.byPage());
    }

    /**
     * Get immutable releases settings repositories ({@code GET /orgs/{org}/settings/immutable-releases/repositories}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubMinimalRepository> getImmutableReleasesSettingsRepositories(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                GET_IMMUTABLE_RELEASES_SETTINGS_REPOSITO,
                Map.of(),
                request,
                IMMUTABLE_RELEASES_SELECTED_REPOSITORIES_PAGE_SPEC,
                org);
    }

    /**
     * Set immutable releases settings repositories ({@code PUT /orgs/{org}/settings/immutable-releases/repositories}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void setImmutableReleasesSettingsRepositories(
            final String org, final GitHubSetImmutableReleasesSelectedRepositoriesPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_IMMUTABLE_RELEASES_SETTINGS_REPOSITO, org), payload));
    }

    /**
     * Enable selected repository immutable releases organization ({@code PUT
     * /orgs/{org}/settings/immutable-releases/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void enableSelectedRepositoryImmutableReleasesOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(put(ENABLE_SELECTED_REPOSITORY_IMMUTABLE_REL, org, repositoryId));
    }

    /**
     * Disable selected repository immutable releases organization ({@code DELETE
     * /orgs/{org}/settings/immutable-releases/repositories/{repository_id}}).
     *
     * @param org the org
     * @param repositoryId the repository id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void disableSelectedRepositoryImmutableReleasesOrganization(final String org, final long repositoryId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(ENABLE_SELECTED_REPOSITORY_IMMUTABLE_REL, org, repositoryId));
    }

    /**
     * Enable or disable security product on all org repos ({@code POST /orgs/{org}/{security_product}/{enablement}}).
     *
     * @param org the org
     * @param securityProduct the security product
     * @param enablement the enablement
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code securityProduct}, {@code enablement} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = "2024-07-22")
    public void enableOrDisableSecurityProductOnAllOrgRepos(
            final String org,
            final GitHubOrganizationSecurityProduct securityProduct,
            final GitHubOrganizationSecurityProductEnablement enablement,
            final GitHubEnableOrganizationSecurityProductPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(securityProduct, "securityProduct");
        requireNonNull(enablement, "enablement");
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(
                post(ENABLE_OR_DISABLE_SECURITY_PRODUCT_ON_AL, org, securityProduct.value(), enablement.value()),
                payload));
    }

    /**
     * Enable or disable security product on all org repos ({@code POST /orgs/{org}/{security_product}/{enablement}}).
     *
     * @param org the org
     * @param securityProduct the security product
     * @param enablement the enablement
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code securityProduct} or {@code enablement} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @deprecated Deprecated in the API description.
     */
    @Deprecated(since = "2024-07-22")
    public void enableOrDisableSecurityProductOnAllOrgRepos(
            final String org,
            final GitHubOrganizationSecurityProduct securityProduct,
            final GitHubOrganizationSecurityProductEnablement enablement)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(securityProduct, "securityProduct");
        requireNonNull(enablement, "enablement");
        caller.send(post(ENABLE_OR_DISABLE_SECURITY_PRODUCT_ON_AL, org, securityProduct.value(), enablement.value()));
    }

    /**
     * List for authenticated user ({@code GET /user/orgs}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> listForAuthenticatedUser() throws IOException {
        return listForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List for authenticated user ({@code GET /user/orgs}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> listForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_AUTHENTICATED_USER, Map.of(), request, ORGANIZATION_SIMPLE_SPEC);
    }

    /**
     * List for user ({@code GET /users/{username}/orgs}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> listForUser(final String username) throws IOException {
        return listForUser(username, GitHubPageRequest.byPage());
    }

    /**
     * List for user ({@code GET /users/{username}/orgs}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubOrganizationSimple> listForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_FOR_USER, Map.of(), request, ORGANIZATION_SIMPLE_SPEC, username);
    }

    /**
     * Get audit log ({@code GET /orgs/{org}/audit-log}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String org) throws IOException {
        return getAuditLog(org, GitHubGetAuditLogFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * Get audit log ({@code GET /orgs/{org}/audit-log}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String org, final GitHubPageRequest request)
            throws IOException {
        return getAuditLog(org, GitHubGetAuditLogFilter.empty(), request);
    }

    /**
     * Get audit log ({@code GET /orgs/{org}/audit-log}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(final String org, final GitHubGetAuditLogFilter filter)
            throws IOException {
        return getAuditLog(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * Get audit log ({@code GET /orgs/{org}/audit-log}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAuditLogEvent> getAuditLog(
            final String org, final GitHubGetAuditLogFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/get-audit-log", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(GET_AUDIT_LOG, filter.toQueryParameters(), request, AUDIT_LOG_EVENT_CURSOR_SPEC, org);
    }

    /**
     * List saml sso authorizations ({@code GET /orgs/{org}/credential-authorizations}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCredentialAuthorization> listSamlSsoAuthorizations(final String org) throws IOException {
        return listSamlSsoAuthorizations(
                org, GitHubListSamlSsoAuthorizationsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List saml sso authorizations ({@code GET /orgs/{org}/credential-authorizations}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCredentialAuthorization> listSamlSsoAuthorizations(
            final String org, final GitHubPageRequest request) throws IOException {
        return listSamlSsoAuthorizations(org, GitHubListSamlSsoAuthorizationsFilter.empty(), request);
    }

    /**
     * List saml sso authorizations ({@code GET /orgs/{org}/credential-authorizations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCredentialAuthorization> listSamlSsoAuthorizations(
            final String org, final GitHubListSamlSsoAuthorizationsFilter filter) throws IOException {
        return listSamlSsoAuthorizations(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List saml sso authorizations ({@code GET /orgs/{org}/credential-authorizations}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCredentialAuthorization> listSamlSsoAuthorizations(
            final String org, final GitHubListSamlSsoAuthorizationsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("orgs/list-saml-sso-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_SAML_SSO_AUTHORIZATIONS, filter.toQueryParameters(), request, CREDENTIAL_AUTHORIZATION_SPEC, org);
    }

    /**
     * Revoke all credential authorizations ({@code POST /orgs/{org}/credential-authorizations/revoke-all}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeAllCredentialAuthorizationsResponse revokeAllCredentialAuthorizations(final String org)
            throws IOException {
        requireFlavor("orgs/revoke-all-credential-authorizations", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                post(REVOKE_ALL_CREDENTIAL_AUTHORIZATIONS, org), GitHubRevokeAllCredentialAuthorizationsResponse.class);
    }

    /**
     * Revoke credential type ({@code POST /orgs/{org}/credential-authorizations/revoke-credential-type}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialTypeResponse revokeCredentialType(
            final String org, final GitHubRevokeCredentialTypePayload payload) throws IOException {
        requireFlavor("orgs/revoke-credential-type", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_CREDENTIAL_TYPE, org), payload), GitHubRevokeCredentialTypeResponse.class);
    }

    /**
     * Remove saml sso authorization ({@code DELETE /orgs/{org}/credential-authorizations/{credential_id}}).
     *
     * @param org the org
     * @param credentialId the credential id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void removeSamlSsoAuthorization(final String org, final long credentialId) throws IOException {
        requireFlavor("orgs/remove-saml-sso-authorization", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(REMOVE_SAML_SSO_AUTHORIZATION, org, credentialId));
    }

    /**
     * Revoke credential authorizations for user ({@code POST /orgs/{org}/credential-authorizations/{username}/revoke}).
     *
     * @param org the org
     * @param username the username
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialAuthorizationsForUserResponse revokeCredentialAuthorizationsForUser(
            final String org, final String username) throws IOException {
        requireFlavor("orgs/revoke-credential-authorizations-for-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(
                post(REVOKE_CREDENTIAL_AUTHORIZATIONS_FOR_USE, org, username),
                GitHubRevokeCredentialAuthorizationsForUserResponse.class);
    }

    /**
     * Revoke credential type for user ({@code POST
     * /orgs/{org}/credential-authorizations/{username}/revoke-credential-type}).
     *
     * @param org the org
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRevokeCredentialTypeForUserResponse revokeCredentialTypeForUser(
            final String org, final String username, final GitHubRevokeCredentialTypeForUserPayload payload)
            throws IOException {
        requireFlavor("orgs/revoke-credential-type-for-user", GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(REVOKE_CREDENTIAL_TYPE_FOR_USER, org, username), payload),
                GitHubRevokeCredentialTypeForUserResponse.class);
    }
}
