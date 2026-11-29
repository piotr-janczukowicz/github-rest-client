package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueSearchResultsTest {

    @Test
    void constructor_shouldRefuseNull_whenItemsIsNull() {
        final GitHubIssueSearchResultsBuilder builder = GitHubIssueSearchResultsBuilder.builder(
                        SearchCatalogFixtures.issueSearchResults())
                .items(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }

    @Test
    void constructor_shouldRefuseNull_whenSearchTypeIsNull() {
        final GitHubIssueSearchResultsBuilder builder = GitHubIssueSearchResultsBuilder.builder(
                        SearchCatalogFixtures.issueSearchResults())
                .searchType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("searchType");
    }
}
