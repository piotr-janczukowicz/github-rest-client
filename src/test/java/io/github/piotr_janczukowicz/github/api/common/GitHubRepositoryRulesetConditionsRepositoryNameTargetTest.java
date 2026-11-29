package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRulesetConditionsRepositoryNameTargetTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryNameIsNull() {
        final GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder builder =
                GitHubRepositoryRulesetConditionsRepositoryNameTargetBuilder.builder(
                                CommonCatalogFixtures.repositoryRulesetConditionsRepositoryNameTarget())
                        .repositoryName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryName");
    }
}
