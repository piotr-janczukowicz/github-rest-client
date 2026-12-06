package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.Flavors;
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

public final class GitHubAppsMarketplaceApi extends GitHubResourceApi {
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate GET_SUBSCRIPTION_PLAN_FOR_ACCOUNT =
            PathTemplate.of("/marketplace_listing/accounts/{account_id}");
    private static final PathTemplate LIST_PLANS = PathTemplate.of("/marketplace_listing/plans");
    private static final PathTemplate LIST_ACCOUNTS_FOR_PLAN =
            PathTemplate.of("/marketplace_listing/plans/{plan_id}/accounts");
    private static final PathTemplate GET_SUBSCRIPTION_PLAN_FOR_ACCOUNT_STUBBE =
            PathTemplate.of("/marketplace_listing/stubbed/accounts/{account_id}");
    private static final PathTemplate LIST_PLANS_STUBBED = PathTemplate.of("/marketplace_listing/stubbed/plans");
    private static final PathTemplate LIST_ACCOUNTS_FOR_PLAN_STUBBED =
            PathTemplate.of("/marketplace_listing/stubbed/plans/{plan_id}/accounts");
    private static final PathTemplate LIST_SUBSCRIPTIONS_FOR_AUTHENTICATED_USE =
            PathTemplate.of("/user/marketplace_purchases");
    private static final PathTemplate LIST_SUBSCRIPTIONS_FOR_AUTHENTICATED_U_2 =
            PathTemplate.of("/user/marketplace_purchases/stubbed");
    private static final JsonType<List<GitHubMarketplaceListingPlan>> MARKETPLACE_LISTING_PLAN_LIST_TYPE =
            JsonTypes.listOf(GitHubMarketplaceListingPlan.class);
    private static final JsonType<List<GitHubMarketplacePurchase>> MARKETPLACE_PURCHASE_LIST_TYPE =
            JsonTypes.listOf(GitHubMarketplacePurchase.class);
    private static final JsonType<List<GitHubUserMarketplacePurchase>> USER_MARKETPLACE_PURCHASE_LIST_TYPE =
            JsonTypes.listOf(GitHubUserMarketplacePurchase.class);
    private static final GitHubListSpec<GitHubMarketplaceListingPlan> MARKETPLACE_LISTING_PLAN_SPEC =
            GitHubListSpec.pages(MARKETPLACE_LISTING_PLAN_LIST_TYPE);
    private static final GitHubListSpec<GitHubMarketplacePurchase> MARKETPLACE_PURCHASE_SPEC =
            GitHubListSpec.pages(MARKETPLACE_PURCHASE_LIST_TYPE);
    private static final GitHubListSpec<GitHubUserMarketplacePurchase> USER_MARKETPLACE_PURCHASE_SPEC =
            GitHubListSpec.pages(USER_MARKETPLACE_PURCHASE_LIST_TYPE);

    public GitHubAppsMarketplaceApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get subscription plan for account ({@code GET /marketplace_listing/accounts/{account_id}}).
     *
     * @param accountId the account id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubMarketplacePurchase> getSubscriptionPlanForAccount(final long accountId) throws IOException {
        requireFlavor("apps/get-subscription-plan-for-account", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.find(get(GET_SUBSCRIPTION_PLAN_FOR_ACCOUNT, accountId), GitHubMarketplacePurchase.class);
    }

    /**
     * List plans ({@code GET /marketplace_listing/plans}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplaceListingPlan> listPlans() throws IOException {
        return listPlans(GitHubPageRequest.byPage());
    }

    /**
     * List plans ({@code GET /marketplace_listing/plans}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplaceListingPlan> listPlans(final GitHubPageRequest request) throws IOException {
        requireFlavor("apps/list-plans", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PLANS, Map.of(), request, MARKETPLACE_LISTING_PLAN_SPEC);
    }

    /**
     * List accounts for plan ({@code GET /marketplace_listing/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlan(final long planId) throws IOException {
        return listAccountsForPlan(planId, GitHubListAccountsForPlanFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List accounts for plan ({@code GET /marketplace_listing/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlan(final long planId, final GitHubPageRequest request)
            throws IOException {
        return listAccountsForPlan(planId, GitHubListAccountsForPlanFilter.empty(), request);
    }

    /**
     * List accounts for plan ({@code GET /marketplace_listing/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlan(
            final long planId, final GitHubListAccountsForPlanFilter filter) throws IOException {
        return listAccountsForPlan(planId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List accounts for plan ({@code GET /marketplace_listing/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlan(
            final long planId, final GitHubListAccountsForPlanFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("apps/list-accounts-for-plan", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_ACCOUNTS_FOR_PLAN, filter.toQueryParameters(), request, MARKETPLACE_PURCHASE_SPEC, planId);
    }

    /**
     * Get subscription plan for account stubbed ({@code GET /marketplace_listing/stubbed/accounts/{account_id}}).
     *
     * @param accountId the account id
     * @return the resource, or empty when GitHub answers 404
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubMarketplacePurchase> getSubscriptionPlanForAccountStubbed(final long accountId)
            throws IOException {
        requireFlavor("apps/get-subscription-plan-for-account-stubbed", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        return caller.find(get(GET_SUBSCRIPTION_PLAN_FOR_ACCOUNT_STUBBE, accountId), GitHubMarketplacePurchase.class);
    }

    /**
     * List plans stubbed ({@code GET /marketplace_listing/stubbed/plans}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplaceListingPlan> listPlansStubbed() throws IOException {
        return listPlansStubbed(GitHubPageRequest.byPage());
    }

    /**
     * List plans stubbed ({@code GET /marketplace_listing/stubbed/plans}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplaceListingPlan> listPlansStubbed(final GitHubPageRequest request)
            throws IOException {
        requireFlavor("apps/list-plans-stubbed", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PLANS_STUBBED, Map.of(), request, MARKETPLACE_LISTING_PLAN_SPEC);
    }

    /**
     * List accounts for plan stubbed ({@code GET /marketplace_listing/stubbed/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlanStubbed(final long planId) throws IOException {
        return listAccountsForPlanStubbed(
                planId, GitHubListAccountsForPlanStubbedFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List accounts for plan stubbed ({@code GET /marketplace_listing/stubbed/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlanStubbed(
            final long planId, final GitHubPageRequest request) throws IOException {
        return listAccountsForPlanStubbed(planId, GitHubListAccountsForPlanStubbedFilter.empty(), request);
    }

    /**
     * List accounts for plan stubbed ({@code GET /marketplace_listing/stubbed/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlanStubbed(
            final long planId, final GitHubListAccountsForPlanStubbedFilter filter) throws IOException {
        return listAccountsForPlanStubbed(planId, filter, GitHubPageRequest.byPage());
    }

    /**
     * List accounts for plan stubbed ({@code GET /marketplace_listing/stubbed/plans/{plan_id}/accounts}).
     *
     * @param planId the plan id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubMarketplacePurchase> listAccountsForPlanStubbed(
            final long planId, final GitHubListAccountsForPlanStubbedFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("apps/list-accounts-for-plan-stubbed", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(filter, "filter");
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_ACCOUNTS_FOR_PLAN_STUBBED, filter.toQueryParameters(), request, MARKETPLACE_PURCHASE_SPEC, planId);
    }

    /**
     * List subscriptions for authenticated user ({@code GET /user/marketplace_purchases}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubUserMarketplacePurchase> listSubscriptionsForAuthenticatedUser() throws IOException {
        return listSubscriptionsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List subscriptions for authenticated user ({@code GET /user/marketplace_purchases}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubUserMarketplacePurchase> listSubscriptionsForAuthenticatedUser(
            final GitHubPageRequest request) throws IOException {
        requireFlavor("apps/list-subscriptions-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SUBSCRIPTIONS_FOR_AUTHENTICATED_USE, Map.of(), request, USER_MARKETPLACE_PURCHASE_SPEC);
    }

    /**
     * List subscriptions for authenticated user stubbed ({@code GET /user/marketplace_purchases/stubbed}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubUserMarketplacePurchase> listSubscriptionsForAuthenticatedUserStubbed() throws IOException {
        return listSubscriptionsForAuthenticatedUserStubbed(GitHubPageRequest.byPage());
    }

    /**
     * List subscriptions for authenticated user stubbed ({@code GET /user/marketplace_purchases/stubbed}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubUserMarketplacePurchase> listSubscriptionsForAuthenticatedUserStubbed(
            final GitHubPageRequest request) throws IOException {
        requireFlavor("apps/list-subscriptions-for-authenticated-user-stubbed", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SUBSCRIPTIONS_FOR_AUTHENTICATED_U_2, Map.of(), request, USER_MARKETPLACE_PURCHASE_SPEC);
    }
}
