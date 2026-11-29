package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetClusterDeploymentRecordsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLogicalEnvironmentIsNull() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .logicalEnvironment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("logicalEnvironment");
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooShort() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .logicalEnvironment("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMinimumLength() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .logicalEnvironment("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooLong() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .logicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMaximumLength() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .logicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPhysicalEnvironmentIsTooLong() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .physicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPhysicalEnvironmentHasTheMaximumLength() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .physicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenDeploymentsIsNull() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .deployments(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deployments");
    }

    @Test
    void constructor_shouldRefuse_whenDeploymentsHasTooManyItems() {
        final GitHubSetClusterDeploymentRecordsPayloadBuilder builder =
                GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                        .deployments(
                                Collections.nCopies(1001, OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyDeployments_whenSourceChanges() {
        final List<GitHubClusterDeploymentRecordItem> source =
                new ArrayList<>(List.of(OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));
        final GitHubSetClusterDeploymentRecordsPayload value = GitHubSetClusterDeploymentRecordsPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.setClusterDeploymentRecordsPayload())
                .deployments(source)
                .build();

        source.clear();

        assertThat(value.deployments()).isEqualTo(List.of(OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));
    }
}
