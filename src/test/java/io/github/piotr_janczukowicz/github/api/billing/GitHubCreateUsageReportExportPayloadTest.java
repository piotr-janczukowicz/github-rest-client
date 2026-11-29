package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateUsageReportExportPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenReportTypeIsNull() {
        final GitHubCreateUsageReportExportPayloadBuilder builder = GitHubCreateUsageReportExportPayloadBuilder.builder(
                        BillingCatalogFixtures.createUsageReportExportPayload())
                .reportType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reportType");
    }

    @Test
    void constructor_shouldRefuseNull_whenStartDateIsNull() {
        final GitHubCreateUsageReportExportPayloadBuilder builder = GitHubCreateUsageReportExportPayloadBuilder.builder(
                        BillingCatalogFixtures.createUsageReportExportPayload())
                .startDate(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("startDate");
    }
}
