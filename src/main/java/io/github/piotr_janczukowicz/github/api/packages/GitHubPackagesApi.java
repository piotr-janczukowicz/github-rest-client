package io.github.piotr_janczukowicz.github.api.packages;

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

public final class GitHubPackagesApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PACKAGENAME = "packageName";
    private static final String PARAM_PACKAGETYPE = "packageType";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_DOCKER_MIGRATION_CONFLICTING_PACKAG =
            PathTemplate.of("/orgs/{org}/docker/conflicts");
    private static final PathTemplate LIST_PACKAGES_FOR_ORGANIZATION = PathTemplate.of("/orgs/{org}/packages");
    private static final PathTemplate GET_PACKAGE_FOR_ORGANIZATION =
            PathTemplate.of("/orgs/{org}/packages/{package_type}/{package_name}");
    private static final PathTemplate RESTORE_PACKAGE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/packages/{package_type}/{package_name}/restore");
    private static final PathTemplate GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_OWN =
            PathTemplate.of("/orgs/{org}/packages/{package_type}/{package_name}/versions");
    private static final PathTemplate GET_PACKAGE_VERSION_FOR_ORGANIZATION =
            PathTemplate.of("/orgs/{org}/packages/{package_type}/{package_name}/versions/{package_version_id}");
    private static final PathTemplate RESTORE_PACKAGE_VERSION_FOR_ORG =
            PathTemplate.of("/orgs/{org}/packages/{package_type}/{package_name}/versions/{package_version_id}/restore");
    private static final PathTemplate LIST_DOCKER_MIGRATION_CONFLICTING_PACK_2 =
            PathTemplate.of("/user/docker/conflicts");
    private static final PathTemplate LIST_PACKAGES_FOR_AUTHENTICATED_USER = PathTemplate.of("/user/packages");
    private static final PathTemplate GET_PACKAGE_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/packages/{package_type}/{package_name}");
    private static final PathTemplate RESTORE_PACKAGE_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/packages/{package_type}/{package_name}/restore");
    private static final PathTemplate GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_O_2 =
            PathTemplate.of("/user/packages/{package_type}/{package_name}/versions");
    private static final PathTemplate GET_PACKAGE_VERSION_FOR_AUTHENTICATED_US =
            PathTemplate.of("/user/packages/{package_type}/{package_name}/versions/{package_version_id}");
    private static final PathTemplate RESTORE_PACKAGE_VERSION_FOR_AUTHENTICATE =
            PathTemplate.of("/user/packages/{package_type}/{package_name}/versions/{package_version_id}/restore");
    private static final PathTemplate LIST_DOCKER_MIGRATION_CONFLICTING_PACK_3 =
            PathTemplate.of("/users/{username}/docker/conflicts");
    private static final PathTemplate LIST_PACKAGES_FOR_USER = PathTemplate.of("/users/{username}/packages");
    private static final PathTemplate GET_PACKAGE_FOR_USER =
            PathTemplate.of("/users/{username}/packages/{package_type}/{package_name}");
    private static final PathTemplate RESTORE_PACKAGE_FOR_USER =
            PathTemplate.of("/users/{username}/packages/{package_type}/{package_name}/restore");
    private static final PathTemplate GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_O_3 =
            PathTemplate.of("/users/{username}/packages/{package_type}/{package_name}/versions");
    private static final PathTemplate GET_PACKAGE_VERSION_FOR_USER =
            PathTemplate.of("/users/{username}/packages/{package_type}/{package_name}/versions/{package_version_id}");
    private static final PathTemplate RESTORE_PACKAGE_VERSION_FOR_USER = PathTemplate.of(
            "/users/{username}/packages/{package_type}/{package_name}/versions/{package_version_id}/restore");
    private static final JsonType<List<GitHubPackage>> PACKAGE_LIST_TYPE = JsonTypes.listOf(GitHubPackage.class);
    private static final JsonType<List<GitHubPackageVersion>> PACKAGE_VERSION_LIST_TYPE =
            JsonTypes.listOf(GitHubPackageVersion.class);
    private static final GitHubListSpec<GitHubPackage> PACKAGE_SPEC = GitHubListSpec.pages(PACKAGE_LIST_TYPE);
    private static final GitHubListSpec<GitHubPackageVersion> PACKAGE_VERSION_SPEC =
            GitHubListSpec.pages(PACKAGE_VERSION_LIST_TYPE);

    public GitHubPackagesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List docker migration conflicting packages for organization ({@code GET /orgs/{org}/docker/conflicts}).
     *
     * @param org the org
     * @return the items
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubPackage> listDockerMigrationConflictingPackagesForOrganization(final String org)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(LIST_DOCKER_MIGRATION_CONFLICTING_PACKAG, org), PACKAGE_LIST_TYPE);
    }

    /**
     * List packages for organization ({@code GET /orgs/{org}/packages}).
     *
     * @param org the org
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForOrganization(
            final String org, final GitHubListPackagesFilter filter) throws IOException {
        return listPackagesForOrganization(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * List packages for organization ({@code GET /orgs/{org}/packages}).
     *
     * @param org the org
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForOrganization(
            final String org, final GitHubListPackagesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PACKAGES_FOR_ORGANIZATION, filter.toQueryParameters(), request, PACKAGE_SPEC, org);
    }

    /**
     * Get package for organization ({@code GET /orgs/{org}/packages/{package_type}/{package_name}}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackage> getPackageForOrganization(
            final String org, final GitHubPackageType packageType, final String packageName) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(
                get(GET_PACKAGE_FOR_ORGANIZATION, org, packageType.value(), packageName), GitHubPackage.class);
    }

    /**
     * Delete package for org ({@code DELETE /orgs/{org}/packages/{package_type}/{package_name}}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageForOrg(final String org, final GitHubPackageType packageType, final String packageName)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(delete(GET_PACKAGE_FOR_ORGANIZATION, org, packageType.value(), packageName));
    }

    /**
     * Restore package for org ({@code POST /orgs/{org}/packages/{package_type}/{package_name}/restore}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForOrg(final String org, final GitHubPackageType packageType, final String packageName)
            throws IOException {
        restorePackageForOrg(org, packageType, packageName, GitHubRestorePackageFilter.empty());
    }

    /**
     * Restore package for org ({@code POST /orgs/{org}/packages/{package_type}/{package_name}/restore}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubRestorePackageFilter filter)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(post(RESTORE_PACKAGE_FOR_ORG, org, packageType.value(), packageName)
                .withQuery(filter.toQueryParameters()));
    }

    /**
     * Get all package versions for package owned by org ({@code GET
     * /orgs/{org}/packages/{package_type}/{package_name}/versions}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByOrg(
            final String org, final GitHubPackageType packageType, final String packageName) throws IOException {
        return getAllPackageVersionsForPackageOwnedByOrg(
                org, packageType, packageName, GitHubListPackageVersionsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get all package versions for package owned by org ({@code GET
     * /orgs/{org}/packages/{package_type}/{package_name}/versions}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubPageRequest request)
            throws IOException {
        return getAllPackageVersionsForPackageOwnedByOrg(
                org, packageType, packageName, GitHubListPackageVersionsFilter.empty(), request);
    }

    /**
     * Get all package versions for package owned by org ({@code GET
     * /orgs/{org}/packages/{package_type}/{package_name}/versions}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubListPackageVersionsFilter filter)
            throws IOException {
        return getAllPackageVersionsForPackageOwnedByOrg(
                org, packageType, packageName, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get all package versions for package owned by org ({@code GET
     * /orgs/{org}/packages/{package_type}/{package_name}/versions}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType}, {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubListPackageVersionsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_OWN,
                filter.toQueryParameters(),
                request,
                PACKAGE_VERSION_SPEC,
                org,
                packageType.value(),
                packageName);
    }

    /**
     * Get package version for organization ({@code GET
     * /orgs/{org}/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackageVersion> getPackageVersionForOrganization(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(
                get(GET_PACKAGE_VERSION_FOR_ORGANIZATION, org, packageType.value(), packageName, packageVersionId),
                GitHubPackageVersion.class);
    }

    /**
     * Delete package version for org ({@code DELETE
     * /orgs/{org}/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageVersionForOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(
                delete(GET_PACKAGE_VERSION_FOR_ORGANIZATION, org, packageType.value(), packageName, packageVersionId));
    }

    /**
     * Restore package version for org ({@code POST
     * /orgs/{org}/packages/{package_type}/{package_name}/versions/{package_version_id}/restore}).
     *
     * @param org the org
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code org} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageVersionForOrg(
            final String org,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(post(RESTORE_PACKAGE_VERSION_FOR_ORG, org, packageType.value(), packageName, packageVersionId));
    }

    /**
     * List docker migration conflicting packages for authenticated user ({@code GET /user/docker/conflicts}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubPackage> listDockerMigrationConflictingPackagesForAuthenticatedUser() throws IOException {
        return caller.fetch(get(LIST_DOCKER_MIGRATION_CONFLICTING_PACK_2), PACKAGE_LIST_TYPE);
    }

    /**
     * List packages for authenticated user ({@code GET /user/packages}).
     *
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForAuthenticatedUser(final GitHubListPackagesFilter filter)
            throws IOException {
        return listPackagesForAuthenticatedUser(filter, GitHubPageRequest.byPage());
    }

    /**
     * List packages for authenticated user ({@code GET /user/packages}).
     *
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForAuthenticatedUser(
            final GitHubListPackagesFilter filter, final GitHubPageRequest request) throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PACKAGES_FOR_AUTHENTICATED_USER, filter.toQueryParameters(), request, PACKAGE_SPEC);
    }

    /**
     * Get package for authenticated user ({@code GET /user/packages/{package_type}/{package_name}}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackage> getPackageForAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName) throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(
                get(GET_PACKAGE_FOR_AUTHENTICATED_USER, packageType.value(), packageName), GitHubPackage.class);
    }

    /**
     * Delete package for authenticated user ({@code DELETE /user/packages/{package_type}/{package_name}}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageForAuthenticatedUser(final GitHubPackageType packageType, final String packageName)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(delete(GET_PACKAGE_FOR_AUTHENTICATED_USER, packageType.value(), packageName));
    }

    /**
     * Restore package for authenticated user ({@code POST /user/packages/{package_type}/{package_name}/restore}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForAuthenticatedUser(final GitHubPackageType packageType, final String packageName)
            throws IOException {
        restorePackageForAuthenticatedUser(packageType, packageName, GitHubRestorePackageFilter.empty());
    }

    /**
     * Restore package for authenticated user ({@code POST /user/packages/{package_type}/{package_name}/restore}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final GitHubRestorePackageFilter filter)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(post(RESTORE_PACKAGE_FOR_AUTHENTICATED_USER, packageType.value(), packageName)
                .withQuery(filter.toQueryParameters()));
    }

    /**
     * Get all package versions for package owned by authenticated user ({@code GET
     * /user/packages/{package_type}/{package_name}/versions}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName) throws IOException {
        return getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                packageType, packageName, GitHubListPackageVersionsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get all package versions for package owned by authenticated user ({@code GET
     * /user/packages/{package_type}/{package_name}/versions}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final GitHubPageRequest request)
            throws IOException {
        return getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                packageType, packageName, GitHubListPackageVersionsFilter.empty(), request);
    }

    /**
     * Get all package versions for package owned by authenticated user ({@code GET
     * /user/packages/{package_type}/{package_name}/versions}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final GitHubListPackageVersionsFilter filter)
            throws IOException {
        return getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
                packageType, packageName, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get all package versions for package owned by authenticated user ({@code GET
     * /user/packages/{package_type}/{package_name}/versions}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType}, {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByAuthenticatedUser(
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubListPackageVersionsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_O_2,
                filter.toQueryParameters(),
                request,
                PACKAGE_VERSION_SPEC,
                packageType.value(),
                packageName);
    }

    /**
     * Get package version for authenticated user ({@code GET
     * /user/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackageVersion> getPackageVersionForAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final long packageVersionId)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(
                get(GET_PACKAGE_VERSION_FOR_AUTHENTICATED_US, packageType.value(), packageName, packageVersionId),
                GitHubPackageVersion.class);
    }

    /**
     * Delete package version for authenticated user ({@code DELETE
     * /user/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageVersionForAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final long packageVersionId)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(
                delete(GET_PACKAGE_VERSION_FOR_AUTHENTICATED_US, packageType.value(), packageName, packageVersionId));
    }

    /**
     * Restore package version for authenticated user ({@code POST
     * /user/packages/{package_type}/{package_name}/versions/{package_version_id}/restore}).
     *
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageVersionForAuthenticatedUser(
            final GitHubPackageType packageType, final String packageName, final long packageVersionId)
            throws IOException {
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(post(RESTORE_PACKAGE_VERSION_FOR_AUTHENTICATE, packageType.value(), packageName, packageVersionId));
    }

    /**
     * List docker migration conflicting packages for user ({@code GET /users/{username}/docker/conflicts}).
     *
     * @param username the username
     * @return the items
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubPackage> listDockerMigrationConflictingPackagesForUser(final String username) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(get(LIST_DOCKER_MIGRATION_CONFLICTING_PACK_3, username), PACKAGE_LIST_TYPE);
    }

    /**
     * List packages for user ({@code GET /users/{username}/packages}).
     *
     * @param username the username
     * @param filter the query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForUser(final String username, final GitHubListPackagesFilter filter)
            throws IOException {
        return listPackagesForUser(username, filter, GitHubPageRequest.byPage());
    }

    /**
     * List packages for user ({@code GET /users/{username}/packages}).
     *
     * @param username the username
     * @param filter the query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubPackage> listPackagesForUser(
            final String username, final GitHubListPackagesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(LIST_PACKAGES_FOR_USER, filter.toQueryParameters(), request, PACKAGE_SPEC, username);
    }

    /**
     * Get package for user ({@code GET /users/{username}/packages/{package_type}/{package_name}}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackage> getPackageForUser(
            final String username, final GitHubPackageType packageType, final String packageName) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(get(GET_PACKAGE_FOR_USER, username, packageType.value(), packageName), GitHubPackage.class);
    }

    /**
     * Delete package for user ({@code DELETE /users/{username}/packages/{package_type}/{package_name}}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageForUser(
            final String username, final GitHubPackageType packageType, final String packageName) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(delete(GET_PACKAGE_FOR_USER, username, packageType.value(), packageName));
    }

    /**
     * Restore package for user ({@code POST /users/{username}/packages/{package_type}/{package_name}/restore}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForUser(
            final String username, final GitHubPackageType packageType, final String packageName) throws IOException {
        restorePackageForUser(username, packageType, packageName, GitHubRestorePackageFilter.empty());
    }

    /**
     * Restore package for user ({@code POST /users/{username}/packages/{package_type}/{package_name}/restore}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} or {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageForUser(
            final String username,
            final GitHubPackageType packageType,
            final String packageName,
            final GitHubRestorePackageFilter filter)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(post(RESTORE_PACKAGE_FOR_USER, username, packageType.value(), packageName)
                .withQuery(filter.toQueryParameters()));
    }

    /**
     * Get all package versions for package owned by user ({@code GET
     * /users/{username}/packages/{package_type}/{package_name}/versions}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @return the items
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubPackageVersion> getAllPackageVersionsForPackageOwnedByUser(
            final String username, final GitHubPackageType packageType, final String packageName) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.fetch(
                get(GET_ALL_PACKAGE_VERSIONS_FOR_PACKAGE_O_3, username, packageType.value(), packageName),
                PACKAGE_VERSION_LIST_TYPE);
    }

    /**
     * Get package version for user ({@code GET
     * /users/{username}/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubPackageVersion> getPackageVersionForUser(
            final String username,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(
                get(GET_PACKAGE_VERSION_FOR_USER, username, packageType.value(), packageName, packageVersionId),
                GitHubPackageVersion.class);
    }

    /**
     * Delete package version for user ({@code DELETE
     * /users/{username}/packages/{package_type}/{package_name}/versions/{package_version_id}}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePackageVersionForUser(
            final String username,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(delete(GET_PACKAGE_VERSION_FOR_USER, username, packageType.value(), packageName, packageVersionId));
    }

    /**
     * Restore package version for user ({@code POST
     * /users/{username}/packages/{package_type}/{package_name}/versions/{package_version_id}/restore}).
     *
     * @param username the username
     * @param packageType the package_type
     * @param packageName the package_name
     * @param packageVersionId the package_version_id
     * @throws IllegalArgumentException if {@code username} or {@code packageName} is blank
     * @throws NullPointerException if {@code packageType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void restorePackageVersionForUser(
            final String username,
            final GitHubPackageType packageType,
            final String packageName,
            final long packageVersionId)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(packageType, PARAM_PACKAGETYPE);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(
                post(RESTORE_PACKAGE_VERSION_FOR_USER, username, packageType.value(), packageName, packageVersionId));
    }
}
