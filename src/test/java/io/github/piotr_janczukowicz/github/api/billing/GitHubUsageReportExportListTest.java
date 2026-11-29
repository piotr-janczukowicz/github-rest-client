package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUsageReportExportListTest {

    @Test
    void constructor_shouldRefuseNull_whenUsageReportExportsIsNull() {
        final GitHubUsageReportExportListBuilder builder = GitHubUsageReportExportListBuilder.builder(
                        BillingCatalogFixtures.usageReportExportList())
                .usageReportExports(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("usageReportExports");
    }
}
