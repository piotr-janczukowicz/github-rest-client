package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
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

public final class GitHubDeploymentsBranchPoliciesApi extends GitHubResourceApi {
    private static final String PARAM_ENVIRONMENTNAME = "environmentName";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_DEPLOYMENT_BRANCH_POLICIES =
            PathTemplate.of("/repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies");
    private static final PathTemplate GET_DEPLOYMENT_BRANCH_POLICY = PathTemplate.of(
            "/repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies/{branch_policy_id}");
    private static final GitHubListSpec<GitHubDeploymentBranchPolicy> DEPLOYMENT_BRANCH_POLICIES_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubDeploymentBranchPoliciesPage.class,
                    GitHubDeploymentBranchPoliciesPage::branchPolicies,
                    GitHubDeploymentBranchPoliciesPage::totalCount);

    public GitHubDeploymentsBranchPoliciesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List deployment branch policies ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeploymentBranchPolicy> listDeploymentBranchPolicies(
            final String owner, final String repo, final String environmentName) throws IOException {
        return listDeploymentBranchPolicies(owner, repo, environmentName, GitHubPageRequest.byPage());
    }

    /**
     * List deployment branch policies ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubDeploymentBranchPolicy> listDeploymentBranchPolicies(
            final String owner, final String repo, final String environmentName, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(request, "request");
        return pageList(
                LIST_DEPLOYMENT_BRANCH_POLICIES,
                Map.of(),
                request,
                DEPLOYMENT_BRANCH_POLICIES_PAGE_SPEC,
                owner,
                repo,
                environmentName);
    }

    /**
     * Create deployment branch policy ({@code POST
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDeploymentBranchPolicy createDeploymentBranchPolicy(
            final String owner,
            final String repo,
            final String environmentName,
            final GitHubCreateDeploymentBranchPolicyPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_DEPLOYMENT_BRANCH_POLICIES, owner, repo, environmentName), payload),
                GitHubDeploymentBranchPolicy.class);
    }

    /**
     * Get deployment branch policy ({@code GET
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies/{branch_policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param branchPolicyId the branch_policy_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubDeploymentBranchPolicy> getDeploymentBranchPolicy(
            final String owner, final String repo, final String environmentName, final long branchPolicyId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        return caller.find(
                get(GET_DEPLOYMENT_BRANCH_POLICY, owner, repo, environmentName, branchPolicyId),
                GitHubDeploymentBranchPolicy.class);
    }

    /**
     * Update deployment branch policy ({@code PUT
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies/{branch_policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param branchPolicyId the branch_policy_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubDeploymentBranchPolicy updateDeploymentBranchPolicy(
            final String owner,
            final String repo,
            final String environmentName,
            final long branchPolicyId,
            final GitHubUpdateDeploymentBranchPolicyPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_DEPLOYMENT_BRANCH_POLICY, owner, repo, environmentName, branchPolicyId), payload),
                GitHubDeploymentBranchPolicy.class);
    }

    /**
     * Delete deployment branch policy ({@code DELETE
     * /repos/{owner}/{repo}/environments/{environment_name}/deployment-branch-policies/{branch_policy_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param environmentName the environment_name
     * @param branchPolicyId the branch_policy_id
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code environmentName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteDeploymentBranchPolicy(
            final String owner, final String repo, final String environmentName, final long branchPolicyId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(environmentName, PARAM_ENVIRONMENTNAME);
        caller.send(delete(GET_DEPLOYMENT_BRANCH_POLICY, owner, repo, environmentName, branchPolicyId));
    }
}
