package io.github.piotr_janczukowicz.github.api.packages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PackagesCatalogFixturesTest {

    @Test
    void listPackageVersionsFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPackageVersionsFilter fixture = PackagesCatalogFixtures.listPackageVersionsFilter();

        assertThat(GitHubListPackageVersionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void listPackagesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListPackagesFilter fixture = PackagesCatalogFixtures.listPackagesFilter();

        assertThat(GitHubListPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageValue_shouldEqualItsBuilderCopy() {
        final GitHubPackage fixture = PackagesCatalogFixtures.packageValue();

        assertThat(GitHubPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageContainerMetadata_shouldEqualItsBuilderCopy() {
        final GitHubPackageContainerMetadata fixture = PackagesCatalogFixtures.packageContainerMetadata();

        assertThat(GitHubPackageContainerMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void packageDockerMetadata_shouldEqualItsBuilderCopy() {
        final GitHubPackageDockerMetadata fixture = PackagesCatalogFixtures.packageDockerMetadata();

        assertThat(GitHubPackageDockerMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageVersion_shouldEqualItsBuilderCopy() {
        final GitHubPackageVersion fixture = PackagesCatalogFixtures.packageVersion();

        assertThat(GitHubPackageVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void packageVersionMetadata_shouldEqualItsBuilderCopy() {
        final GitHubPackageVersionMetadata fixture = PackagesCatalogFixtures.packageVersionMetadata();

        assertThat(GitHubPackageVersionMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void restorePackageFilter_shouldEqualItsBuilderCopy() {
        final GitHubRestorePackageFilter fixture = PackagesCatalogFixtures.restorePackageFilter();

        assertThat(GitHubRestorePackageFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
