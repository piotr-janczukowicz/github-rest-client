package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubAppsMarketplaceApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubAppsMarketplaceApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubAppsMarketplaceApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getSubscriptionPlanForAccount_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/marketplace_listing/accounts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")));

        final Optional<GitHubMarketplacePurchase> result =
                call(api -> api.getSubscriptionPlanForAccount(3_000_000_000L));

        assertThat(result).contains(AppsCatalogFixtures.marketplacePurchase());
        HTTP.verifyRequested(GET, "/marketplace_listing/accounts/3000000000");
        HTTP.verifyAbsentBody(GET, "/marketplace_listing/accounts/3000000000");
    }

    @Test
    void getSubscriptionPlanForAccount_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/marketplace_listing/accounts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubMarketplacePurchase> result =
                call(api -> api.getSubscriptionPlanForAccount(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/marketplace_listing/accounts/3000000000");
    }

    @Test
    void listPlans_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/marketplace_listing/plans",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]")
                        .header("Link", "<" + base + "/marketplace_listing/plans?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final List<GitHubMarketplaceListingPlan> items =
                call(api -> api.listPlans().all());

        assertThat(items)
                .containsExactly(
                        AppsCatalogFixtures.marketplaceListingPlan(), AppsCatalogFixtures.marketplaceListingPlan());
        HTTP.verifyRequested(GET, "/marketplace_listing/plans", 2);
    }

    @Test
    void listAccountsForPlan_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/marketplace_listing/plans/3000000000/accounts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base + "/marketplace_listing/plans/3000000000/accounts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json") + "]"));

        final List<GitHubMarketplacePurchase> items =
                call(api -> api.listAccountsForPlan(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(AppsCatalogFixtures.marketplacePurchase(), AppsCatalogFixtures.marketplacePurchase());
        HTTP.verifyRequested(GET, "/marketplace_listing/plans/3000000000/accounts", 2);
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/marketplace_listing/stubbed/accounts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")));

        final Optional<GitHubMarketplacePurchase> result =
                call(api -> api.getSubscriptionPlanForAccountStubbed(3_000_000_000L));

        assertThat(result).contains(AppsCatalogFixtures.marketplacePurchase());
        HTTP.verifyRequested(GET, "/marketplace_listing/stubbed/accounts/3000000000");
        HTTP.verifyAbsentBody(GET, "/marketplace_listing/stubbed/accounts/3000000000");
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/marketplace_listing/stubbed/accounts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubMarketplacePurchase> result =
                call(api -> api.getSubscriptionPlanForAccountStubbed(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/marketplace_listing/stubbed/accounts/3000000000");
    }

    @Test
    void listPlansStubbed_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/marketplace_listing/stubbed/plans",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]")
                        .header("Link", "<" + base + "/marketplace_listing/stubbed/plans?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final List<GitHubMarketplaceListingPlan> items =
                call(api -> api.listPlansStubbed().all());

        assertThat(items)
                .containsExactly(
                        AppsCatalogFixtures.marketplaceListingPlan(), AppsCatalogFixtures.marketplaceListingPlan());
        HTTP.verifyRequested(GET, "/marketplace_listing/stubbed/plans", 2);
    }

    @Test
    void listAccountsForPlanStubbed_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/marketplace_listing/stubbed/plans/3000000000/accounts",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/marketplace_listing/stubbed/plans/3000000000/accounts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json") + "]"));

        final List<GitHubMarketplacePurchase> items =
                call(api -> api.listAccountsForPlanStubbed(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(AppsCatalogFixtures.marketplacePurchase(), AppsCatalogFixtures.marketplacePurchase());
        HTTP.verifyRequested(GET, "/marketplace_listing/stubbed/plans/3000000000/accounts", 2);
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/marketplace_purchases",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]")
                        .header("Link", "<" + base + "/user/marketplace_purchases?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                        + "]"));

        final List<GitHubUserMarketplacePurchase> items =
                call(api -> api.listSubscriptionsForAuthenticatedUser().all());

        assertThat(items)
                .containsExactly(
                        AppsCatalogFixtures.userMarketplacePurchase(), AppsCatalogFixtures.userMarketplacePurchase());
        HTTP.verifyRequested(GET, "/user/marketplace_purchases", 2);
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/marketplace_purchases/stubbed",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]")
                        .header("Link", "<" + base + "/user/marketplace_purchases/stubbed?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                        + "]"));

        final List<GitHubUserMarketplacePurchase> items =
                call(api -> api.listSubscriptionsForAuthenticatedUserStubbed().all());

        assertThat(items)
                .containsExactly(
                        AppsCatalogFixtures.userMarketplacePurchase(), AppsCatalogFixtures.userMarketplacePurchase());
        HTTP.verifyRequested(GET, "/user/marketplace_purchases/stubbed", 2);
    }
}
