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

public final class GitHubBillingBudgetsApi extends GitHubResourceApi {
    private static final String PARAM_BUDGETID = "budgetId";
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_ALL_BUDGETS_ORG =
            PathTemplate.of("/organizations/{org}/settings/billing/budgets");
    private static final PathTemplate GET_BUDGET_ORG =
            PathTemplate.of("/organizations/{org}/settings/billing/budgets/{budget_id}");
    private static final PathTemplate GET_ALL_BUDGETS =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/budgets");
    private static final PathTemplate GET_BUDGET =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/budgets/{budget_id}");
    private static final PathTemplate GET_BUDGET_USER_STATES =
            PathTemplate.of("/enterprises/{enterprise}/settings/billing/budgets/{budget_id}/user-states");

    public GitHubBillingBudgetsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all budgets org ({@code GET /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubGetAllBudgets getAllBudgetsOrg(final String org) throws IOException {
        return getAllBudgetsOrg(org, GitHubGetAllBudgetsOrgFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Get all budgets org ({@code GET /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubGetAllBudgets getAllBudgetsOrg(final String org, final GitHubPageRequest request) throws IOException {
        return getAllBudgetsOrg(org, GitHubGetAllBudgetsOrgFilter.empty(), request);
    }

    /**
     * Get all budgets org ({@code GET /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubGetAllBudgets getAllBudgetsOrg(final String org, final GitHubGetAllBudgetsOrgFilter filter)
            throws IOException {
        return getAllBudgetsOrg(org, filter, GitHubPageRequest.none());
    }

    /**
     * Get all budgets org ({@code GET /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubGetAllBudgets getAllBudgetsOrg(
            final String org, final GitHubGetAllBudgetsOrgFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("billing/get-all-budgets-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return caller.fetch(
                caller.pageParameters(
                        get(GET_ALL_BUDGETS_ORG, org).withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetAllBudgets.class);
    }

    /**
     * Create organization budget ({@code POST /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubCreateBudget createOrganizationBudget(
            final String org, final GitHubCreateOrganizationBudgetPayload payload) throws IOException {
        requireFlavor("billing/create-organization-budget", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_ALL_BUDGETS_ORG, org), payload), GitHubCreateBudget.class);
    }

    /**
     * Create organization budget ({@code POST /organizations/{org}/settings/billing/budgets}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubCreateBudget createOrganizationBudget(final String org) throws IOException {
        requireFlavor("billing/create-organization-budget", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(post(GET_ALL_BUDGETS_ORG, org), GitHubCreateBudget.class);
    }

    /**
     * Get budget org ({@code GET /organizations/{org}/settings/billing/budgets/{budget_id}}).
     *
     * @param org the org
     * @param budgetId the budget id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code budgetId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public Optional<GitHubGetBudget> getBudgetOrg(final String org, final String budgetId) throws IOException {
        requireFlavor("billing/get-budget-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        return caller.find(get(GET_BUDGET_ORG, org, budgetId), GitHubGetBudget.class);
    }

    /**
     * Update budget org ({@code PATCH /organizations/{org}/settings/billing/budgets/{budget_id}}).
     *
     * @param org the org
     * @param budgetId the budget id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code budgetId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubUpdateBudget updateBudgetOrg(
            final String org, final String budgetId, final GitHubUpdateBudgetOrgPayload payload) throws IOException {
        requireFlavor("billing/update-budget-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_BUDGET_ORG, org, budgetId), payload), GitHubUpdateBudget.class);
    }

    /**
     * Delete budget org ({@code DELETE /organizations/{org}/settings/billing/budgets/{budget_id}}).
     *
     * @param org the org
     * @param budgetId the budget id
     * @return the resource
     * @throws IllegalArgumentException if {@code org} or {@code budgetId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD}
     */
    @Flavors(GitHubFlavor.CLOUD)
    public GitHubDeleteBudget deleteBudgetOrg(final String org, final String budgetId) throws IOException {
        requireFlavor("billing/delete-budget-org", GitHubFlavor.CLOUD);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        return caller.fetch(delete(GET_BUDGET_ORG, org, budgetId), GitHubDeleteBudget.class);
    }

    /**
     * Get all budgets ({@code GET /enterprises/{enterprise}/settings/billing/budgets}).
     *
     * @param enterprise the enterprise
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetAllBudgets getAllBudgets(final String enterprise) throws IOException {
        return getAllBudgets(enterprise, GitHubGetAllBudgetsFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Get all budgets ({@code GET /enterprises/{enterprise}/settings/billing/budgets}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetAllBudgets getAllBudgets(final String enterprise, final GitHubPageRequest request)
            throws IOException {
        return getAllBudgets(enterprise, GitHubGetAllBudgetsFilter.empty(), request);
    }

    /**
     * Get all budgets ({@code GET /enterprises/{enterprise}/settings/billing/budgets}).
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
    public GitHubGetAllBudgets getAllBudgets(final String enterprise, final GitHubGetAllBudgetsFilter filter)
            throws IOException {
        return getAllBudgets(enterprise, filter, GitHubPageRequest.none());
    }

    /**
     * Get all budgets ({@code GET /enterprises/{enterprise}/settings/billing/budgets}).
     *
     * @param enterprise the enterprise
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubGetAllBudgets getAllBudgets(
            final String enterprise, final GitHubGetAllBudgetsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("billing/get-all-budgets", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return caller.fetch(
                caller.pageParameters(
                        get(GET_ALL_BUDGETS, enterprise).withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetAllBudgets.class);
    }

    /**
     * Create budget ({@code POST /enterprises/{enterprise}/settings/billing/budgets}).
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
    public GitHubCreateBudget createBudget(final String enterprise, final GitHubCreateBudgetPayload payload)
            throws IOException {
        requireFlavor("billing/create-budget", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_ALL_BUDGETS, enterprise), payload), GitHubCreateBudget.class);
    }

    /**
     * Get budget ({@code GET /enterprises/{enterprise}/settings/billing/budgets/{budget_id}}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetBudget> getBudget(final String enterprise, final String budgetId) throws IOException {
        requireFlavor("billing/get-budget", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        return caller.find(get(GET_BUDGET, enterprise, budgetId), GitHubGetBudget.class);
    }

    /**
     * Update budget ({@code PATCH /enterprises/{enterprise}/settings/billing/budgets/{budget_id}}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubUpdateBudget updateBudget(
            final String enterprise, final String budgetId, final GitHubUpdateBudgetPayload payload)
            throws IOException {
        requireFlavor("billing/update-budget", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_BUDGET, enterprise, budgetId), payload), GitHubUpdateBudget.class);
    }

    /**
     * Delete budget ({@code DELETE /enterprises/{enterprise}/settings/billing/budgets/{budget_id}}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubDeleteBudget deleteBudget(final String enterprise, final String budgetId) throws IOException {
        requireFlavor("billing/delete-budget", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        return caller.fetch(delete(GET_BUDGET, enterprise, budgetId), GitHubDeleteBudget.class);
    }

    /**
     * Get budget user states ({@code GET /enterprises/{enterprise}/settings/billing/budgets/{budget_id}/user-states}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetBudgetUserStates> getBudgetUserStates(final String enterprise, final String budgetId)
            throws IOException {
        return getBudgetUserStates(
                enterprise, budgetId, GitHubGetBudgetUserStatesFilter.empty(), GitHubPageRequest.none());
    }

    /**
     * Get budget user states ({@code GET /enterprises/{enterprise}/settings/billing/budgets/{budget_id}/user-states}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetBudgetUserStates> getBudgetUserStates(
            final String enterprise, final String budgetId, final GitHubPageRequest request) throws IOException {
        return getBudgetUserStates(enterprise, budgetId, GitHubGetBudgetUserStatesFilter.empty(), request);
    }

    /**
     * Get budget user states ({@code GET /enterprises/{enterprise}/settings/billing/budgets/{budget_id}/user-states}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetBudgetUserStates> getBudgetUserStates(
            final String enterprise, final String budgetId, final GitHubGetBudgetUserStatesFilter filter)
            throws IOException {
        return getBudgetUserStates(enterprise, budgetId, filter, GitHubPageRequest.none());
    }

    /**
     * Get budget user states ({@code GET /enterprises/{enterprise}/settings/billing/budgets/{budget_id}/user-states}).
     *
     * @param enterprise the enterprise
     * @param budgetId the budget id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code budgetId} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetBudgetUserStates> getBudgetUserStates(
            final String enterprise,
            final String budgetId,
            final GitHubGetBudgetUserStatesFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("billing/get-budget-user-states", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(budgetId, PARAM_BUDGETID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return caller.find(
                caller.pageParameters(
                        get(GET_BUDGET_USER_STATES, enterprise, budgetId).withQuery(filter.toQueryParameters()),
                        request,
                        Set.of(GitHubPageRequestKind.PAGE)),
                GitHubGetBudgetUserStates.class);
    }
}
