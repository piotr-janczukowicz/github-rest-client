package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBillingPremiumRequestUsageReportGheCostCenterTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder builder =
                GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder.builder(
                                BillingCatalogFixtures.billingPremiumRequestUsageReportGheCostCenter())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder builder =
                GitHubBillingPremiumRequestUsageReportGheCostCenterBuilder.builder(
                                BillingCatalogFixtures.billingPremiumRequestUsageReportGheCostCenter())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
