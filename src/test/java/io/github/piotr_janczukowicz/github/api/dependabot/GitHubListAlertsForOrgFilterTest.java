package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListAlertsForOrgFilterTest {

    @Test
    void constructor_shouldCopyHas_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListAlertsForOrgFilter value = GitHubListAlertsForOrgFilterBuilder.builder(
                        GitHubListAlertsForOrgFilterBuilder.builder()
                                .classification("classification")
                                .state("state")
                                .severity("severity")
                                .ecosystem("ecosystem")
                                .packageValue("package")
                                .epssPercentage("epss_percentage")
                                .artifactRegistryUrl("artifact_registry_url")
                                .artifactRegistry("artifact_registry")
                                .has(List.of("patch"))
                                .assignee("assignee")
                                .runtimeRisk("runtime_risk")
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
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilterBuilder.builder()
                .classification("classification")
                .state("state")
                .severity("severity")
                .ecosystem("ecosystem")
                .packageValue("package")
                .epssPercentage("epss_percentage")
                .artifactRegistryUrl("artifact_registry_url")
                .artifactRegistry("artifact_registry")
                .has(List.of("patch"))
                .assignee("assignee")
                .runtimeRisk("runtime_risk")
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
                        Map.entry("epss_percentage", "epss_percentage"),
                        Map.entry("artifact_registry_url", "artifact_registry_url"),
                        Map.entry("artifact_registry", "artifact_registry"),
                        Map.entry("has", "patch"),
                        Map.entry("assignee", "assignee"),
                        Map.entry("runtime_risk", "runtime_risk"),
                        Map.entry("scope", "development"),
                        Map.entry("relationship", "relationship"),
                        Map.entry("sort", "created"),
                        Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilterBuilder.builder()
                .classification("classification")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("classification", "classification"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenHasHasTwo() {
        final GitHubListAlertsForOrgFilter filter = GitHubListAlertsForOrgFilterBuilder.builder(
                        GitHubListAlertsForOrgFilter.empty())
                .has(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("has", "a,b");
    }
}
