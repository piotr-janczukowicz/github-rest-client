package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleCommitterEmailPatternParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenOperatorIsNull() {
        final GitHubRepositoryRuleCommitterEmailPatternParametersBuilder builder =
                GitHubRepositoryRuleCommitterEmailPatternParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCommitterEmailPatternParameters())
                        .operator(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("operator");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final GitHubRepositoryRuleCommitterEmailPatternParametersBuilder builder =
                GitHubRepositoryRuleCommitterEmailPatternParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCommitterEmailPatternParameters())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }
}
