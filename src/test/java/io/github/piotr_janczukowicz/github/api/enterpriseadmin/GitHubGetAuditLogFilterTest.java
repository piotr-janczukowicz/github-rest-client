package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetAuditLogFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetAuditLogFilter filter = GitHubGetAuditLogFilterBuilder.builder()
                .phrase("phrase")
                .include(GitHubGetAuditLogInclude.WEB)
                .order(GitHubGetAuditLogOrder.DESC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("phrase", "phrase"), Map.entry("include", "web"), Map.entry("order", "desc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetAuditLogFilter filter =
                GitHubGetAuditLogFilterBuilder.builder().phrase("phrase").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("phrase", "phrase"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetAuditLogFilter filter = GitHubGetAuditLogFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
