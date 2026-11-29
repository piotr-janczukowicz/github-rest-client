package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserSearchResultsTest {

    @Test
    void constructor_shouldRefuseNull_whenItemsIsNull() {
        final GitHubUserSearchResultsBuilder builder = GitHubUserSearchResultsBuilder.builder(
                        SearchCatalogFixtures.userSearchResults())
                .items(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }
}
