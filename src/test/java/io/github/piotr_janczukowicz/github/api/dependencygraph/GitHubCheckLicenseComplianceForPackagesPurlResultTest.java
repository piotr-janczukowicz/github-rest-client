package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckLicenseComplianceForPackagesPurlResultTest {

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubCheckLicenseComplianceForPackagesPurlResultBuilder builder =
                GitHubCheckLicenseComplianceForPackagesPurlResultBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPurlResult())
                        .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void constructor_shouldRefuseNull_whenReasonIsNull() {
        final GitHubCheckLicenseComplianceForPackagesPurlResultBuilder builder =
                GitHubCheckLicenseComplianceForPackagesPurlResultBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPurlResult())
                        .reason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reason");
    }
}
