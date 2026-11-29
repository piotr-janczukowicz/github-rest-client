package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

@SuppressWarnings("PMD.LinguisticNaming")
public final class GitHubBranchesBranchProtectionApi extends GitHubResourceApi {
    private static final String PARAM_BRANCH = "branch";
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate GET_BRANCH_PROTECTION =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection");
    private static final PathTemplate GET_ADMIN_BRANCH_PROTECTION =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/enforce_admins");
    private static final PathTemplate GET_PULL_REQUEST_REVIEW_PROTECTION =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/required_pull_request_reviews");
    private static final PathTemplate GET_COMMIT_SIGNATURE_PROTECTION =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/required_signatures");
    private static final PathTemplate GET_STATUS_CHECKS_PROTECTION =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/required_status_checks");
    private static final PathTemplate GET_ALL_STATUS_CHECK_CONTEXTS =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/required_status_checks/contexts");
    private static final PathTemplate GET_ACCESS_RESTRICTIONS =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/restrictions");
    private static final PathTemplate GET_APPS_WITH_ACCESS_TO_PROTECTED_BRANCH =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/restrictions/apps");
    private static final PathTemplate GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/restrictions/teams");
    private static final PathTemplate GET_USERS_WITH_ACCESS_TO_PROTECTED_BRANC =
            PathTemplate.of("/repos/{owner}/{repo}/branches/{+branch}/protection/restrictions/users");
    private static final JsonType<List<String>> STRING_LIST_TYPE = JsonTypes.listOf(String.class);
    private static final JsonType<List<GitHubIntegration>> INTEGRATION_LIST_TYPE =
            JsonTypes.listOf(GitHubIntegration.class);
    private static final JsonType<List<GitHubTeam>> TEAM_LIST_TYPE = JsonTypes.listOf(GitHubTeam.class);
    private static final JsonType<List<GitHubSimpleUser>> SIMPLE_USER_LIST_TYPE =
            JsonTypes.listOf(GitHubSimpleUser.class);

    public GitHubBranchesBranchProtectionApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get branch protection ({@code GET /repos/{owner}/{repo}/branches/{branch}/protection}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubBranchProtection> getBranchProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(get(GET_BRANCH_PROTECTION, owner, repo, branch), GitHubBranchProtection.class);
    }

