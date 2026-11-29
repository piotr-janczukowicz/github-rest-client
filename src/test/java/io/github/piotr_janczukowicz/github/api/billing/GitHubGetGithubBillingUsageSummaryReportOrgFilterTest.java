package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetGithubBillingUsageSummaryReportOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetGithubBillingUsageSummaryReportOrgFilter filter =
                GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder.builder()
                        .year(1)
                        .month(1)
                        .day(1)
                        .repository("repository")
                        .product("product")
                        .sku("sku")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("year", "1"),
                        Map.entry("month", "1"),
                        Map.entry("day", "1"),
                        Map.entry("repository", "repository"),
                        Map.entry("product", "product"),
                        Map.entry("sku", "sku"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetGithubBillingUsageSummaryReportOrgFilter filter =
                GitHubGetGithubBillingUsageSummaryReportOrgFilterBuilder.builder()
                        .year(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("year", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetGithubBillingUsageSummaryReportOrgFilter filter =
                GitHubGetGithubBillingUsageSummaryReportOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
