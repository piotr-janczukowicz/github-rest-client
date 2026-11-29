package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryRuleRequiredDeploymentsParametersTest {

    @Test
    void constructor_shouldRefuseNull_whenRequiredDeploymentEnvironmentsIsNull() {
        final GitHubRepositoryRuleRequiredDeploymentsParametersBuilder builder =
                GitHubRepositoryRuleRequiredDeploymentsParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleRequiredDeploymentsParameters())
                        .requiredDeploymentEnvironments(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("requiredDeploymentEnvironments");
    }

    @Test
    void constructor_shouldCopyRequiredDeploymentEnvironments_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRepositoryRuleRequiredDeploymentsParameters value =
                GitHubRepositoryRuleRequiredDeploymentsParametersBuilder.builder(
                                CommonCatalogFixtures.repositoryRuleRequiredDeploymentsParameters())
                        .requiredDeploymentEnvironments(source)
                        .build();

        source.clear();

        assertThat(value.requiredDeploymentEnvironments()).isEqualTo(List.of("item-0"));
    }
}
