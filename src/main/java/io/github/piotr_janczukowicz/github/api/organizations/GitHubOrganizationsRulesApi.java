package io.github.piotr_janczukowicz.github.api.organizations;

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

public final class GitHubOrganizationsRulesApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final PathTemplate GET_ORG_RULESETS = PathTemplate.of("/orgs/{org}/rulesets");
    private static final PathTemplate GET_ORG_RULESET = PathTemplate.of("/orgs/{org}/rulesets/{ruleset_id}");
    private static final PathTemplate GET_ORG_RULESET_HISTORY =
            PathTemplate.of("/orgs/{org}/rulesets/{ruleset_id}/history");
    private static final PathTemplate GET_ORG_RULESET_VERSION =
            PathTemplate.of("/orgs/{org}/rulesets/{ruleset_id}/history/{version_id}");
    private static final JsonType<List<GitHubRepositoryRuleset>> REPOSITORY_RULESET_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryRuleset.class);
    private static final JsonType<List<GitHubRulesetVersion>> RULESET_VERSION_LIST_TYPE =
            JsonTypes.listOf(GitHubRulesetVersion.class);
    private static final GitHubListSpec<GitHubRepositoryRuleset> REPOSITORY_RULESET_SPEC =
            GitHubListSpec.pages(REPOSITORY_RULESET_LIST_TYPE);
    private static final GitHubListSpec<GitHubRulesetVersion> RULESET_VERSION_SPEC =
            GitHubListSpec.pages(RULESET_VERSION_LIST_TYPE);

    public GitHubOrganizationsRulesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get org rulesets ({@code GET /orgs/{org}/rulesets}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleset> getOrgRulesets(final String org) throws IOException {
        return getOrgRulesets(org, GitHubListOrgRulesetsFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * Get org rulesets ({@code GET /orgs/{org}/rulesets}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleset> getOrgRulesets(final String org, final GitHubPageRequest request)
            throws IOException {
        return getOrgRulesets(org, GitHubListOrgRulesetsFilter.empty(), request);
    }

    /**
     * Get org rulesets ({@code GET /orgs/{org}/rulesets}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRepositoryRuleset> getOrgRulesets(
            final String org, final GitHubListOrgRulesetsFilter filter) throws IOException {
        return getOrgRulesets(org, filter, GitHubPageRequest.byPage());
    }

    /**
     * Get org rulesets ({@code GET /orgs/{org}/rulesets}).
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
    public GitHubPage<GitHubRepositoryRuleset> getOrgRulesets(
            final String org, final GitHubListOrgRulesetsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(GET_ORG_RULESETS, filter.toQueryParameters(), request, REPOSITORY_RULESET_SPEC, org);
    }

    /**
     * Create org ruleset ({@code POST /orgs/{org}/rulesets}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryRuleset createOrgRuleset(final String org, final GitHubCreateOrgRulesetPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(post(GET_ORG_RULESETS, org), payload), GitHubRepositoryRuleset.class);
    }

    /**
     * Get org ruleset ({@code GET /orgs/{org}/rulesets/{ruleset_id}}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRepositoryRuleset> getOrgRuleset(final String org, final long rulesetId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_ORG_RULESET, org, rulesetId), GitHubRepositoryRuleset.class);
    }

    /**
     * Update org ruleset ({@code PUT /orgs/{org}/rulesets/{ruleset_id}}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryRuleset updateOrgRuleset(
            final String org, final long rulesetId, final GitHubUpdateOrgRulesetPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(caller.json(put(GET_ORG_RULESET, org, rulesetId), payload), GitHubRepositoryRuleset.class);
    }

    /**
     * Update org ruleset ({@code PUT /orgs/{org}/rulesets/{ruleset_id}}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubRepositoryRuleset updateOrgRuleset(final String org, final long rulesetId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(put(GET_ORG_RULESET, org, rulesetId), GitHubRepositoryRuleset.class);
    }

    /**
     * Delete org ruleset ({@code DELETE /orgs/{org}/rulesets/{ruleset_id}}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteOrgRuleset(final String org, final long rulesetId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ORG_RULESET, org, rulesetId));
    }

    /**
     * Get org ruleset history ({@code GET /orgs/{org}/rulesets/{ruleset_id}/history}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRulesetVersion> getOrgRulesetHistory(final String org, final long rulesetId)
            throws IOException {
        return getOrgRulesetHistory(org, rulesetId, GitHubPageRequest.byPage());
    }

    /**
     * Get org ruleset history ({@code GET /orgs/{org}/rulesets/{ruleset_id}/history}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubRulesetVersion> getOrgRulesetHistory(
            final String org, final long rulesetId, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return pageList(GET_ORG_RULESET_HISTORY, Map.of(), request, RULESET_VERSION_SPEC, org, rulesetId);
    }

    /**
     * Get org ruleset version ({@code GET /orgs/{org}/rulesets/{ruleset_id}/history/{version_id}}).
     *
     * @param org the org
     * @param rulesetId the ruleset_id
     * @param versionId the version_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubRulesetVersionWithState> getOrgRulesetVersion(
            final String org, final long rulesetId, final long versionId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(
                get(GET_ORG_RULESET_VERSION, org, rulesetId, versionId), GitHubRulesetVersionWithState.class);
    }
}
