package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommitSearchResultsTest {

    @Test
    void constructor_shouldRefuseNull_whenItemsIsNull() {
        final GitHubCommitSearchResultsBuilder builder = GitHubCommitSearchResultsBuilder.builder(
                        SearchCatalogFixtures.commitSearchResults())
                .items(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }
}
