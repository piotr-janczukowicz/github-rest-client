package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBillingAiCreditUsageReportGheCostCenterTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitHubBillingAiCreditUsageReportGheCostCenterBuilder builder =
                GitHubBillingAiCreditUsageReportGheCostCenterBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheCostCenter())
                        .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubBillingAiCreditUsageReportGheCostCenterBuilder builder =
                GitHubBillingAiCreditUsageReportGheCostCenterBuilder.builder(
                                BillingCatalogFixtures.billingAiCreditUsageReportGheCostCenter())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
