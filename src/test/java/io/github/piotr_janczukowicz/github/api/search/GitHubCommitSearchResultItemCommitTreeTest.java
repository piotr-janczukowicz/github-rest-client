package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCommitSearchResultItemCommitTreeTest {

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubCommitSearchResultItemCommitTreeBuilder builder =
                GitHubCommitSearchResultItemCommitTreeBuilder.builder(
                                SearchCatalogFixtures.commitSearchResultItemCommitTree())
                        .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubCommitSearchResultItemCommitTreeBuilder builder =
                GitHubCommitSearchResultItemCommitTreeBuilder.builder(
                                SearchCatalogFixtures.commitSearchResultItemCommitTree())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
