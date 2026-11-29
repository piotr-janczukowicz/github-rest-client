package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleRequiredDeploymentsTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubRepositoryRuleRequiredDeploymentsBuilder builder =
                GitHubRepositoryRuleRequiredDeploymentsBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleRequiredDeployments())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
