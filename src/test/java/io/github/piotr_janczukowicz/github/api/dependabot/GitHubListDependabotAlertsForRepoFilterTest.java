package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListDependabotAlertsForRepoFilterTest {

    @Test
    void constructor_shouldCopyHas_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListDependabotAlertsForRepoFilter value = GitHubListDependabotAlertsForRepoFilterBuilder.builder(
                        GitHubListDependabotAlertsForRepoFilterBuilder.builder()
                                .classification("classification")
                                .state("state")
                                .severity("severity")
                                .ecosystem("ecosystem")
                                .packageValue("package")
                                .manifest("manifest")
                                .epssPercentage("epss_percentage")
                                .has(List.of("patch"))
                                .assignee("assignee")
                                .scope(GitHubDependabotAlertScope.DEVELOPMENT)
                                .relationship("relationship")
                                .sort(GitHubDependabotAlertSort.CREATED)
                                .direction(GitHubDirection.ASC)
                                .build())
                .has(source)
                .build();

        source.clear();

        assertThat(value.has()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListDependabotAlertsForRepoFilter filter = GitHubListDependabotAlertsForRepoFilterBuilder.builder()
                .classification("classification")
                .state("state")
                .severity("severity")
                .ecosystem("ecosystem")
                .packageValue("package")
                .manifest("manifest")
                .epssPercentage("epss_percentage")
                .has(List.of("patch"))
                .assignee("assignee")
                .scope(GitHubDependabotAlertScope.DEVELOPMENT)
                .relationship("relationship")
                .sort(GitHubDependabotAlertSort.CREATED)
                .direction(GitHubDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("classification", "classification"),
                        Map.entry("state", "state"),
                        Map.entry("severity", "severity"),
                        Map.entry("ecosystem", "ecosystem"),
                        Map.entry("package", "package"),
                        Map.entry("manifest", "manifest"),
                        Map.entry("epss_percentage", "epss_percentage"),
                        Map.entry("has", "patch"),
                        Map.entry("assignee", "assignee"),
                        Map.entry("scope", "development"),
                        Map.entry("relationship", "relationship"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListDependabotAlertsForRepoFilter filter = GitHubListDependabotAlertsForRepoFilterBuilder.builder()
                .classification("classification")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("classification", "classification"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListDependabotAlertsForRepoFilter filter = GitHubListDependabotAlertsForRepoFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenHasHasTwo() {
        final GitHubListDependabotAlertsForRepoFilter filter = GitHubListDependabotAlertsForRepoFilterBuilder.builder(
                        GitHubListDependabotAlertsForRepoFilter.empty())
                .has(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("has", "a,b");
    }
}
