package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAutoMergeTest {

    @Test
    void constructor_shouldRefuseNull_whenEnabledByIsNull() {
        final GitHubAutoMergeBuilder builder = GitHubAutoMergeBuilder.builder(CommonCatalogFixtures.autoMerge())
                .enabledBy(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("enabledBy");
    }

    @Test
    void constructor_shouldRefuseNull_whenMergeMethodIsNull() {
        final GitHubAutoMergeBuilder builder = GitHubAutoMergeBuilder.builder(CommonCatalogFixtures.autoMerge())
                .mergeMethod(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("mergeMethod");
    }
}
