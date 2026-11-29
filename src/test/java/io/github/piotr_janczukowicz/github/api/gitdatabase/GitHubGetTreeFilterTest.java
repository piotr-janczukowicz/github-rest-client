package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetTreeFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetTreeFilter filter =
                GitHubGetTreeFilterBuilder.builder().recursive("recursive").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("recursive", "recursive"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetTreeFilter filter = GitHubGetTreeFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void recursively_shouldHoldOnlyItsValues_whenCalled() {
        final GitHubGetTreeFilter value = GitHubGetTreeFilter.recursively();

        assertSoftly(softly -> {
            softly.assertThat(value)
                    .isEqualTo(
                            GitHubGetTreeFilterBuilder.builder().recursive("1").build());
            softly.assertThat(value.recursive()).isEqualTo("1");
        });
    }

    @Test
    void recursively_shouldSendOnlyItsValues_whenQueried() {
        final Map<String, String> query = GitHubGetTreeFilter.recursively().toQueryParameters();

        assertThat(query).containsExactly(Map.entry("recursive", "1"));
    }
}
