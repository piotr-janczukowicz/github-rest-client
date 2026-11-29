package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AppsCatalogFixturesTest {

    @Test
    void checkTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubCheckTokenPayload fixture = AppsCatalogFixtures.checkTokenPayload();

        assertThat(GitHubCheckTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void createFromManifestResponse_shouldEqualItsBuilderCopy() {
        final GitHubCreateFromManifestResponse fixture = AppsCatalogFixtures.createFromManifestResponse();

        assertThat(GitHubCreateFromManifestResponseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void createInstallationAccessTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateInstallationAccessTokenPayload fixture =
                AppsCatalogFixtures.createInstallationAccessTokenPayload();

        assertThat(GitHubCreateInstallationAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteAuthorizationPayload_shouldEqualItsBuilderCopy() {
        final GitHubDeleteAuthorizationPayload fixture = AppsCatalogFixtures.deleteAuthorizationPayload();

        assertThat(GitHubDeleteAuthorizationPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void deleteTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubDeleteTokenPayload fixture = AppsCatalogFixtures.deleteTokenPayload();

        assertThat(GitHubDeleteTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void installationToken_shouldEqualItsBuilderCopy() {
        final GitHubInstallationToken fixture = AppsCatalogFixtures.installationToken();

        assertThat(GitHubInstallationTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void integrationInstallationRequest_shouldEqualItsBuilderCopy() {
        final GitHubIntegrationInstallationRequest fixture = AppsCatalogFixtures.integrationInstallationRequest();

        assertThat(GitHubIntegrationInstallationRequestBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAccountsForPlanFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAccountsForPlanFilter fixture = AppsCatalogFixtures.listAccountsForPlanFilter();

        assertThat(GitHubListAccountsForPlanFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listAccountsForPlanStubbedFilter_shouldEqualItsBuilderCopy() {
        final GitHubListAccountsForPlanStubbedFilter fixture = AppsCatalogFixtures.listAccountsForPlanStubbedFilter();

        assertThat(GitHubListAccountsForPlanStubbedFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listInstallationReposForAuthenticatedUserPage_shouldEqualItsBuilderCopy() {
        final GitHubListInstallationReposForAuthenticatedUserPage fixture =
                AppsCatalogFixtures.listInstallationReposForAuthenticatedUserPage();

        assertThat(GitHubListInstallationReposForAuthenticatedUserPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listInstallationReposForAuthenticatedUserRepository_shouldEqualItsBuilderCopy() {
        final GitHubListInstallationReposForAuthenticatedUserRepository fixture =
                AppsCatalogFixtures.listInstallationReposForAuthenticatedUserRepository();

        assertThat(GitHubListInstallationReposForAuthenticatedUserRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listInstallationsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListInstallationsFilter fixture = AppsCatalogFixtures.listInstallationsFilter();

        assertThat(GitHubListInstallationsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listInstallationsForAuthenticatedUserPage_shouldEqualItsBuilderCopy() {
        final GitHubListInstallationsForAuthenticatedUserPage fixture =
                AppsCatalogFixtures.listInstallationsForAuthenticatedUserPage();

        assertThat(GitHubListInstallationsForAuthenticatedUserPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listReposAccessibleToInstallationPage_shouldEqualItsBuilderCopy() {
        final GitHubListReposAccessibleToInstallationPage fixture =
                AppsCatalogFixtures.listReposAccessibleToInstallationPage();

        assertThat(GitHubListReposAccessibleToInstallationPageBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listReposAccessibleToInstallationRepository_shouldEqualItsBuilderCopy() {
        final GitHubListReposAccessibleToInstallationRepository fixture =
                AppsCatalogFixtures.listReposAccessibleToInstallationRepository();

        assertThat(GitHubListReposAccessibleToInstallationRepositoryBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void listWebhookDeliveriesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListWebhookDeliveriesFilter fixture = AppsCatalogFixtures.listWebhookDeliveriesFilter();

        assertThat(GitHubListWebhookDeliveriesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void marketplaceAccount_shouldEqualItsBuilderCopy() {
        final GitHubMarketplaceAccount fixture = AppsCatalogFixtures.marketplaceAccount();

        assertThat(GitHubMarketplaceAccountBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void marketplaceListingPlan_shouldEqualItsBuilderCopy() {
        final GitHubMarketplaceListingPlan fixture = AppsCatalogFixtures.marketplaceListingPlan();

        assertThat(GitHubMarketplaceListingPlanBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void marketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubMarketplacePurchase fixture = AppsCatalogFixtures.marketplacePurchase();

        assertThat(GitHubMarketplacePurchaseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void marketplacePurchaseMarketplacePendingChange_shouldEqualItsBuilderCopy() {
        final GitHubMarketplacePurchaseMarketplacePendingChange fixture =
                AppsCatalogFixtures.marketplacePurchaseMarketplacePendingChange();

        assertThat(GitHubMarketplacePurchaseMarketplacePendingChangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void marketplacePurchaseMarketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubMarketplacePurchaseMarketplacePurchase fixture =
                AppsCatalogFixtures.marketplacePurchaseMarketplacePurchase();

        assertThat(GitHubMarketplacePurchaseMarketplacePurchaseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void resetTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubResetTokenPayload fixture = AppsCatalogFixtures.resetTokenPayload();

        assertThat(GitHubResetTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scopeTokenPayload_shouldEqualItsBuilderCopy() {
        final GitHubScopeTokenPayload fixture = AppsCatalogFixtures.scopeTokenPayload();

        assertThat(GitHubScopeTokenPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void updateWebhookConfigForAppPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateWebhookConfigForAppPayload fixture = AppsCatalogFixtures.updateWebhookConfigForAppPayload();

        assertThat(GitHubUpdateWebhookConfigForAppPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void userMarketplacePurchase_shouldEqualItsBuilderCopy() {
        final GitHubUserMarketplacePurchase fixture = AppsCatalogFixtures.userMarketplacePurchase();

        assertThat(GitHubUserMarketplacePurchaseBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
