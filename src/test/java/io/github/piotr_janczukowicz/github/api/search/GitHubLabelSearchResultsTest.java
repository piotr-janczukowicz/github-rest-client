package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLabelSearchResultsTest {

    @Test
    void constructor_shouldRefuseNull_whenItemsIsNull() {
        final GitHubLabelSearchResultsBuilder builder = GitHubLabelSearchResultsBuilder.builder(
                        SearchCatalogFixtures.labelSearchResults())
                .items(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("items");
    }
}
