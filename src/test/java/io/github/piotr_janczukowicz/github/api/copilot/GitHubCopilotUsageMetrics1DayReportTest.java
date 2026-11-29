package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCopilotUsageMetrics1DayReportTest {

    @Test
    void constructor_shouldRefuseNull_whenDownloadLinksIsNull() {
        final GitHubCopilotUsageMetrics1DayReportBuilder builder = GitHubCopilotUsageMetrics1DayReportBuilder.builder(
                        CopilotCatalogFixtures.copilotUsageMetrics1DayReport())
                .downloadLinks(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("downloadLinks");
    }

    @Test
    void constructor_shouldRefuseNull_whenReportDayIsNull() {
        final GitHubCopilotUsageMetrics1DayReportBuilder builder = GitHubCopilotUsageMetrics1DayReportBuilder.builder(
                        CopilotCatalogFixtures.copilotUsageMetrics1DayReport())
                .reportDay(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reportDay");
    }
}
