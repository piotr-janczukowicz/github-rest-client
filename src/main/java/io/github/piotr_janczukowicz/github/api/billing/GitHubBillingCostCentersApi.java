package io.github.piotr_janczukowicz.github.api.billing;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;
import java.util.Set;

public final class GitHubBillingCostCentersApi extends GitHubResourceApi {
    private static final String PARAM_COSTCENTERID = "costCenterId";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate GET_ALL_COST_CENTERS =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/cost-centers");
    private static final PathTemplate GET_COST_CENTER_MEMBERSHIP =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/cost-centers/memberships");
    private static final PathTemplate GET_COST_CENTER =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}");
    private static final PathTemplate ADD_RESOURCE_TO_COST_CENTER =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}/resource");

    public GitHubBillingCostCentersApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all cost centers ({@code GET /enterprises/{enterprise}/settings/billing/cost-centers}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetAllCostCenters getAllCostCenters(final String enterprise) throws IOException {
        return getAllCostCenters(enterprise, GitHubGetAllCostCentersFilter.empty());
    }

    /**
     * Get all cost centers ({@code GET /enterprises/{enterprise}/settings/billing/cost-centers}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetAllCostCenters getAllCostCenters(
            final String enterprise, final GitHubGetAllCostCentersFilter filter) throws IOException {
        requireFlavor("billing/get-all-cost-centers", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(GET_ALL_COST_CENTERS, enterprise).withQuery(filter.toQueryParameters()),
                GitHubGetAllCostCenters.class);
    }

    /**
     * Create cost center ({@code POST /enterprises/{enterprise}/settings/billing/cost-centers}).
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
    public GitHubCreateCostCenterResponse createCostCenter(
            final String enterprise, final GitHubCreateCostCenterPayload payload) throws IOException {
        requireFlavor("billing/create-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(GET_ALL_COST_CENTERS, enterprise), payload), GitHubCreateCostCenterResponse.class);
    }

    /**
     * Get cost center membership ({@code GET /enterprises/{enterprise}/settings/billing/cost-centers/memberships}).
     *
     * @param enterprise the enterprise
     * @param filter the query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubBillingCostCenterMembership getCostCenterMembership(
            final String enterprise, final GitHubGetCostCenterMembershipFilter filter) throws IOException {
        requireFlavor("billing/get-cost-center-membership", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(GET_COST_CENTER_MEMBERSHIP, enterprise).withQuery(filter.toQueryParameters()),
                GitHubBillingCostCenterMembership.class);
    }

    /**
     * Get cost center ({@code GET /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetCostCenter> getCostCenter(final String enterprise, final String costCenterId)
            throws IOException {
        return getCostCenter(enterprise, costCenterId, GitHubPageRequest.none());
    }

    /**
     * Get cost center ({@code GET /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetCostCenter> getCostCenter(
            final String enterprise, final String costCenterId, final GitHubPageRequest request) throws IOException {
        requireFlavor("billing/get-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(costCenterId, PARAM_COSTCENTERID);
        requireNonNull(request, "request");
        return caller.find(
                caller.pageParameters(
                        get(GET_COST_CENTER, enterprise, costCenterId), request, Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetCostCenter.class);
    }

    /**
     * Update cost center ({@code PATCH /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateCostCenter updateCostCenter(
            final String enterprise, final String costCenterId, final GitHubUpdateCostCenterPayload payload)
            throws IOException {
        requireFlavor("billing/update-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(costCenterId, PARAM_COSTCENTERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_COST_CENTER, enterprise, costCenterId), payload), GitHubUpdateCostCenter.class);
    }

    /**
     * Delete cost center ({@code DELETE /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubDeleteCostCenter deleteCostCenter(final String enterprise, final String costCenterId)
            throws IOException {
        requireFlavor("billing/delete-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(costCenterId, PARAM_COSTCENTERID);
        return caller.fetch(delete(GET_COST_CENTER, enterprise, costCenterId), GitHubDeleteCostCenter.class);
    }

    /**
     * Add resource to cost center ({@code POST
     * /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}/resource}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubAddResourceToCostCenterResponse addResourceToCostCenter(
            final String enterprise, final String costCenterId, final GitHubAddResourceToCostCenterPayload payload)
            throws IOException {
        requireFlavor("billing/add-resource-to-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(costCenterId, PARAM_COSTCENTERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ADD_RESOURCE_TO_COST_CENTER, enterprise, costCenterId), payload),
                GitHubAddResourceToCostCenterResponse.class);
    }

    /**
     * Remove resource from cost center ({@code DELETE
     * /enterprises/{enterprise}/settings/billing/cost-centers/{cost_center_id}/resource}).
     *
     * @param enterprise the enterprise
     * @param costCenterId the cost center id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code costCenterId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubRemoveResourceFromCostCenterResponse removeResourceFromCostCenter(
            final String enterprise, final String costCenterId, final GitHubRemoveResourceFromCostCenterPayload payload)
            throws IOException {
        requireFlavor("billing/remove-resource-from-cost-center", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(costCenterId, PARAM_COSTCENTERID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(ADD_RESOURCE_TO_COST_CENTER, enterprise, costCenterId), payload),
                GitHubRemoveResourceFromCostCenterResponse.class);
    }
}
