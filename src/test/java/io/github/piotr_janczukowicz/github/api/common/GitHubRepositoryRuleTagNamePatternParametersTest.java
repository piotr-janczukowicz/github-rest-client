package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleTagNamePatternParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenOperatorIsNull() {
        final GitHubRepositoryRuleTagNamePatternParametersBuilder builder =
                GitHubRepositoryRuleTagNamePatternParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleTagNamePatternParameters())
                        .operator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operator");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final GitHubRepositoryRuleTagNamePatternParametersBuilder builder =
                GitHubRepositoryRuleTagNamePatternParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleTagNamePatternParameters())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }
}
