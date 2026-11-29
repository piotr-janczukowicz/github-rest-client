package io.github.piotr_janczukowicz.github.api.codescanning;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRecentAnalysesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRecentAnalysesFilter filter = GitHubListRecentAnalysesFilterBuilder.builder()
                .toolName("tool_name")
                .toolGuid("tool_guid")
                .pr(1)
                .ref("ref")
                .sarifId("6c81cd8e-b078-4ac3-a3be-1dad7dbd0b53")
                .direction(GitHubDirection.ASC)
                .sort(GitHubListRecentAnalysesSort.CREATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("tool_name", "tool_name"),
                        Map.entry("tool_guid", "tool_guid"),
                        Map.entry("pr", "1"),
                        Map.entry("ref", "ref"),
                        Map.entry("sarif_id", "6c81cd8e-b078-4ac3-a3be-1dad7dbd0b53"),
                        Map.entry("direction", "asc"),
                        Map.entry("sort", "created"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRecentAnalysesFilter filter = GitHubListRecentAnalysesFilterBuilder.builder()
                .toolName("tool_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("tool_name", "tool_name"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRecentAnalysesFilter filter = GitHubListRecentAnalysesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
