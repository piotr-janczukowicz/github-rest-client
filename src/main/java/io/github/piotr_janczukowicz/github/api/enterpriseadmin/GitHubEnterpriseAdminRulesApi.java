package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleset;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersion;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersionWithState;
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
import java.util.Optional;

public final class GitHubEnterpriseAdminRulesApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final PathTemplate CREATE_ENTERPRISE_RULESET = PathTemplate.of("/enterprises/{enterprise}/rulesets");
    private static final PathTemplate GET_ENTERPRISE_RULESET =
            PathTemplate.of("/enterprises/{enterprise}/rulesets/{ruleset_id}");
    private static final PathTemplate GET_ENTERPRISE_RULESET_HISTORY =
            PathTemplate.of("/enterprises/{enterprise}/rulesets/{ruleset_id}/history");
    private static final PathTemplate GET_ENTERPRISE_RULESET_VERSION =
            PathTemplate.of("/enterprises/{enterprise}/rulesets/{ruleset_id}/history/{version_id}");
    private static final JsonType<List<GitHubRulesetVersion>> RULESET_VERSION_LIST_TYPE =
            JsonTypes.listOf(GitHubRulesetVersion.class);
    private static final GitHubListSpec<GitHubRulesetVersion> RULESET_VERSION_SPEC =
            GitHubListSpec.pages(RULESET_VERSION_LIST_TYPE);

    public GitHubEnterpriseAdminRulesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create enterprise ruleset ({@code POST /enterprises/{enterprise}/rulesets}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRepositoryRuleset createEnterpriseRuleset(
            final String enterprise, final GitHubCreateEnterpriseRulesetPayload payload) throws IOException {
        requireFlavor("repos/create-enterprise-ruleset", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_ENTERPRISE_RULESET, enterprise), payload), GitHubRepositoryRuleset.class);
    }

    /**
     * Get enterprise ruleset ({@code GET /enterprises/{enterprise}/rulesets/{ruleset_id}}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubRepositoryRuleset> getEnterpriseRuleset(final String enterprise, final long rulesetId)
            throws IOException {
        requireFlavor("repos/get-enterprise-ruleset", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(get(GET_ENTERPRISE_RULESET, enterprise, rulesetId), GitHubRepositoryRuleset.class);
    }

    /**
     * Update enterprise ruleset ({@code PUT /enterprises/{enterprise}/rulesets/{ruleset_id}}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRepositoryRuleset updateEnterpriseRuleset(
            final String enterprise, final long rulesetId, final GitHubUpdateEnterpriseRulesetPayload payload)
            throws IOException {
        requireFlavor("repos/update-enterprise-ruleset", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(put(GET_ENTERPRISE_RULESET, enterprise, rulesetId), payload),
                GitHubRepositoryRuleset.class);
    }

    /**
     * Update enterprise ruleset ({@code PUT /enterprises/{enterprise}/rulesets/{ruleset_id}}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRepositoryRuleset updateEnterpriseRuleset(final String enterprise, final long rulesetId)
            throws IOException {
        requireFlavor("repos/update-enterprise-ruleset", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.fetch(put(GET_ENTERPRISE_RULESET, enterprise, rulesetId), GitHubRepositoryRuleset.class);
    }

    /**
     * Delete enterprise ruleset ({@code DELETE /enterprises/{enterprise}/rulesets/{ruleset_id}}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public void deleteEnterpriseRuleset(final String enterprise, final long rulesetId) throws IOException {
        requireFlavor("repos/delete-enterprise-ruleset", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        caller.send(delete(GET_ENTERPRISE_RULESET, enterprise, rulesetId));
    }

    /**
     * Get enterprise ruleset history ({@code GET /enterprises/{enterprise}/rulesets/{ruleset_id}/history}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubRulesetVersion> getEnterpriseRulesetHistory(final String enterprise, final long rulesetId)
            throws IOException {
        return getEnterpriseRulesetHistory(enterprise, rulesetId, GitHubPageRequest.byPage());
    }

    /**
     * Get enterprise ruleset history ({@code GET /enterprises/{enterprise}/rulesets/{ruleset_id}/history}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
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
    public GitHubPage<GitHubRulesetVersion> getEnterpriseRulesetHistory(
            final String enterprise, final long rulesetId, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-ruleset-history", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(GET_ENTERPRISE_RULESET_HISTORY, Map.of(), request, RULESET_VERSION_SPEC, enterprise, rulesetId);
    }

    /**
     * Get enterprise ruleset version ({@code GET
     * /enterprises/{enterprise}/rulesets/{ruleset_id}/history/{version_id}}).
     *
     * @param enterprise the enterprise
     * @param rulesetId the ruleset id
     * @param versionId the version id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubRulesetVersionWithState> getEnterpriseRulesetVersion(
            final String enterprise, final long rulesetId, final long versionId) throws IOException {
        requireFlavor("enterprise-admin/get-enterprise-ruleset-version", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        return caller.find(
                get(GET_ENTERPRISE_RULESET_VERSION, enterprise, rulesetId, versionId),
                GitHubRulesetVersionWithState.class);
    }
}
