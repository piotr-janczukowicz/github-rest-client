package io.github.piotr_janczukowicz.github.api.organizations;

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

public final class GitHubOrganizationsRuleSuitesApi extends GitHubResourceApi {
    private static final PathTemplate GET_ORG_RULE_SUITES = PathTemplate.of("/orgs/{org}/rulesets/rule-suites");
    private static final PathTemplate GET_ORG_RULE_SUITE =
            PathTemplate.of("/orgs/{org}/rulesets/rule-suites/{rule_suite_id}");
    private static final JsonType<List<GitHubRuleSuiteListItem>> RULE_SUITE_LIST_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubRuleSuiteListItem.class);
    private static final GitHubListSpec<GitHubRuleSuiteListItem> RULE_SUITE_LIST_ITEM_SPEC =
            GitHubListSpec.pages(RULE_SUITE_LIST_ITEM_LIST_TYPE);

    public GitHubOrganizationsRuleSuitesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get org rule suites ({@code GET /orgs/{org}/rulesets/rule-suites}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRuleSuiteListItem> getOrgRuleSuites(final String org) throws IOException {
        return getOrgRuleSuites(org, GitHubListOrgRuleSuitesFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get org rule suites ({@code GET /orgs/{org}/rulesets/rule-suites}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRuleSuiteListItem> getOrgRuleSuites(final String org, final GitHubPageRequest request)
            throws IOException {
        return getOrgRuleSuites(org, GitHubListOrgRuleSuitesFilter.empty(), request);
    }

    /**
     * Get org rule suites ({@code GET /orgs/{org}/rulesets/rule-suites}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRuleSuiteListItem> getOrgRuleSuites(
            final String org, final GitHubListOrgRuleSuitesFilter filter) throws IOException {
        return getOrgRuleSuites(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get org rule suites ({@code GET /orgs/{org}/rulesets/rule-suites}).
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
    public GitHubPage<GitHubRuleSuiteListItem> getOrgRuleSuites(
            final String org, final GitHubListOrgRuleSuitesFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(GET_ORG_RULE_SUITES, filter.toQueryParameters(), request, RULE_SUITE_LIST_ITEM_SPEC, org);
    }

    /**
     * Get org rule suite ({@code GET /orgs/{org}/rulesets/rule-suites/{rule_suite_id}}).
     *
     * @param org the org
     * @param ruleSuiteId the rule_suite_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRuleSuite> getOrgRuleSuite(final String org, final long ruleSuiteId) throws IOException {
        return getOrgRuleSuite(org, ruleSuiteId, GitHubGetOrgRuleSuiteFilter.empty());
    }

    /**
     * Get org rule suite ({@code GET /orgs/{org}/rulesets/rule-suites/{rule_suite_id}}).
     *
     * @param org the org
     * @param ruleSuiteId the rule_suite_id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRuleSuite> getOrgRuleSuite(
            final String org, final long ruleSuiteId, final GitHubGetOrgRuleSuiteFilter filter) throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        return caller.find(
                get(GET_ORG_RULE_SUITE, org, ruleSuiteId).withQuery(filter.toQueryParameters()), GitHubRuleSuite.class);
    }
}
