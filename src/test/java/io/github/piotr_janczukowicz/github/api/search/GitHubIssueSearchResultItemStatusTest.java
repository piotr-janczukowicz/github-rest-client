package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueSearchResultItemStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubIssueSearchResultItemStatusBuilder builder = GitHubIssueSearchResultItemStatusBuilder.builder(
                        SearchCatalogFixtures.issueSearchResultItemStatus())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenCategoryIsNull() {
        final GitHubIssueSearchResultItemStatusBuilder builder = GitHubIssueSearchResultItemStatusBuilder.builder(
                        SearchCatalogFixtures.issueSearchResultItemStatus())
                .category(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("category");
    }
}
