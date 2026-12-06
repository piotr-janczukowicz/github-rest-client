package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitHubEnterpriseAdminOrganizationInstallationsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate INSTALLABLE_ORGANIZATIONS =
            PathTemplate.of("/enterprises/{enterprise}/apps/installable_organizations");
    private static final PathTemplate INSTALLABLE_ORGANIZATION_ACCESSIBLE_REPO =
            PathTemplate.of("/enterprises/{enterprise}/apps/installable_organizations/{org}/accessible_repositories");
    private static final PathTemplate ORGANIZATION_INSTALLATIONS =
            PathTemplate.of("/enterprises/{enterprise}/apps/organizations/{org}/installations");
    private static final PathTemplate DELETE_INSTALLATION =
            PathTemplate.of("/enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}");
    private static final PathTemplate ORGANIZATION_INSTALLATION_REPOSITORIES = PathTemplate.of(
            "/enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories");
    private static final PathTemplate GRANT_REPOSITORY_ACCESS_TO_INSTALLATION = PathTemplate.of(
            "/enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories/add");
    private static final PathTemplate REMOVE_REPOSITORY_ACCESS_TO_INSTALLATION = PathTemplate.of(
            "/enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories/remove");
    private static final JsonType<List<GitHubInstallableOrganization>> INSTALLABLE_ORGANIZATION_LIST_TYPE =
            JsonTypes.listOf(GitHubInstallableOrganization.class);
    private static final JsonType<List<GitHubAccessibleRepository>> ACCESSIBLE_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitHubAccessibleRepository.class);
    private static final JsonType<List<GitHubEnterpriseOrganizationInstallation>>
            ENTERPRISE_ORGANIZATION_INSTALLATION_LIST_TYPE =
                    JsonTypes.listOf(GitHubEnterpriseOrganizationInstallation.class);
    private static final GitHubListSpec<GitHubInstallableOrganization> INSTALLABLE_ORGANIZATION_SPEC =
            GitHubListSpec.pages(INSTALLABLE_ORGANIZATION_LIST_TYPE);
    private static final GitHubListSpec<GitHubAccessibleRepository> ACCESSIBLE_REPOSITORY_SPEC =
            GitHubListSpec.pages(ACCESSIBLE_REPOSITORY_LIST_TYPE);
    private static final GitHubListSpec<GitHubEnterpriseOrganizationInstallation>
            ENTERPRISE_ORGANIZATION_INSTALLATION_SPEC =
                    GitHubListSpec.pages(ENTERPRISE_ORGANIZATION_INSTALLATION_LIST_TYPE);

    public GitHubEnterpriseAdminOrganizationInstallationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Installable organizations ({@code GET /enterprises/{enterprise}/apps/installable_organizations}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubInstallableOrganization> installableOrganizations(final String enterprise)
            throws IOException {
        return installableOrganizations(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * Installable organizations ({@code GET /enterprises/{enterprise}/apps/installable_organizations}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubInstallableOrganization> installableOrganizations(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-apps/installable-organizations", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return list(INSTALLABLE_ORGANIZATIONS, Map.of(), request, INSTALLABLE_ORGANIZATION_SPEC, enterprise);
    }

    /**
     * Installable organization accessible repositories ({@code GET
     * /enterprises/{enterprise}/apps/installable_organizations/{org}/accessible_repositories}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAccessibleRepository> installableOrganizationAccessibleRepositories(
            final String enterprise, final String org) throws IOException {
        return installableOrganizationAccessibleRepositories(enterprise, org, GitHubPageRequest.byPage());
    }

    /**
     * Installable organization accessible repositories ({@code GET
     * /enterprises/{enterprise}/apps/installable_organizations/{org}/accessible_repositories}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAccessibleRepository> installableOrganizationAccessibleRepositories(
            final String enterprise, final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor(
                "enterprise-apps/installable-organization-accessible-repositories",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                INSTALLABLE_ORGANIZATION_ACCESSIBLE_REPO,
                Map.of(),
                request,
                ACCESSIBLE_REPOSITORY_SPEC,
                enterprise,
                org);
    }

    /**
     * Organization installations ({@code GET /enterprises/{enterprise}/apps/organizations/{org}/installations}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseOrganizationInstallation> organizationInstallations(
            final String enterprise, final String org) throws IOException {
        return organizationInstallations(enterprise, org, GitHubPageRequest.byPage());
    }

    /**
     * Organization installations ({@code GET /enterprises/{enterprise}/apps/organizations/{org}/installations}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubEnterpriseOrganizationInstallation> organizationInstallations(
            final String enterprise, final String org, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-apps/organization-installations", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                ORGANIZATION_INSTALLATIONS,
                Map.of(),
                request,
                ENTERPRISE_ORGANIZATION_INSTALLATION_SPEC,
                enterprise,
                org);
    }

    /**
     * Create installation ({@code POST /enterprises/{enterprise}/apps/organizations/{org}/installations}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubInstallation createInstallation(
            final String enterprise, final String org, final GitHubCreateInstallationPayload payload)
            throws IOException {
        requireFlavor("enterprise-apps/create-installation", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ORGANIZATION_INSTALLATIONS, enterprise, org), payload), GitHubInstallation.class);
    }

    /**
     * Delete installation ({@code DELETE
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void deleteInstallation(final String enterprise, final String org, final long installationId)
            throws IOException {
        requireFlavor("enterprise-apps/delete-installation", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(DELETE_INSTALLATION, enterprise, org, installationId));
    }

    /**
     * Organization installation repositories ({@code GET
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAccessibleRepository> organizationInstallationRepositories(
            final String enterprise, final String org, final long installationId) throws IOException {
        return organizationInstallationRepositories(enterprise, org, installationId, GitHubPageRequest.byPage());
    }

    /**
     * Organization installation repositories ({@code GET
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubAccessibleRepository> organizationInstallationRepositories(
            final String enterprise, final String org, final long installationId, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-apps/organization-installation-repositories", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                ORGANIZATION_INSTALLATION_REPOSITORIES,
                Map.of(),
                request,
                ACCESSIBLE_REPOSITORY_SPEC,
                enterprise,
                org,
                installationId);
    }

    /**
     * Change installation repository access selection ({@code PATCH
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubInstallation changeInstallationRepositoryAccessSelection(
            final String enterprise,
            final String org,
            final long installationId,
            final GitHubChangeRepositoryAccessSelectionPayload payload)
            throws IOException {
        requireFlavor(
                "enterprise-apps/change-installation-repository-access-selection",
                GitHubFlavor.GHEC,
                GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(ORGANIZATION_INSTALLATION_REPOSITORIES, enterprise, org, installationId), payload),
                GitHubInstallation.class);
    }

    /**
     * Grant repository access to installation ({@code PATCH
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories/add}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubAccessibleRepository> grantRepositoryAccessToInstallation(
            final String enterprise,
            final String org,
            final long installationId,
            final GitHubGrantRepositoryAccessPayload payload)
            throws IOException {
        requireFlavor("enterprise-apps/grant-repository-access-to-installation", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GRANT_REPOSITORY_ACCESS_TO_INSTALLATION, enterprise, org, installationId), payload),
                ACCESSIBLE_REPOSITORY_LIST_TYPE);
    }

    /**
     * Remove repository access to installation ({@code PATCH
     * /enterprises/{enterprise}/apps/organizations/{org}/installations/{installation_id}/repositories/remove}).
     *
     * @param enterprise the enterprise
     * @param org the org
     * @param installationId the installation id
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} or {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubAccessibleRepository> removeRepositoryAccessToInstallation(
            final String enterprise,
            final String org,
            final long installationId,
            final GitHubRemoveRepositoryAccessPayload payload)
            throws IOException {
        requireFlavor("enterprise-apps/remove-repository-access-to-installation", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(REMOVE_REPOSITORY_ACCESS_TO_INSTALLATION, enterprise, org, installationId), payload),
                ACCESSIBLE_REPOSITORY_LIST_TYPE);
    }
}
