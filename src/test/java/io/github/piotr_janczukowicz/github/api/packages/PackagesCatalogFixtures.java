package io.github.piotr_janczukowicz.github.api.packages;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;

public final class PackagesCatalogFixtures {

    private PackagesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubListPackageVersionsFilter listPackageVersionsFilter() {
        return GitHubListPackageVersionsFilterBuilder.builder()
                .state(GitHubPackageVersionState.ACTIVE)
                .build();
    }

    public static GitHubListPackagesFilter listPackagesFilter() {
        return GitHubListPackagesFilterBuilder.builder()
                .packageType(GitHubPackageType.NPM)
                .visibility(GitHubPackageListVisibility.PUBLIC)
                .build();
    }

    public static GitHubPackage packageValue() {
        return GitHubPackageBuilder.builder()
                .id(3_000_000_000L)
                .name("super-linter")
                .packageType(GitHubPackageType.NPM)
                .url("https://api.github.com/orgs/github/packages/container/super-linter")
                .htmlUrl("https://github.com/orgs/github/packages/container/package/super-linter")
                .versionCount(1)
                .visibility(GitHubPackageVisibility.PRIVATE)
                .owner(CommonCatalogFixtures.simpleUser())
                .repository(CommonCatalogFixtures.minimalRepository())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubPackageContainerMetadata packageContainerMetadata() {
        return GitHubPackageContainerMetadataBuilder.builder()
                .tags(List.of("tag"))
                .build();
    }

    public static GitHubPackageDockerMetadata packageDockerMetadata() {
        return GitHubPackageDockerMetadataBuilder.builder().tags(List.of("tag")).build();
    }

    public static GitHubPackageVersion packageVersion() {
        return GitHubPackageVersionBuilder.builder()
                .id(3_000_000_000L)
                .name("latest")
                .url("https://api.github.com/orgs/github/packages/container/super-linter/versions/786068")
                .packageHtmlUrl("https://github.com/orgs/github/packages/container/package/super-linter")
                .htmlUrl("https://github.com/orgs/github/packages/container/super-linter/786068")
                .license("MIT")
                .description("description")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .deletedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .metadata(packageVersionMetadata())
                .build();
    }

    public static GitHubPackageVersionMetadata packageVersionMetadata() {
        return GitHubPackageVersionMetadataBuilder.builder()
                .packageType(GitHubPackageType.NPM)
                .container(packageContainerMetadata())
                .docker(packageDockerMetadata())
                .build();
    }

    public static GitHubRestorePackageFilter restorePackageFilter() {
        return GitHubRestorePackageFilterBuilder.builder().token("token").build();
    }
}
