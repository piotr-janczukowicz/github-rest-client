package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListForOrgFilterTest {

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<GitHubMigrationExclude> source = new ArrayList<>(List.of(GitHubMigrationExclude.REPOSITORIES));
        final GitHubListForOrgFilter value = GitHubListForOrgFilterBuilder.builder(
                        GitHubListForOrgFilterBuilder.builder()
                                .exclude(List.of(GitHubMigrationExclude.REPOSITORIES))
                                .build())
                .exclude(source)
                .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of(GitHubMigrationExclude.REPOSITORIES));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListForOrgFilter filter = GitHubListForOrgFilterBuilder.builder()
                .exclude(List.of(GitHubMigrationExclude.REPOSITORIES))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("exclude", "repositories"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListForOrgFilter filter = GitHubListForOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
