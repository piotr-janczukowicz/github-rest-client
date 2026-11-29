package io.github.piotr_janczukowicz.github.api.deployments;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnvironmentProtectionRuleTest {

    @Test
    void constructor_shouldRefuseNull_whenNodeIdIsNull() {
        final GitHubEnvironmentProtectionRuleBuilder builder = GitHubEnvironmentProtectionRuleBuilder.builder(
                        DeploymentsCatalogFixtures.environmentProtectionRule())
                .nodeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("nodeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubEnvironmentProtectionRuleBuilder builder = GitHubEnvironmentProtectionRuleBuilder.builder(
                        DeploymentsCatalogFixtures.environmentProtectionRule())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
