package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubArtifactClusterDeploymentRecordsJobStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubArtifactClusterDeploymentRecordsJobStatusBuilder builder =
                GitHubArtifactClusterDeploymentRecordsJobStatusBuilder.builder(
                                OrganizationsCatalogFixtures.artifactClusterDeploymentRecordsJobStatus())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
