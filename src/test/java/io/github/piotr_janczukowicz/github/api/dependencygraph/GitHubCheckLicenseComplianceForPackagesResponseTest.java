package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckLicenseComplianceForPackagesResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenPurlsIsNull() {
        final GitHubCheckLicenseComplianceForPackagesResponseBuilder builder =
                GitHubCheckLicenseComplianceForPackagesResponseBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesResponse())
                        .purls(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("purls");
    }
}
