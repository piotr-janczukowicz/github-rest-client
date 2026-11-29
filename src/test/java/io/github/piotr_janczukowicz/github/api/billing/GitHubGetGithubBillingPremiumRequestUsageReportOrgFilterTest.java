package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter filter =
                GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder()
                        .year(1)
                        .month(1)
                        .day(1)
                        .user("user")
                        .model("model")
                        .product("product")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("year", "1"),
                        Map.entry("month", "1"),
                        Map.entry("day", "1"),
                        Map.entry("user", "user"),
                        Map.entry("model", "model"),
                        Map.entry("product", "product"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter filter =
                GitHubGetGithubBillingPremiumRequestUsageReportOrgFilterBuilder.builder()
                        .year(1)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("year", "1"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter filter =
                GitHubGetGithubBillingPremiumRequestUsageReportOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
