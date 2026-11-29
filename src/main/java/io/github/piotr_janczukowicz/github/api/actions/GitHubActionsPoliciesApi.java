package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

public final class GitHubActionsPoliciesApi extends GitHubResourceApi {
    private static final String GHES_VERSIONS_SINCE_3_23 = "3.23";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_ORG_ACTIONS_POLICIES = PathTemplate.of("/orgs/{org}/actions/policies");
    private static final PathTemplate GET_ORG_ACTIONS_POLICY =
            PathTemplate.of("/orgs/{org}/actions/policies/{policy_id}");
    private static final PathTemplate GET_REPO_ACTIONS_POLICIES =
            PathTemplate.of("/repos/{owner}/{repo}/actions/policies");
    private static final PathTemplate GET_REPO_ACTIONS_POLICY =
            PathTemplate.of("/repos/{owner}/{repo}/actions/policies/{policy_id}");
    private static final PathTemplate GET_ENTERPRISE_ACTIONS_POLICIES =
            PathTemplate.of("/enterprises/{enterprise}/actions/policies");
    private static final PathTemplate GET_ENTERPRISE_ACTIONS_POLICY =
            PathTemplate.of("/enterprises/{enterprise}/actions/policies/{policy_id}");
    private static final GitHubListSpec<GitHubActionsPolicy> ACTIONS_POLICIES_SPEC = GitHubListSpec.wrapped(
            GitHubPageRequestKindValidators.PAGE,
            GitHubActionsPolicies.class,
            GitHubActionsPolicies::policies,
            GitHubActionsPolicies::totalCount);
    private static final GitHubListSpec<GitHubActionsPolicy> ACTIONS_POLICIES_FOR_ENTERPRISE_SPEC =
            GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubActionsPoliciesForEnterprise.class,
                    GitHubActionsPoliciesForEnterprise::policies,
                    GitHubActionsPoliciesForEnterprise::totalCount);

    public GitHubActionsPoliciesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get org actions policies ({@code GET /orgs/{org}/actions/policies}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getOrgActionsPolicies(final String org) throws IOException {
        return getOrgActionsPolicies(org, GitHubGetOrgActionsPoliciesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get org actions policies ({@code GET /orgs/{org}/actions/policies}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getOrgActionsPolicies(final String org, final GitHubPageRequest request)
            throws IOException {
        return getOrgActionsPolicies(org, GitHubGetOrgActionsPoliciesFilter.empty(), request);
    }

    /**
     * Get org actions policies ({@code GET /orgs/{org}/actions/policies}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getOrgActionsPolicies(
            final String org, final GitHubGetOrgActionsPoliciesFilter filter) throws IOException {
        return getOrgActionsPolicies(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get org actions policies ({@code GET /orgs/{org}/actions/policies}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getOrgActionsPolicies(
            final String org, final GitHubGetOrgActionsPoliciesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(GET_ORG_ACTIONS_POLICIES, filter.toQueryParameters(), request, ACTIONS_POLICIES_SPEC, org);
    }

    /**
     * Create org actions policy ({@code POST /orgs/{org}/actions/policies}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy createOrgActionsPolicy(
            final String org, final GitHubCreateOrgActionsPolicyPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_ORG_ACTIONS_POLICIES, org), payload), GitHubActionsPolicy.class);
    }

    /**
     * Get org actions policy ({@code GET /orgs/{org}/actions/policies/{policy_id}}).
     *
     * @param org the org
     * @param policyId the policy_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public Optional<GitHubActionsPolicy> getOrgActionsPolicy(final String org, final long policyId) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_ORG_ACTIONS_POLICY, org, policyId), GitHubActionsPolicy.class);
    }

    /**
     * Update org actions policy ({@code PUT /orgs/{org}/actions/policies/{policy_id}}).
     *
     * @param org the org
     * @param policyId the policy_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy updateOrgActionsPolicy(
            final String org, final long policyId, final GitHubUpdateOrgActionsPolicyPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_ORG_ACTIONS_POLICY, org, policyId), payload), GitHubActionsPolicy.class);
    }

    /**
     * Delete org actions policy ({@code DELETE /orgs/{org}/actions/policies/{policy_id}}).
     *
     * @param org the org
     * @param policyId the policy_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void deleteOrgActionsPolicy(final String org, final long policyId) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ORG_ACTIONS_POLICY, org, policyId));
    }

    /**
     * Get repo actions policies ({@code GET /repos/{owner}/{repo}/actions/policies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getRepoActionsPolicies(final String owner, final String repo)
            throws IOException {
        return getRepoActionsPolicies(
                owner, repo, GitHubGetRepoActionsPoliciesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get repo actions policies ({@code GET /repos/{owner}/{repo}/actions/policies}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getRepoActionsPolicies(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return getRepoActionsPolicies(owner, repo, GitHubGetRepoActionsPoliciesFilter.empty(), request);
    }

    /**
     * Get repo actions policies ({@code GET /repos/{owner}/{repo}/actions/policies}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getRepoActionsPolicies(
            final String owner, final String repo, final GitHubGetRepoActionsPoliciesFilter filter) throws IOException {
        return getRepoActionsPolicies(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get repo actions policies ({@code GET /repos/{owner}/{repo}/actions/policies}).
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
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getRepoActionsPolicies(
            final String owner,
            final String repo,
            final GitHubGetRepoActionsPoliciesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_REPO_ACTIONS_POLICIES, filter.toQueryParameters(), request, ACTIONS_POLICIES_SPEC, owner, repo);
    }

    /**
     * Create repo actions policy ({@code POST /repos/{owner}/{repo}/actions/policies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy createRepoActionsPolicy(
            final String owner, final String repo, final GitHubCreateRepoActionsPolicyPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_REPO_ACTIONS_POLICIES, owner, repo), payload), GitHubActionsPolicy.class);
    }

    /**
     * Get repo actions policy ({@code GET /repos/{owner}/{repo}/actions/policies/{policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param policyId the policy_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public Optional<GitHubActionsPolicy> getRepoActionsPolicy(
            final String owner, final String repo, final long policyId) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(get(GET_REPO_ACTIONS_POLICY, owner, repo, policyId), GitHubActionsPolicy.class);
    }

    /**
     * Update repo actions policy ({@code PUT /repos/{owner}/{repo}/actions/policies/{policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param policyId the policy_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy updateRepoActionsPolicy(
            final String owner,
            final String repo,
            final long policyId,
            final GitHubUpdateRepoActionsPolicyPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_REPO_ACTIONS_POLICY, owner, repo, policyId), payload), GitHubActionsPolicy.class);
    }

    /**
     * Delete repo actions policy ({@code DELETE /repos/{owner}/{repo}/actions/policies/{policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param policyId the policy_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void deleteRepoActionsPolicy(final String owner, final String repo, final long policyId) throws IOException {
        requireFlavor(GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_REPO_ACTIONS_POLICY, owner, repo, policyId));
    }

    /**
     * Get enterprise actions policies ({@code GET /enterprises/{enterprise}/actions/policies}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getEnterpriseActionsPolicies(final String enterprise) throws IOException {
        return getEnterpriseActionsPolicies(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * Get enterprise actions policies ({@code GET /enterprises/{enterprise}/actions/policies}).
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
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubPage<GitHubActionsPolicy> getEnterpriseActionsPolicies(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                GET_ENTERPRISE_ACTIONS_POLICIES, Map.of(), request, ACTIONS_POLICIES_FOR_ENTERPRISE_SPEC, enterprise);
    }

    /**
     * Create enterprise actions policy ({@code POST /enterprises/{enterprise}/actions/policies}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy createEnterpriseActionsPolicy(
            final String enterprise, final GitHubCreateEnterpriseActionsPolicyPayload payload) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_ENTERPRISE_ACTIONS_POLICIES, enterprise), payload), GitHubActionsPolicy.class);
    }

    /**
     * Get enterprise actions policy ({@code GET /enterprises/{enterprise}/actions/policies/{policy_id}}).
     *
     * @param enterprise the enterprise
     * @param policyId the policy_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public Optional<GitHubActionsPolicy> getEnterpriseActionsPolicy(final String enterprise, final long policyId)
            throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(get(GET_ENTERPRISE_ACTIONS_POLICY, enterprise, policyId), GitHubActionsPolicy.class);
    }

    /**
     * Update enterprise actions policy ({@code PUT /enterprises/{enterprise}/actions/policies/{policy_id}}).
     *
     * @param enterprise the enterprise
     * @param policyId the policy_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public GitHubActionsPolicy updateEnterpriseActionsPolicy(
            final String enterprise, final long policyId, final GitHubUpdateEnterpriseActionsPolicyPayload payload)
            throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_ENTERPRISE_ACTIONS_POLICY, enterprise, policyId), payload),
                GitHubActionsPolicy.class);
    }

    /**
     * Delete enterprise actions policy ({@code DELETE /enterprises/{enterprise}/actions/policies/{policy_id}}).
     *
     * @param enterprise the enterprise
     * @param policyId the policy_id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    @GhesVersions(since = GHES_VERSIONS_SINCE_3_23)
    public void deleteEnterpriseActionsPolicy(final String enterprise, final long policyId) throws IOException {
        requireFlavor(GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireGhesVersion(GHES_VERSIONS_SINCE_3_23, "");
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_ENTERPRISE_ACTIONS_POLICY, enterprise, policyId));
    }
}
