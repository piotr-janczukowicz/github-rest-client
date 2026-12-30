package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDependabotMultiEcosystemGroupUpdateTest {

    @Test
    void constructor_shouldRefuseNull_whenMultiEcosystemGroupIsNull() {
        final GitHubDependabotMultiEcosystemGroupUpdateBuilder builder =
                GitHubDependabotMultiEcosystemGroupUpdateBuilder.builder(
                                DependabotCatalogFixtures.dependabotMultiEcosystemGroupUpdate())
                        .multiEcosystemGroup(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("multiEcosystemGroup");
    }

    @Test
    void constructor_shouldRefuseNull_whenJobsIsNull() {
        final GitHubDependabotMultiEcosystemGroupUpdateBuilder builder =
                GitHubDependabotMultiEcosystemGroupUpdateBuilder.builder(
                                DependabotCatalogFixtures.dependabotMultiEcosystemGroupUpdate())
                        .jobs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jobs");
    }
}
