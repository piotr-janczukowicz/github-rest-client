package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentProtectionRuleTest {

    @Test
    void constructor_shouldRefuseNull_whenNodeIdIsNull() {
        final GitHubDeploymentProtectionRuleBuilder builder = GitHubDeploymentProtectionRuleBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentProtectionRule())
                .nodeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("nodeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenAppIsNull() {
        final GitHubDeploymentProtectionRuleBuilder builder = GitHubDeploymentProtectionRuleBuilder.builder(
                        DeploymentsCatalogFixtures.deploymentProtectionRule())
                .app(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("app");
    }
}
