package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetGithubBillingUsageSummaryReportGheFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetGithubBillingUsageSummaryReportGheFilter filter =
                GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder()
                        .year(1)
                        .month(1)
                        .day(1)
                        .organization("organization")
                        .repository("repository")
                        .product("product")
                        .sku("sku")
                        .costCenterId("cost_center_id")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("year", "1"),
                        Map.entry("month", "1"),
                        Map.entry("day", "1"),
                        Map.entry("organization", "organization"),
                        Map.entry("repository", "repository"),
                        Map.entry("product", "product"),
                        Map.entry("sku", "sku"),
                        Map.entry("cost_center_id", "cost_center_id"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetGithubBillingUsageSummaryReportGheFilter filter =
                GitHubGetGithubBillingUsageSummaryReportGheFilterBuilder.builder()
                        .year(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("year", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetGithubBillingUsageSummaryReportGheFilter filter =
                GitHubGetGithubBillingUsageSummaryReportGheFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
