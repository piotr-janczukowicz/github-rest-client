package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetStatusForAuthenticatedUserFilterTest {

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubGetStatusForAuthenticatedUserFilter value =
                GitHubGetStatusForAuthenticatedUserFilterBuilder.builder(
                                GitHubGetStatusForAuthenticatedUserFilterBuilder.builder()
                                        .exclude(List.of("exclude"))
                                        .build())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetStatusForAuthenticatedUserFilter filter =
                GitHubGetStatusForAuthenticatedUserFilterBuilder.builder()
                        .exclude(List.of("exclude"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("exclude", "exclude"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetStatusForAuthenticatedUserFilter filter = GitHubGetStatusForAuthenticatedUserFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenExcludeHasTwo() {
        final GitHubGetStatusForAuthenticatedUserFilter filter =
                GitHubGetStatusForAuthenticatedUserFilterBuilder.builder(
                                GitHubGetStatusForAuthenticatedUserFilter.empty())
                        .exclude(List.of("a", "b"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("exclude", "a,b");
    }
}
