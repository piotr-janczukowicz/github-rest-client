package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateClusterDeploymentRecordsJobPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLogicalEnvironmentIsNull() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .logicalEnvironment(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("logicalEnvironment");
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooShort() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .logicalEnvironment("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMinimumLength() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .logicalEnvironment("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLogicalEnvironmentIsTooLong() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .logicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLogicalEnvironmentHasTheMaximumLength() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .logicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenPhysicalEnvironmentIsTooLong() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .physicalEnvironment("x".repeat(129));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenPhysicalEnvironmentHasTheMaximumLength() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .physicalEnvironment("x".repeat(128));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenDeploymentsIsNull() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .deployments(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("deployments");
    }

    @Test
    void constructor_shouldRefuse_whenDeploymentsHasTooManyItems() {
        final GitHubCreateClusterDeploymentRecordsJobPayloadBuilder builder =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .deployments(
                                Collections.nCopies(5001, OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyDeployments_whenSourceChanges() {
        final List<GitHubClusterDeploymentRecordItem> source =
                new ArrayList<>(List.of(OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));
        final GitHubCreateClusterDeploymentRecordsJobPayload value =
                GitHubCreateClusterDeploymentRecordsJobPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createClusterDeploymentRecordsJobPayload())
                        .deployments(source)
                        .build();

        source.clear();

        assertThat(value.deployments()).isEqualTo(List.of(OrganizationsCatalogFixtures.clusterDeploymentRecordItem()));
    }
}