    /**
     * Update branch protection ({@code PUT /repos/{owner}/{repo}/branches/{branch}/protection}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProtectedBranch updateBranchProtection(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUpdateBranchProtectionPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_BRANCH_PROTECTION, owner, repo, branch), payload), GitHubProtectedBranch.class);
    }

    /**
     * Delete branch protection ({@code DELETE /repos/{owner}/{repo}/branches/{branch}/protection}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteBranchProtection(final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_BRANCH_PROTECTION, owner, repo, branch));
    }

    /**
     * Get admin branch protection ({@code GET /repos/{owner}/{repo}/branches/{branch}/protection/enforce_admins}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProtectedBranchAdminEnforced> getAdminBranchProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(
                get(GET_ADMIN_BRANCH_PROTECTION, owner, repo, branch), GitHubProtectedBranchAdminEnforced.class);
    }

    /**
     * Set admin branch protection ({@code POST /repos/{owner}/{repo}/branches/{branch}/protection/enforce_admins}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProtectedBranchAdminEnforced setAdminBranchProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(
                post(GET_ADMIN_BRANCH_PROTECTION, owner, repo, branch), GitHubProtectedBranchAdminEnforced.class);
    }

    /**
     * Delete admin branch protection ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/enforce_admins}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteAdminBranchProtection(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_ADMIN_BRANCH_PROTECTION, owner, repo, branch));
    }

    /**
     * Get pull request review protection ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_pull_request_reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProtectedBranchPullRequestReview> getPullRequestReviewProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(
                get(GET_PULL_REQUEST_REVIEW_PROTECTION, owner, repo, branch),
                GitHubProtectedBranchPullRequestReview.class);
    }

    /**
     * Update pull request review protection ({@code PATCH
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_pull_request_reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProtectedBranchPullRequestReview updatePullRequestReviewProtection(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUpdatePullRequestReviewProtectionPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_PULL_REQUEST_REVIEW_PROTECTION, owner, repo, branch), payload),
                GitHubProtectedBranchPullRequestReview.class);
    }

    /**
     * Update pull request review protection ({@code PATCH
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_pull_request_reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProtectedBranchPullRequestReview updatePullRequestReviewProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(
                patch(GET_PULL_REQUEST_REVIEW_PROTECTION, owner, repo, branch),
                GitHubProtectedBranchPullRequestReview.class);
    }

    /**
     * Delete pull request review protection ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_pull_request_reviews}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deletePullRequestReviewProtection(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_PULL_REQUEST_REVIEW_PROTECTION, owner, repo, branch));
    }

    /**
     * Get commit signature protection ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_signatures}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProtectedBranchAdminEnforced> getCommitSignatureProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(
                get(GET_COMMIT_SIGNATURE_PROTECTION, owner, repo, branch), GitHubProtectedBranchAdminEnforced.class);
    }

    /**
     * Create commit signature protection ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_signatures}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProtectedBranchAdminEnforced createCommitSignatureProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(
                post(GET_COMMIT_SIGNATURE_PROTECTION, owner, repo, branch), GitHubProtectedBranchAdminEnforced.class);
    }

    /**
     * Delete commit signature protection ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_signatures}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteCommitSignatureProtection(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_COMMIT_SIGNATURE_PROTECTION, owner, repo, branch));
    }

    /**
     * Get status checks protection ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubStatusCheckPolicy> getStatusChecksProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(get(GET_STATUS_CHECKS_PROTECTION, owner, repo, branch), GitHubStatusCheckPolicy.class);
    }

    /**
     * Update status check protection ({@code PATCH
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubStatusCheckPolicy updateStatusCheckProtection(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUpdateStatusCheckProtectionPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_STATUS_CHECKS_PROTECTION, owner, repo, branch), payload),
                GitHubStatusCheckPolicy.class);
    }

    /**
     * Update status check protection ({@code PATCH
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubStatusCheckPolicy updateStatusCheckProtection(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(patch(GET_STATUS_CHECKS_PROTECTION, owner, repo, branch), GitHubStatusCheckPolicy.class);
    }

    /**
     * Remove status check protection ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeStatusCheckProtection(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_STATUS_CHECKS_PROTECTION, owner, repo, branch));
    }

    /**
     * Get all status check contexts ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> getAllStatusCheckContexts(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(get(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), STRING_LIST_TYPE);
    }

    /**
     * Add status check contexts ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> addStatusCheckContexts(
            final String owner, final String repo, final String branch, final GitHubStatusCheckContextsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), payload), STRING_LIST_TYPE);
    }

    /**
     * Add status check contexts ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> addStatusCheckContexts(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(post(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), STRING_LIST_TYPE);
    }

    /**
     * Set status check contexts ({@code PUT
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> setStatusCheckContexts(
            final String owner, final String repo, final String branch, final GitHubStatusCheckContextsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), payload), STRING_LIST_TYPE);
    }

    /**
     * Set status check contexts ({@code PUT
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> setStatusCheckContexts(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(put(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), STRING_LIST_TYPE);
    }

    /**
     * Remove status check contexts ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> removeStatusCheckContexts(
            final String owner, final String repo, final String branch, final GitHubStatusCheckContextsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), payload), STRING_LIST_TYPE);
    }

    /**
     * Remove status check contexts ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/required_status_checks/contexts}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> removeStatusCheckContexts(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(delete(GET_ALL_STATUS_CHECK_CONTEXTS, owner, repo, branch), STRING_LIST_TYPE);
    }

    /**
     * Get access restrictions ({@code GET /repos/{owner}/{repo}/branches/{branch}/protection/restrictions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubBranchRestrictionPolicy> getAccessRestrictions(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.find(get(GET_ACCESS_RESTRICTIONS, owner, repo, branch), GitHubBranchRestrictionPolicy.class);
    }

    /**
     * Delete access restrictions ({@code DELETE /repos/{owner}/{repo}/branches/{branch}/protection/restrictions}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteAccessRestrictions(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        caller.send(delete(GET_ACCESS_RESTRICTIONS, owner, repo, branch));
    }

    /**
     * Get apps with access to protected branch ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubIntegration> getAppsWithAccessToProtectedBranch(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(get(GET_APPS_WITH_ACCESS_TO_PROTECTED_BRANCH, owner, repo, branch), INTEGRATION_LIST_TYPE);
    }

    /**
     * Add app access restrictions ({@code POST /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubIntegration> addAppAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubAppAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_APPS_WITH_ACCESS_TO_PROTECTED_BRANCH, owner, repo, branch), payload),
                INTEGRATION_LIST_TYPE);
    }

    /**
     * Set app access restrictions ({@code PUT /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubIntegration> setAppAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubAppAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_APPS_WITH_ACCESS_TO_PROTECTED_BRANCH, owner, repo, branch), payload),
                INTEGRATION_LIST_TYPE);
    }

    /**
     * Remove app access restrictions ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/apps}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubIntegration> removeAppAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubAppAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(GET_APPS_WITH_ACCESS_TO_PROTECTED_BRANCH, owner, repo, branch), payload),
                INTEGRATION_LIST_TYPE);
    }

    /**
     * Get teams with access to protected branch ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> getTeamsWithAccessToProtectedBranch(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(get(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), TEAM_LIST_TYPE);
    }

    /**
     * Add team access restrictions ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> addTeamAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubTeamAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                TEAM_LIST_TYPE);
    }

    /**
     * Add team access restrictions ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> addTeamAccessRestrictions(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(post(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), TEAM_LIST_TYPE);
    }

    /**
     * Set team access restrictions ({@code PUT /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> setTeamAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubTeamAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                TEAM_LIST_TYPE);
    }

    /**
     * Set team access restrictions ({@code PUT /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> setTeamAccessRestrictions(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(put(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), TEAM_LIST_TYPE);
    }

    /**
     * Remove team access restrictions ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> removeTeamAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubTeamAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                TEAM_LIST_TYPE);
    }

    /**
     * Remove team access restrictions ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/teams}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubTeam> removeTeamAccessRestrictions(final String owner, final String repo, final String branch)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(delete(GET_TEAMS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), TEAM_LIST_TYPE);
    }

    /**
     * Get users with access to protected branch ({@code GET
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/users}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubSimpleUser> getUsersWithAccessToProtectedBranch(
            final String owner, final String repo, final String branch) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        return caller.fetch(get(GET_USERS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Add user access restrictions ({@code POST
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/users}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubSimpleUser> addUserAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUserAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_USERS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Set user access restrictions ({@code PUT /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/users}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubSimpleUser> setUserAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUserAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_USERS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                SIMPLE_USER_LIST_TYPE);
    }

    /**
     * Remove user access restrictions ({@code DELETE
     * /repos/{owner}/{repo}/branches/{branch}/protection/restrictions/users}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubSimpleUser> removeUserAccessRestrictions(
            final String owner,
            final String repo,
            final String branch,
            final GitHubUserAccessRestrictionsPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, PARAM_BRANCH);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(GET_USERS_WITH_ACCESS_TO_PROTECTED_BRANC, owner, repo, branch), payload),
                SIMPLE_USER_LIST_TYPE);
    }
}
