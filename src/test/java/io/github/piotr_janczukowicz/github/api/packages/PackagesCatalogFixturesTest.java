package io.github.piotr_janczukowicz.github.api.packages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class PackagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenListPackageVersionsFilterIsCopied() {
        final GitHubListPackageVersionsFilter fixture = PackagesCatalogFixtures.listPackageVersionsFilter();

        assertThat(GitHubListPackageVersionsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenListPackagesFilterIsCopied() {
        final GitHubListPackagesFilter fixture = PackagesCatalogFixtures.listPackagesFilter();

        assertThat(GitHubListPackagesFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageValueIsCopied() {
        final GitHubPackage fixture = PackagesCatalogFixtures.packageValue();

        assertThat(GitHubPackageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageContainerMetadataIsCopied() {
        final GitHubPackageContainerMetadata fixture = PackagesCatalogFixtures.packageContainerMetadata();

        assertThat(GitHubPackageContainerMetadataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageDockerMetadataIsCopied() {
        final GitHubPackageDockerMetadata fixture = PackagesCatalogFixtures.packageDockerMetadata();

        assertThat(GitHubPackageDockerMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionIsCopied() {
        final GitHubPackageVersion fixture = PackagesCatalogFixtures.packageVersion();

        assertThat(GitHubPackageVersionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenPackageVersionMetadataIsCopied() {
        final GitHubPackageVersionMetadata fixture = PackagesCatalogFixtures.packageVersionMetadata();

        assertThat(GitHubPackageVersionMetadataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRestorePackageFilterIsCopied() {
        final GitHubRestorePackageFilter fixture = PackagesCatalogFixtures.restorePackageFilter();

        assertThat(GitHubRestorePackageFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
