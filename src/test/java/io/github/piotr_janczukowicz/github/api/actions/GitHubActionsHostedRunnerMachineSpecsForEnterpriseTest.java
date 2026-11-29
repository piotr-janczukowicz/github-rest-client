package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubActionsHostedRunnerMachineSpecsForEnterpriseTest {

    @Test
    void constructor_shouldRefuseNull_whenMachineSpecsIsNull() {
        final GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder builder =
                GitHubActionsHostedRunnerMachineSpecsForEnterpriseBuilder.builder(
                                ActionsCatalogFixtures.actionsHostedRunnerMachineSpecsForEnterprise())
                        .machineSpecs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("machineSpecs");
    }
}
