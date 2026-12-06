package io.github.piotr_janczukowicz.github.api.actions;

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

public final class GitHubActionsCacheApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_EN =
            PathTemplate.of("/enterprises/{enterprise}/actions/cache/retention-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ENTE =
            PathTemplate.of("/enterprises/{enterprise}/actions/cache/storage-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_OR =
            PathTemplate.of("/organizations/{org}/actions/cache/retention-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ORGA =
            PathTemplate.of("/organizations/{org}/actions/cache/storage-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/cache/usage");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE_BY_REPO_FOR_ORG =
            PathTemplate.of("/orgs/{org}/actions/cache/usage-by-repository");
    private static final PathTemplate GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_RE =
            PathTemplate.of("/repos/{owner}/{repo}/actions/cache/retention-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/actions/cache/storage-limit");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE =
            PathTemplate.of("/repos/{owner}/{repo}/actions/cache/usage");
    private static final PathTemplate GET_ACTIONS_CACHE_LIST = PathTemplate.of("/repos/{owner}/{repo}/actions/caches");
    private static final PathTemplate DELETE_ACTIONS_CACHE_BY_ID =
            PathTemplate.of("/repos/{owner}/{repo}/actions/caches/{cache_id}");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/actions/cache/usage");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE_POLICY_FOR_ENTER =
            PathTemplate.of("/enterprises/{enterprise}/actions/cache/usage-policy");
    private static final PathTemplate GET_ACTIONS_CACHE_USAGE_POLICY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/cache/usage-policy");
    private static final GitHubListSpec<GitHubActionsCacheUsageByRepository> ACTIONS_CACHE_USAGES_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubActionsCacheUsages.class,
                    GitHubActionsCacheUsages::repositoryCacheUsages,
                    GitHubActionsCacheUsages::totalCount);
    private static final GitHubListSpec<GitHubActionsCache> ACTIONS_CACHE_LIST_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.PAGE),
            GitHubActionsCacheList.class,
            GitHubActionsCacheList::actionsCaches,
            GitHubActionsCacheList::totalCount);

    public GitHubActionsCacheApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get actions cache retention limit for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/cache/retention-limit}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsCacheRetentionLimitForEnterprise getActionsCacheRetentionLimitForEnterprise(
            final String enterprise) throws IOException {
        requireFlavor(
                "actions/get-actions-cache-retention-limit-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_EN, enterprise),
                GitHubActionsCacheRetentionLimitForEnterprise.class);
    }

    /**
     * Set actions cache retention limit for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/cache/retention-limit}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheRetentionLimitForEnterprise(
            final String enterprise, final GitHubActionsCacheRetentionLimitForEnterprise payload) throws IOException {
        requireFlavor(
                "actions/set-actions-cache-retention-limit-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_EN, enterprise), payload));
    }

    /**
     * Get actions cache storage limit for enterprise ({@code GET
     * /enterprises/{enterprise}/actions/cache/storage-limit}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsCacheStorageLimitForEnterprise getActionsCacheStorageLimitForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/get-actions-cache-storage-limit-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ENTE, enterprise),
                GitHubActionsCacheStorageLimitForEnterprise.class);
    }

    /**
     * Set actions cache storage limit for enterprise ({@code PUT
     * /enterprises/{enterprise}/actions/cache/storage-limit}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheStorageLimitForEnterprise(
            final String enterprise, final GitHubActionsCacheStorageLimitForEnterprise payload) throws IOException {
        requireFlavor("actions/set-actions-cache-storage-limit-for-enterprise", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ENTE, enterprise), payload));
    }

    /**
     * Get actions cache retention limit for organization ({@code GET
     * /organizations/{org}/actions/cache/retention-limit}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsCacheRetentionLimitForOrganization getActionsCacheRetentionLimitForOrganization(
            final String org) throws IOException {
        requireFlavor(
                "actions/get-actions-cache-retention-limit-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_OR, org),
                GitHubActionsCacheRetentionLimitForOrganization.class);
    }

    /**
     * Set actions cache retention limit for organization ({@code PUT
     * /organizations/{org}/actions/cache/retention-limit}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheRetentionLimitForOrganization(
            final String org, final GitHubActionsCacheRetentionLimitForOrganization payload) throws IOException {
        requireFlavor(
                "actions/set-actions-cache-retention-limit-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_OR, org), payload));
    }

    /**
     * Get actions cache storage limit for organization ({@code GET /organizations/{org}/actions/cache/storage-limit}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubActionsCacheStorageLimitForOrganization getActionsCacheStorageLimitForOrganization(final String org)
            throws IOException {
        requireFlavor(
                "actions/get-actions-cache-storage-limit-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ORGA, org),
                GitHubActionsCacheStorageLimitForOrganization.class);
    }

    /**
     * Set actions cache storage limit for organization ({@code PUT /organizations/{org}/actions/cache/storage-limit}).
     *
     * @param org the org
     * @param payload the request body
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheStorageLimitForOrganization(
            final String org, final GitHubActionsCacheStorageLimitForOrganization payload) throws IOException {
        requireFlavor(
                "actions/set-actions-cache-storage-limit-for-organization", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_ORGA, org), payload));
    }

    /**
     * Get actions cache usage for org ({@code GET /orgs/{org}/actions/cache/usage}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsCacheUsageOrgEnterprise getActionsCacheUsageForOrg(final String org) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_ACTIONS_CACHE_USAGE_FOR_ORG, org), GitHubActionsCacheUsageOrgEnterprise.class);
    }

    /**
     * Get actions cache usage by repo for org ({@code GET /orgs/{org}/actions/cache/usage-by-repository}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsCacheUsageByRepository> getActionsCacheUsageByRepoForOrg(final String org)
            throws IOException {
        return getActionsCacheUsageByRepoForOrg(org, GitHubPageRequest.byPage());
    }

    /**
     * Get actions cache usage by repo for org ({@code GET /orgs/{org}/actions/cache/usage-by-repository}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsCacheUsageByRepository> getActionsCacheUsageByRepoForOrg(
            final String org, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(GET_ACTIONS_CACHE_USAGE_BY_REPO_FOR_ORG, Map.of(), request, ACTIONS_CACHE_USAGES_SPEC, org);
    }

    /**
     * Get actions cache retention limit for repository ({@code GET
     * /repos/{owner}/{repo}/actions/cache/retention-limit}).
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
    public GitHubActionsCacheRetentionLimitForRepository getActionsCacheRetentionLimitForRepository(
            final String owner, final String repo) throws IOException {
        requireFlavor(
                "actions/get-actions-cache-retention-limit-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_RE, owner, repo),
                GitHubActionsCacheRetentionLimitForRepository.class);
    }

    /**
     * Set actions cache retention limit for repository ({@code PUT
     * /repos/{owner}/{repo}/actions/cache/retention-limit}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheRetentionLimitForRepository(
            final String owner, final String repo, final GitHubActionsCacheRetentionLimitForRepository payload)
            throws IOException {
        requireFlavor(
                "actions/set-actions-cache-retention-limit-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_RETENTION_LIMIT_FOR_RE, owner, repo), payload));
    }

    /**
     * Get actions cache storage limit for repository ({@code GET /repos/{owner}/{repo}/actions/cache/storage-limit}).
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
    public GitHubActionsCacheStorageLimitForRepository getActionsCacheStorageLimitForRepository(
            final String owner, final String repo) throws IOException {
        requireFlavor("actions/get-actions-cache-storage-limit-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_REPO, owner, repo),
                GitHubActionsCacheStorageLimitForRepository.class);
    }

    /**
     * Set actions cache storage limit for repository ({@code PUT /repos/{owner}/{repo}/actions/cache/storage-limit}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void setActionsCacheStorageLimitForRepository(
            final String owner, final String repo, final GitHubActionsCacheStorageLimitForRepository payload)
            throws IOException {
        requireFlavor("actions/set-actions-cache-storage-limit-for-repository", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(put(GET_ACTIONS_CACHE_STORAGE_LIMIT_FOR_REPO, owner, repo), payload));
    }

    /**
     * Get actions cache usage ({@code GET /repos/{owner}/{repo}/actions/cache/usage}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsCacheUsageByRepository getActionsCacheUsage(final String owner, final String repo)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(get(GET_ACTIONS_CACHE_USAGE, owner, repo), GitHubActionsCacheUsageByRepository.class);
    }

    /**
     * Get actions cache list ({@code GET /repos/{owner}/{repo}/actions/caches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubActionsCache> getActionsCacheList(final String owner, final String repo)
            throws IOException {
        return getActionsCacheList(owner, repo, GitHubListActionsCachesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get actions cache list ({@code GET /repos/{owner}/{repo}/actions/caches}).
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
    public GitHubPage<GitHubActionsCache> getActionsCacheList(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return getActionsCacheList(owner, repo, GitHubListActionsCachesFilter.empty(), request);
    }

    /**
     * Get actions cache list ({@code GET /repos/{owner}/{repo}/actions/caches}).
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
    public GitHubPage<GitHubActionsCache> getActionsCacheList(
            final String owner, final String repo, final GitHubListActionsCachesFilter filter) throws IOException {
        return getActionsCacheList(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get actions cache list ({@code GET /repos/{owner}/{repo}/actions/caches}).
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
    public GitHubPage<GitHubActionsCache> getActionsCacheList(
            final String owner,
            final String repo,
            final GitHubListActionsCachesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(GET_ACTIONS_CACHE_LIST, filter.toQueryParameters(), request, ACTIONS_CACHE_LIST_SPEC, owner, repo);
    }

    /**
     * Delete actions cache by key ({@code DELETE /repos/{owner}/{repo}/actions/caches}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubActionsCacheList deleteActionsCacheByKey(
            final String owner, final String repo, final GitHubDeleteActionsCacheByKeyFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        return caller.fetch(
                delete(GET_ACTIONS_CACHE_LIST, owner, repo).withQuery(filter.toQueryParameters()),
                GitHubActionsCacheList.class);
    }

    /**
     * Delete actions cache by id ({@code DELETE /repos/{owner}/{repo}/actions/caches/{cache_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param cacheId the cache id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteActionsCacheById(final String owner, final String repo, final long cacheId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(DELETE_ACTIONS_CACHE_BY_ID, owner, repo, cacheId));
    }

    /**
     * Get actions cache usage for enterprise ({@code GET /enterprises/{enterprise}/actions/cache/usage}).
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
    public GitHubActionsCacheUsageOrgEnterprise getActionsCacheUsageForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/get-actions-cache-usage-for-enterprise", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_USAGE_FOR_ENTERPRISE, enterprise), GitHubActionsCacheUsageOrgEnterprise.class);
    }

    /**
     * Get actions cache usage policy for enterprise ({@code GET /enterprises/{enterprise}/actions/cache/usage-policy}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubActionsCacheUsagePolicyEnterprise getActionsCacheUsagePolicyForEnterprise(final String enterprise)
            throws IOException {
        requireFlavor("actions/get-actions-cache-usage-policy-for-enterprise", GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_USAGE_POLICY_FOR_ENTER, enterprise),
                GitHubActionsCacheUsagePolicyEnterprise.class);
    }

    /**
     * Set actions cache usage policy for enterprise ({@code PATCH
     * /enterprises/{enterprise}/actions/cache/usage-policy}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void setActionsCacheUsagePolicyForEnterprise(
            final String enterprise, final GitHubActionsCacheUsagePolicyEnterprise payload) throws IOException {
        requireFlavor("actions/set-actions-cache-usage-policy-for-enterprise", GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_ACTIONS_CACHE_USAGE_POLICY_FOR_ENTER, enterprise), payload));
    }

    /**
     * Get actions cache usage policy ({@code GET /repos/{owner}/{repo}/actions/cache/usage-policy}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubActionsCacheUsagePolicyForRepository getActionsCacheUsagePolicy(final String owner, final String repo)
            throws IOException {
        requireFlavor("actions/get-actions-cache-usage-policy", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(
                get(GET_ACTIONS_CACHE_USAGE_POLICY, owner, repo), GitHubActionsCacheUsagePolicyForRepository.class);
    }

    /**
     * Set actions cache usage policy ({@code PATCH /repos/{owner}/{repo}/actions/cache/usage-policy}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public void setActionsCacheUsagePolicy(
            final String owner, final String repo, final GitHubActionsCacheUsagePolicyForRepository payload)
            throws IOException {
        requireFlavor("actions/set-actions-cache-usage-policy", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(patch(GET_ACTIONS_CACHE_USAGE_POLICY, owner, repo), payload));
    }
}
