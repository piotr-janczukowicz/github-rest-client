package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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

public final class GitHubEnterpriseTeamOrganizationsApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ENTERPRISETEAM = "enterpriseTeam";
    private static final String PARAM_ORG = "org";
    private static final PathTemplate GET_ASSIGNMENTS =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/organizations");
    private static final PathTemplate BULK_ADD =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/organizations/add");
    private static final PathTemplate BULK_REMOVE =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/organizations/remove");
    private static final PathTemplate GET_ASSIGNMENT =
            PathTemplate.of("/enterprises/{enterprise}/teams/{enterprise-team}/organizations/{org}");
    private static final JsonType<List<GitHubOrganizationSimple>> ORGANIZATION_SIMPLE_LIST_TYPE =
            JsonTypes.listOf(GitHubOrganizationSimple.class);
    private static final GitHubListSpec<GitHubOrganizationSimple> ORGANIZATION_SIMPLE_SPEC =
            GitHubListSpec.pages(ORGANIZATION_SIMPLE_LIST_TYPE);

    public GitHubEnterpriseTeamOrganizationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get assignments ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/organizations}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSimple> getAssignments(final String enterprise, final String enterpriseTeam)
            throws IOException {
        return getAssignments(enterprise, enterpriseTeam, GitHubPageRequest.byPage());
    }

    /**
     * Get assignments ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/organizations}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubPage<GitHubOrganizationSimple> getAssignments(
            final String enterprise, final String enterpriseTeam, final GitHubPageRequest request) throws IOException {
        requireFlavor("enterprise-team-organizations/get-assignments", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(request, "request");
        return list(GET_ASSIGNMENTS, Map.of(), request, ORGANIZATION_SIMPLE_SPEC, enterprise, enterpriseTeam);
    }

    /**
     * Bulk add ({@code POST /enterprises/{enterprise}/teams/{enterprise-team}/organizations/add}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param payload the request body
     * @return the items
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public List<GitHubOrganizationSimple> bulkAdd(
            final String enterprise,
            final String enterpriseTeam,
            final GitHubBulkAddEnterpriseTeamOrganizationsPayload payload)
            throws IOException {
        requireFlavor("enterprise-team-organizations/bulk-add", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(BULK_ADD, enterprise, enterpriseTeam), payload), ORGANIZATION_SIMPLE_LIST_TYPE);
    }

    /**
     * Bulk remove ({@code POST /enterprises/{enterprise}/teams/{enterprise-team}/organizations/remove}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param payload the request body
     * @throws IllegalArgumentException if {@code enterprise} or {@code enterpriseTeam} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void bulkRemove(
            final String enterprise,
            final String enterpriseTeam,
            final GitHubBulkRemoveEnterpriseTeamOrganizationsPayload payload)
            throws IOException {
        requireFlavor("enterprise-team-organizations/bulk-remove", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(BULK_REMOVE, enterprise, enterpriseTeam), payload));
    }

    /**
     * Get assignment ({@code GET /enterprises/{enterprise}/teams/{enterprise-team}/organizations/{org}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param org the org
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public Optional<GitHubOrganizationSimple> getAssignment(
            final String enterprise, final String enterpriseTeam, final String org) throws IOException {
        requireFlavor("enterprise-team-organizations/get-assignment", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_ASSIGNMENT, enterprise, enterpriseTeam, org), GitHubOrganizationSimple.class);
    }

    /**
     * Add ({@code PUT /enterprises/{enterprise}/teams/{enterprise-team}/organizations/{org}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public GitHubOrganizationSimple add(final String enterprise, final String enterpriseTeam, final String org)
            throws IOException {
        requireFlavor("enterprise-team-organizations/add", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(put(GET_ASSIGNMENT, enterprise, enterpriseTeam, org), GitHubOrganizationSimple.class);
    }

    /**
     * Delete ({@code DELETE /enterprises/{enterprise}/teams/{enterprise-team}/organizations/{org}}).
     *
     * @param enterprise the enterprise
     * @param enterpriseTeam the enterprise team
     * @param org the org
     * @throws IllegalArgumentException if {@code enterprise}, {@code enterpriseTeam} or {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void delete(final String enterprise, final String enterpriseTeam, final String org) throws IOException {
        requireFlavor("enterprise-team-organizations/delete", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(enterpriseTeam, PARAM_ENTERPRISETEAM);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ASSIGNMENT, enterprise, enterpriseTeam, org));
    }
}
