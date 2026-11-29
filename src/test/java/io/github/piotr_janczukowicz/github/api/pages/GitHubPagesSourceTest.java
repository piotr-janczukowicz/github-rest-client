package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPagesSourceTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitHubPagesSourceBuilder builder = GitHubPagesSourceBuilder.builder(PagesCatalogFixtures.pagesSource())
                .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }

    @Test
    void constructor_shouldRefuseNull_whenPathIsNull() {
        final GitHubPagesSourceBuilder builder = GitHubPagesSourceBuilder.builder(PagesCatalogFixtures.pagesSource())
                .path(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("path");
    }
}
