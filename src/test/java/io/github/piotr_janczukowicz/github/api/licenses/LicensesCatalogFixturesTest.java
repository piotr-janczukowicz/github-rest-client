package io.github.piotr_janczukowicz.github.api.licenses;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class LicensesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGetAllCommonlyUsedFilterIsCopied() {
        final GitHubGetAllCommonlyUsedFilter fixture = LicensesCatalogFixtures.getAllCommonlyUsedFilter();

        assertThat(GitHubGetAllCommonlyUsedFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGetLicenseForRepoFilterIsCopied() {
        final GitHubGetLicenseForRepoFilter fixture = LicensesCatalogFixtures.getLicenseForRepoFilter();

        assertThat(GitHubGetLicenseForRepoFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseIsCopied() {
        final GitHubLicense fixture = LicensesCatalogFixtures.license();

        assertThat(GitHubLicenseBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseContentIsCopied() {
        final GitHubLicenseContent fixture = LicensesCatalogFixtures.licenseContent();

        assertThat(GitHubLicenseContentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenLicenseContentLinksIsCopied() {
        final GitHubLicenseContentLinks fixture = LicensesCatalogFixtures.licenseContentLinks();

        assertThat(GitHubLicenseContentLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
