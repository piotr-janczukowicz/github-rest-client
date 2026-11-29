package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubArtifactDeploymentRecordTest {

    @Test
    void constructor_shouldRefuse_whenRuntimeRisksHasTooManyItems() {
        final GitHubArtifactDeploymentRecordBuilder builder = GitHubArtifactDeploymentRecordBuilder.builder(
                        OrganizationsCatalogFixtures.artifactDeploymentRecord())
                .runtimeRisks(List.of(
                        GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE,
                        GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE,
                        GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE,
                        GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE,
                        GitHubArtifactRuntimeRisk.CRITICAL_RESOURCE));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveRuntimeRisksNull_whenRuntimeRisksIsNull() {
        final GitHubArtifactDeploymentRecord value = GitHubArtifactDeploymentRecordBuilder.builder(
                        OrganizationsCatalogFixtures.artifactDeploymentRecord())
                .runtimeRisks(null)
                .build();

        assertThat(value.runtimeRisks()).isNull();
    }
}
