package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListGlobalAdvisoriesFilterTest {

    @Test
    void constructor_shouldCopyCwes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListGlobalAdvisoriesFilter value = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilterBuilder.builder()
                                .ghsaId("ghsa_id")
                                .type(GitHubGlobalAdvisoryType.REVIEWED)
                                .cveId("cve_id")
                                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                                .cwes(List.of("text"))
                                .isWithdrawn(true)
                                .affects(List.of("text"))
                                .published("published")
                                .updated("updated")
                                .modified("modified")
                                .epssPercentage("epss_percentage")
                                .epssPercentile("epss_percentile")
                                .direction(GitHubDirection.ASC)
                                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                                .build())
                .cwes(source)
                .build();

        source.clear();

        assertThat(value.cwes()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenAffectsHasTooManyItems() {
        final GitHubListGlobalAdvisoriesFilterBuilder builder = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilterBuilder.builder()
                                .ghsaId("ghsa_id")
                                .type(GitHubGlobalAdvisoryType.REVIEWED)
                                .cveId("cve_id")
                                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                                .cwes(List.of("text"))
                                .isWithdrawn(true)
                                .affects(List.of("text"))
                                .published("published")
                                .updated("updated")
                                .modified("modified")
                                .epssPercentage("epss_percentage")
                                .epssPercentile("epss_percentile")
                                .direction(GitHubDirection.ASC)
                                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                                .build())
                .affects(IntStream.rangeClosed(0, 1000)
                        .mapToObj(i -> "item-" + i)
                        .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveAffectsNull_whenAffectsIsNull() {
        final GitHubListGlobalAdvisoriesFilter value = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilterBuilder.builder()
                                .ghsaId("ghsa_id")
                                .type(GitHubGlobalAdvisoryType.REVIEWED)
                                .cveId("cve_id")
                                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                                .cwes(List.of("text"))
                                .isWithdrawn(true)
                                .affects(List.of("text"))
                                .published("published")
                                .updated("updated")
                                .modified("modified")
                                .epssPercentage("epss_percentage")
                                .epssPercentile("epss_percentile")
                                .direction(GitHubDirection.ASC)
                                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                                .build())
                .affects(null)
                .build();

        assertThat(value.affects()).isNull();
    }

    @Test
    void constructor_shouldCopyAffects_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubListGlobalAdvisoriesFilter value = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilterBuilder.builder()
                                .ghsaId("ghsa_id")
                                .type(GitHubGlobalAdvisoryType.REVIEWED)
                                .cveId("cve_id")
                                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                                .cwes(List.of("text"))
                                .isWithdrawn(true)
                                .affects(List.of("text"))
                                .published("published")
                                .updated("updated")
                                .modified("modified")
                                .epssPercentage("epss_percentage")
                                .epssPercentile("epss_percentile")
                                .direction(GitHubDirection.ASC)
                                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                                .build())
                .affects(source)
                .build();

        source.clear();

        assertThat(value.affects()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListGlobalAdvisoriesFilter filter = GitHubListGlobalAdvisoriesFilterBuilder.builder()
                .ghsaId("ghsa_id")
                .type(GitHubGlobalAdvisoryType.REVIEWED)
                .cveId("cve_id")
                .ecosystem(GitHubSecurityAdvisoryEcosystem.RUBYGEMS)
                .severity(GitHubListGlobalAdvisoriesSeverity.UNKNOWN)
                .cwes(List.of("text"))
                .isWithdrawn(true)
                .affects(List.of("text"))
                .published("published")
                .updated("updated")
                .modified("modified")
                .epssPercentage("epss_percentage")
                .epssPercentile("epss_percentile")
                .direction(GitHubDirection.ASC)
                .sort(GitHubGlobalAdvisoriesSort.UPDATED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ghsa_id", "ghsa_id"),
                        Map.entry("type", "reviewed"),
                        Map.entry("cve_id", "cve_id"),
                        Map.entry("ecosystem", "rubygems"),
                        Map.entry("severity", "unknown"),
                        Map.entry("cwes", "text"),
                        Map.entry("is_withdrawn", "true"),
                        Map.entry("affects", "text"),
                        Map.entry("published", "published"),
                        Map.entry("updated", "updated"),
                        Map.entry("modified", "modified"),
                        Map.entry("epss_percentage", "epss_percentage"),
                        Map.entry("epss_percentile", "epss_percentile"),
                        Map.entry("direction", "asc"),
                        Map.entry("sort", "updated"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListGlobalAdvisoriesFilter filter = GitHubListGlobalAdvisoriesFilterBuilder.builder()
                .ghsaId("ghsa_id")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ghsa_id", "ghsa_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListGlobalAdvisoriesFilter filter = GitHubListGlobalAdvisoriesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenCwesHasTwo() {
        final GitHubListGlobalAdvisoriesFilter filter = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilter.empty())
                .cwes(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("cwes", "a,b");
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenAffectsHasTwo() {
        final GitHubListGlobalAdvisoriesFilter filter = GitHubListGlobalAdvisoriesFilterBuilder.builder(
                        GitHubListGlobalAdvisoriesFilter.empty())
                .affects(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("affects", "a,b");
    }
}
