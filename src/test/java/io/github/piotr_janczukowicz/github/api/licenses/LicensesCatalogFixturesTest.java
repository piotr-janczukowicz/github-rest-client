package io.github.piotr_janczukowicz.github.api.licenses;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LicensesCatalogFixturesTest {

    @Test
    void getAllCommonlyUsedFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetAllCommonlyUsedFilter fixture = LicensesCatalogFixtures.getAllCommonlyUsedFilter();

        assertThat(GitHubGetAllCommonlyUsedFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void getForRepoFilter_shouldEqualItsBuilderCopy() {
        final GitHubGetForRepoFilter fixture = LicensesCatalogFixtures.getForRepoFilter();

        assertThat(GitHubGetForRepoFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void license_shouldEqualItsBuilderCopy() {
        final GitHubLicense fixture = LicensesCatalogFixtures.license();

        assertThat(GitHubLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void licenseContent_shouldEqualItsBuilderCopy() {
        final GitHubLicenseContent fixture = LicensesCatalogFixtures.licenseContent();

        assertThat(GitHubLicenseContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void licenseContentLinks_shouldEqualItsBuilderCopy() {
        final GitHubLicenseContentLinks fixture = LicensesCatalogFixtures.licenseContentLinks();

        assertThat(GitHubLicenseContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
