package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AppsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCheckTokenPayloadIsCopied() {
        final GitHubCheckTokenPayload fixture = AppsCatalogFixtures.checkTokenPayload();

        assertThat(GitHubCheckTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateFromManifestResponseIsCopied() {
        final GitHubCreateFromManifestResponse fixture = AppsCatalogFixtures.createFromManifestResponse();

        assertThat(GitHubCreateFromManifestResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateInstallationAccessTokenFilterIsCopied() {
        final GitHubCreateInstallationAccessTokenFilter fixture =
                AppsCatalogFixtures.createInstallationAccessTokenFilter();

        assertThat(GitHubCreateInstallationAccessTokenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateInstallationAccessTokenPayloadIsCopied() {
        final GitHubCreateInstallationAccessTokenPayload fixture =
                AppsCatalogFixtures.createInstallationAccessTokenPayload();

        assertThat(GitHubCreateInstallationAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteAuthorizationPayloadIsCopied() {
        final GitHubDeleteAuthorizationPayload fixture = AppsCatalogFixtures.deleteAuthorizationPayload();

        assertThat(GitHubDeleteAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeleteTokenPayloadIsCopied() {
        final GitHubDeleteTokenPayload fixture = AppsCatalogFixtures.deleteTokenPayload();

        assertThat(GitHubDeleteTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetAuthenticatedFilterIsCopied() {
        final GitHubGetAuthenticatedFilter fixture = AppsCatalogFixtures.getAuthenticatedFilter();

        assertThat(GitHubGetAuthenticatedFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetOrgInstallationFilterIsCopied() {
        final GitHubGetOrgInstallationFilter fixture = AppsCatalogFixtures.getOrgInstallationFilter();

        assertThat(GitHubGetOrgInstallationFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetRepoInstallationFilterIsCopied() {
        final GitHubGetRepoInstallationFilter fixture = AppsCatalogFixtures.getRepoInstallationFilter();

        assertThat(GitHubGetRepoInstallationFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetUserInstallationFilterIsCopied() {
        final GitHubGetUserInstallationFilter fixture = AppsCatalogFixtures.getUserInstallationFilter();

        assertThat(GitHubGetUserInstallationFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstallationTokenIsCopied() {
        final GitHubInstallationToken fixture = AppsCatalogFixtures.installationToken();

        assertThat(GitHubInstallationTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenIntegrationInstallationRequestIsCopied() {
        final GitHubIntegrationInstallationRequest fixture = AppsCatalogFixtures.integrationInstallationRequest();

        assertThat(GitHubIntegrationInstallationRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAccountsForPlanFilterIsCopied() {
        final GitHubListAccountsForPlanFilter fixture = AppsCatalogFixtures.listAccountsForPlanFilter();

        assertThat(GitHubListAccountsForPlanFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListAccountsForPlanStubbedFilterIsCopied() {
        final GitHubListAccountsForPlanStubbedFilter fixture = AppsCatalogFixtures.listAccountsForPlanStubbedFilter();

        assertThat(GitHubListAccountsForPlanStubbedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListInstallationReposForAuthenticatedUserPageIsCopied() {
        final GitHubListInstallationReposForAuthenticatedUserPage fixture =
                AppsCatalogFixtures.listInstallationReposForAuthenticatedUserPage();

        assertThat(GitHubListInstallationReposForAuthenticatedUserPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListInstallationReposForAuthenticatedUserRepositoryIsCopied() {
        final GitHubListInstallationReposForAuthenticatedUserRepository fixture =
                AppsCatalogFixtures.listInstallationReposForAuthenticatedUserRepository();

        assertThat(GitHubListInstallationReposForAuthenticatedUserRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListInstallationsFilterIsCopied() {
        final GitHubListInstallationsFilter fixture = AppsCatalogFixtures.listInstallationsFilter();

        assertThat(GitHubListInstallationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListInstallationsForAuthenticatedUserPageIsCopied() {
        final GitHubListInstallationsForAuthenticatedUserPage fixture =
                AppsCatalogFixtures.listInstallationsForAuthenticatedUserPage();

        assertThat(GitHubListInstallationsForAuthenticatedUserPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReposAccessibleToInstallationPageIsCopied() {
        final GitHubListReposAccessibleToInstallationPage fixture =
                AppsCatalogFixtures.listReposAccessibleToInstallationPage();

        assertThat(GitHubListReposAccessibleToInstallationPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListReposAccessibleToInstallationRepositoryIsCopied() {
        final GitHubListReposAccessibleToInstallationRepository fixture =
                AppsCatalogFixtures.listReposAccessibleToInstallationRepository();

        assertThat(GitHubListReposAccessibleToInstallationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListWebhookDeliveriesFilterIsCopied() {
        final GitHubListWebhookDeliveriesFilter fixture = AppsCatalogFixtures.listWebhookDeliveriesFilter();

        assertThat(GitHubListWebhookDeliveriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplaceAccountIsCopied() {
        final GitHubMarketplaceAccount fixture = AppsCatalogFixtures.marketplaceAccount();

        assertThat(GitHubMarketplaceAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplaceListingPlanIsCopied() {
        final GitHubMarketplaceListingPlan fixture = AppsCatalogFixtures.marketplaceListingPlan();

        assertThat(GitHubMarketplaceListingPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplacePurchaseIsCopied() {
        final GitHubMarketplacePurchase fixture = AppsCatalogFixtures.marketplacePurchase();

        assertThat(GitHubMarketplacePurchaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplacePurchaseMarketplacePendingChangeIsCopied() {
        final GitHubMarketplacePurchaseMarketplacePendingChange fixture =
                AppsCatalogFixtures.marketplacePurchaseMarketplacePendingChange();

        assertThat(GitHubMarketplacePurchaseMarketplacePendingChangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMarketplacePurchaseMarketplacePurchaseIsCopied() {
        final GitHubMarketplacePurchaseMarketplacePurchase fixture =
                AppsCatalogFixtures.marketplacePurchaseMarketplacePurchase();

        assertThat(GitHubMarketplacePurchaseMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenResetTokenPayloadIsCopied() {
        final GitHubResetTokenPayload fixture = AppsCatalogFixtures.resetTokenPayload();

        assertThat(GitHubResetTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScopeTokenPayloadIsCopied() {
        final GitHubScopeTokenPayload fixture = AppsCatalogFixtures.scopeTokenPayload();

        assertThat(GitHubScopeTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateWebhookConfigForAppPayloadIsCopied() {
        final GitHubUpdateWebhookConfigForAppPayload fixture = AppsCatalogFixtures.updateWebhookConfigForAppPayload();

        assertThat(GitHubUpdateWebhookConfigForAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserMarketplacePurchaseIsCopied() {
        final GitHubUserMarketplacePurchase fixture = AppsCatalogFixtures.userMarketplacePurchase();

        assertThat(GitHubUserMarketplacePurchaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
