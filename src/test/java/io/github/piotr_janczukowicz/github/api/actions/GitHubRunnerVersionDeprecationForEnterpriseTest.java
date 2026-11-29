package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRunnerVersionDeprecationForEnterpriseTest {

    @Test
    void constructor_shouldRefuseNull_whenRunnerVersionIsNull() {
        final GitHubRunnerVersionDeprecationForEnterpriseBuilder builder =
                GitHubRunnerVersionDeprecationForEnterpriseBuilder.builder(
                                ActionsCatalogFixtures.runnerVersionDeprecationForEnterprise())
                        .runnerVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("runnerVersion");
    }
}
