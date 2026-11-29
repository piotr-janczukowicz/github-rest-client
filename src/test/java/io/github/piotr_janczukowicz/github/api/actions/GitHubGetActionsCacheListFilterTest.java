package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetActionsCacheListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetActionsCacheListFilter filter = GitHubGetActionsCacheListFilterBuilder.builder()
                .ref("ref")
                .key("key")
                .sort(GitHubActionsCacheListSort.CREATED_AT)
                .direction(GitHubDirection.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "ref"),
                        Map.entry("key", "key"),
                        Map.entry("sort", "created_at"),
                        Map.entry("direction", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetActionsCacheListFilter filter =
                GitHubGetActionsCacheListFilterBuilder.builder().ref("ref").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetActionsCacheListFilter filter = GitHubGetActionsCacheListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
