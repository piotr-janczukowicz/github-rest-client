package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleCodeQualityParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenSeverityIsNull() {
        final GitHubRepositoryRuleCodeQualityParametersBuilder builder =
                GitHubRepositoryRuleCodeQualityParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleCodeQualityParameters())
                        .severity(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("severity");
    }
}
