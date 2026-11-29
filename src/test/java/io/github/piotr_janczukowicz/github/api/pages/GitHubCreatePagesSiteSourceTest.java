package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePagesSiteSourceTest {

    @Test
    void constructor_shouldRefuseNull_whenBranchIsNull() {
        final GitHubCreatePagesSiteSourceBuilder builder = GitHubCreatePagesSiteSourceBuilder.builder(
                        PagesCatalogFixtures.createPagesSiteSource())
                .branch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("branch");
    }
}
