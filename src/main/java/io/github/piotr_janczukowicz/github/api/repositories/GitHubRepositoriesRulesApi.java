package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleset;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersion;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersionWithState;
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
import java.util.Map;
import java.util.Optional;

public final class GitHubRepositoriesRulesApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_REPO = "repo";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_BRANCH_RULES =
            PathTemplate.of("/repos/{owner}/{repo}/rules/branches/{+branch}");
    private static final PathTemplate GET_REPO_RULESETS = PathTemplate.of("/repos/{owner}/{repo}/rulesets");
    private static final PathTemplate GET_REPO_RULESET = PathTemplate.of("/repos/{owner}/{repo}/rulesets/{ruleset_id}");
    private static final PathTemplate GET_REPO_RULESET_HISTORY =
            PathTemplate.of("/repos/{owner}/{repo}/rulesets/{ruleset_id}/history");
    private static final PathTemplate GET_REPO_RULESET_VERSION =
            PathTemplate.of("/repos/{owner}/{repo}/rulesets/{ruleset_id}/history/{version_id}");
    private static final JsonType<List<GitHubRepositoryRuleDetailed>> REPOSITORY_RULE_DETAILED_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryRuleDetailed.class);
    private static final JsonType<List<GitHubRepositoryRuleset>> REPOSITORY_RULESET_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryRuleset.class);
    private static final JsonType<List<GitHubRulesetVersion>> RULESET_VERSION_LIST_TYPE =
            JsonTypes.listOf(GitHubRulesetVersion.class);
    private static final GitHubListSpec<GitHubRepositoryRuleDetailed> REPOSITORY_RULE_DETAILED_SPEC =
            GitHubListSpec.pages(REPOSITORY_RULE_DETAILED_LIST_TYPE);
    private static final GitHubListSpec<GitHubRepositoryRuleset> REPOSITORY_RULESET_SPEC =
            GitHubListSpec.pages(REPOSITORY_RULESET_LIST_TYPE);
    private static final GitHubListSpec<GitHubRulesetVersion> RULESET_VERSION_SPEC =
            GitHubListSpec.pages(RULESET_VERSION_LIST_TYPE);

    public GitHubRepositoriesRulesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get branch rules ({@code GET /repos/{owner}/{repo}/rules/branches/{branch}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleDetailed> getBranchRules(
            final String owner, final String repo, final String branch) throws IOException {
        return getBranchRules(owner, repo, branch, GitHubPageRequest.byPage());
    }

    /**
     * Get branch rules ({@code GET /repos/{owner}/{repo}/rules/branches/{branch}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param branch the branch
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code branch} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleDetailed> getBranchRules(
            final String owner, final String repo, final String branch, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(branch, "branch");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(GET_BRANCH_RULES, Map.of(), request, REPOSITORY_RULE_DETAILED_SPEC, owner, repo, branch);
    }

    /**
     * Get repo rulesets ({@code GET /repos/{owner}/{repo}/rulesets}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleset> getRepoRulesets(final String owner, final String repo)
            throws IOException {
        return getRepoRulesets(owner, repo, GitHubGetRepoRulesetsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get repo rulesets ({@code GET /repos/{owner}/{repo}/rulesets}).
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
    public GitHubPage<GitHubRepositoryRuleset> getRepoRulesets(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return getRepoRulesets(owner, repo, GitHubGetRepoRulesetsFilter.empty(), request);
    }

    /**
     * Get repo rulesets ({@code GET /repos/{owner}/{repo}/rulesets}).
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
    public GitHubPage<GitHubRepositoryRuleset> getRepoRulesets(
            final String owner, final String repo, final GitHubGetRepoRulesetsFilter filter) throws IOException {
        return getRepoRulesets(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get repo rulesets ({@code GET /repos/{owner}/{repo}/rulesets}).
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
    public GitHubPage<GitHubRepositoryRuleset> getRepoRulesets(
            final String owner,
            final String repo,
            final GitHubGetRepoRulesetsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return pageList(GET_REPO_RULESETS, filter.toQueryParameters(), request, REPOSITORY_RULESET_SPEC, owner, repo);
    }

    /**
     * Create repo ruleset ({@code POST /repos/{owner}/{repo}/rulesets}).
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
    public GitHubRepositoryRuleset createRepoRuleset(
            final String owner, final String repo, final GitHubCreateRepoRulesetPayload payload) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(GET_REPO_RULESETS, owner, repo), payload), GitHubRepositoryRuleset.class);
    }

    /**
     * Get repo ruleset ({@code GET /repos/{owner}/{repo}/rulesets/{ruleset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryRuleset> getRepoRuleset(final String owner, final String repo, final long rulesetId)
            throws IOException {
        return getRepoRuleset(owner, repo, rulesetId, GitHubGetRepoRulesetFilter.empty());
    }

    /**
     * Get repo ruleset ({@code GET /repos/{owner}/{repo}/rulesets/{ruleset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryRuleset> getRepoRuleset(
            final String owner, final String repo, final long rulesetId, final GitHubGetRepoRulesetFilter filter)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_REPO_RULESET, owner, repo, rulesetId).withQuery(filter.toQueryParameters()),
                GitHubRepositoryRuleset.class);
    }

    /**
     * Update repo ruleset ({@code PUT /repos/{owner}/{repo}/rulesets/{ruleset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryRuleset updateRepoRuleset(
            final String owner, final String repo, final long rulesetId, final GitHubUpdateRepoRulesetPayload payload)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_REPO_RULESET, owner, repo, rulesetId), payload), GitHubRepositoryRuleset.class);
    }

    /**
     * Update repo ruleset ({@code PUT /repos/{owner}/{repo}/rulesets/{ruleset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryRuleset updateRepoRuleset(final String owner, final String repo, final long rulesetId)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.fetch(put(GET_REPO_RULESET, owner, repo, rulesetId), GitHubRepositoryRuleset.class);
    }

    /**
     * Delete repo ruleset ({@code DELETE /repos/{owner}/{repo}/rulesets/{ruleset_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteRepoRuleset(final String owner, final String repo, final long rulesetId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        caller.send(delete(GET_REPO_RULESET, owner, repo, rulesetId));
    }

    /**
     * Get repo ruleset history ({@code GET /repos/{owner}/{repo}/rulesets/{ruleset_id}/history}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRulesetVersion> getRepoRulesetHistory(
            final String owner, final String repo, final long rulesetId) throws IOException {
        return getRepoRulesetHistory(owner, repo, rulesetId, GitHubPageRequest.byPage());
    }

    /**
     * Get repo ruleset history ({@code GET /repos/{owner}/{repo}/rulesets/{ruleset_id}/history}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRulesetVersion> getRepoRulesetHistory(
            final String owner, final String repo, final long rulesetId, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(GET_REPO_RULESET_HISTORY, Map.of(), request, RULESET_VERSION_SPEC, owner, repo, rulesetId);
    }

    /**
     * Get repo ruleset version ({@code GET /repos/{owner}/{repo}/rulesets/{ruleset_id}/history/{version_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param rulesetId the ruleset_id
     * @param versionId the version_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRulesetVersionWithState> getRepoRulesetVersion(
            final String owner, final String repo, final long rulesetId, final long versionId) throws IOException {
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        return caller.find(
                get(GET_REPO_RULESET_VERSION, owner, repo, rulesetId, versionId), GitHubRulesetVersionWithState.class);
    }
}
