package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAppsMarketplaceApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAppsMarketplaceApi api() {
        return new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAppsMarketplaceApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getSubscriptionPlanForAccount_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubscriptionPlanForAccount(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSubscriptionPlanForAccount_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubscriptionPlanForAccount(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSubscriptionPlanForAccount_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")));

        final Optional<GitHubMarketplacePurchase> result = api().getSubscriptionPlanForAccount(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/accounts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSubscriptionPlanForAccount_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubMarketplacePurchase> result = api().getSubscriptionPlanForAccount(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listPlans_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listPlans);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPlans_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listPlans);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPlans_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final GitHubPage<GitHubMarketplaceListingPlan> page = api().listPlans();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplaceListingPlan());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /marketplace_listing/plans");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPlans_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final GitHubPage<GitHubMarketplaceListingPlan> page = api().listPlans(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplaceListingPlan());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /marketplace_listing/plans");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPlans_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPlans(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPlans_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPlans(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlan_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAccountsForPlan(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAccountsForPlan_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAccountsForPlan(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAccountsForPlan_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page = api().listAccountsForPlan(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAccountsForPlan_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page =
                api().listAccountsForPlan(3_000_000_000L, AppsCatalogFixtures.listAccountsForPlanFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listAccountsForPlan_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page =
                api().listAccountsForPlan(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAccountsForPlan_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page = api().listAccountsForPlan(
                        3_000_000_000L, AppsCatalogFixtures.listAccountsForPlanFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listAccountsForPlan_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAccountsForPlan(3_000_000_000L, (GitHubListAccountsForPlanFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlan_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAccountsForPlan(3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlan_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAccountsForPlan(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubscriptionPlanForAccountStubbed(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getSubscriptionPlanForAccountStubbed(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")));

        final Optional<GitHubMarketplacePurchase> result = api().getSubscriptionPlanForAccountStubbed(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/stubbed/accounts/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSubscriptionPlanForAccountStubbed_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubMarketplacePurchase> result = api().getSubscriptionPlanForAccountStubbed(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void listPlansStubbed_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listPlansStubbed);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPlansStubbed_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listPlansStubbed);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPlansStubbed_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final GitHubPage<GitHubMarketplaceListingPlan> page = api().listPlansStubbed();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplaceListingPlan());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /marketplace_listing/stubbed/plans");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPlansStubbed_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplaceListingPlan.class, "marketplace-listing-plan.json")
                                + "]"));

        final GitHubPage<GitHubMarketplaceListingPlan> page = api().listPlansStubbed(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplaceListingPlan());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /marketplace_listing/stubbed/plans");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPlansStubbed_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPlansStubbed(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPlansStubbed_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPlansStubbed(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlanStubbed_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAccountsForPlanStubbed(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAccountsForPlanStubbed_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAccountsForPlanStubbed(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAccountsForPlanStubbed_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page = api().listAccountsForPlanStubbed(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/stubbed/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAccountsForPlanStubbed_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page = api().listAccountsForPlanStubbed(
                        3_000_000_000L, AppsCatalogFixtures.listAccountsForPlanStubbedFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/stubbed/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listAccountsForPlanStubbed_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page =
                api().listAccountsForPlanStubbed(3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/stubbed/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAccountsForPlanStubbed_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubMarketplacePurchase.class, "marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubMarketplacePurchase> page = api().listAccountsForPlanStubbed(
                        3_000_000_000L,
                        AppsCatalogFixtures.listAccountsForPlanStubbedFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.marketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /marketplace_listing/stubbed/plans/3000000000/accounts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listAccountsForPlanStubbed_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listAccountsForPlanStubbed(3_000_000_000L, (GitHubListAccountsForPlanStubbedFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlanStubbed_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAccountsForPlanStubbed(3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAccountsForPlanStubbed_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAccountsForPlanStubbed(3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSubscriptionsForAuthenticatedUser);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSubscriptionsForAuthenticatedUser);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubUserMarketplacePurchase> page = api().listSubscriptionsForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.userMarketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/marketplace_purchases");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubUserMarketplacePurchase> page =
                api().listSubscriptionsForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.userMarketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/marketplace_purchases");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSubscriptionsForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubscriptionsForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSubscriptionsForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSubscriptionsForAuthenticatedUserStubbed);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubAppsMarketplaceApi otherFlavor =
                new GitHubAppsMarketplaceApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listSubscriptionsForAuthenticatedUserStubbed);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubUserMarketplacePurchase> page = api().listSubscriptionsForAuthenticatedUserStubbed();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.userMarketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/marketplace_purchases/stubbed");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubUserMarketplacePurchase.class, "user-marketplace-purchase.json")
                                + "]"));

        final GitHubPage<GitHubUserMarketplacePurchase> page =
                api().listSubscriptionsForAuthenticatedUserStubbed(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AppsCatalogFixtures.userMarketplacePurchase());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/marketplace_purchases/stubbed");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAppsMarketplaceApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSubscriptionsForAuthenticatedUserStubbed(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSubscriptionsForAuthenticatedUserStubbed_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubAppsMarketplaceApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSubscriptionsForAuthenticatedUserStubbed(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
