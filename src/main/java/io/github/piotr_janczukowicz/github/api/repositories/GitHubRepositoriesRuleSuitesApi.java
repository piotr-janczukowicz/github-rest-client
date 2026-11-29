package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuite;
import io.github.piotr_janczukowicz.github.api.common.GitHubRuleSuiteListItem;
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

public final class GitHubRepositoriesRuleSuitesApi extends GitHubResourceApi {
    private static final PathTemplate GET_REPO_RULE_SUITES =
            PathTemplate.of("/repos/{owner}/{repo}/rulesets/rule-suites");
    private static final PathTemplate GET_REPO_RULE_SUITE =
            PathTemplate.of("/repos/{owner}/{repo}/rulesets/rule-suites/{rule_suite_id}");
    private static final JsonType<List<GitHubRuleSuiteListItem>> RULE_SUITE_LIST_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubRuleSuiteListItem.class);
    private static final GitHubListSpec<GitHubRuleSuiteListItem> RULE_SUITE_LIST_ITEM_SPEC =
            GitHubListSpec.pages(RULE_SUITE_LIST_ITEM_LIST_TYPE);

    public GitHubRepositoriesRuleSuitesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get repo rule suites ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRuleSuiteListItem> getRepoRuleSuites(final String owner, final String repo)
            throws IOException {
        return getRepoRuleSuites(owner, repo, GitHubGetRepoRuleSuitesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get repo rule suites ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites}).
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
    public GitHubPage<GitHubRuleSuiteListItem> getRepoRuleSuites(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return getRepoRuleSuites(owner, repo, GitHubGetRepoRuleSuitesFilter.empty(), request);
    }

    /**
     * Get repo rule suites ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites}).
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
    public GitHubPage<GitHubRuleSuiteListItem> getRepoRuleSuites(
            final String owner, final String repo, final GitHubGetRepoRuleSuitesFilter filter) throws IOException {
        return getRepoRuleSuites(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get repo rule suites ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites}).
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
    public GitHubPage<GitHubRuleSuiteListItem> getRepoRuleSuites(
            final String owner,
            final String repo,
            final GitHubGetRepoRuleSuitesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(
                GET_REPO_RULE_SUITES, filter.toQueryParameters(), request, RULE_SUITE_LIST_ITEM_SPEC, owner, repo);
    }

    /**
     * Get repo rule suite ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites/{rule_suite_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ruleSuiteId the rule_suite_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRuleSuite> getRepoRuleSuite(final String owner, final String repo, final long ruleSuiteId)
            throws IOException {
        return getRepoRuleSuite(owner, repo, ruleSuiteId, GitHubGetRepoRuleSuiteFilter.empty());
    }

    /**
     * Get repo rule suite ({@code GET /repos/{owner}/{repo}/rulesets/rule-suites/{rule_suite_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param ruleSuiteId the rule_suite_id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRuleSuite> getRepoRuleSuite(
            final String owner, final String repo, final long ruleSuiteId, final GitHubGetRepoRuleSuiteFilter filter)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_REPO_RULE_SUITE, owner, repo, ruleSuiteId).withQuery(filter.toQueryParameters()),
                GitHubRuleSuite.class);
    }
}
