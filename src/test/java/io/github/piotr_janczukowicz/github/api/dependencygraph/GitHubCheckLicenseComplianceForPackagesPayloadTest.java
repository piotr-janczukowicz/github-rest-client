package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCheckLicenseComplianceForPackagesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPurlsIsNull() {
        final GitHubCheckLicenseComplianceForPackagesPayloadBuilder builder =
                GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload())
                        .purls(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("purls");
    }

    @Test
    void constructor_shouldRefuse_whenPurlsHasTooManyItems() {
        final GitHubCheckLicenseComplianceForPackagesPayloadBuilder builder =
                GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload())
                        .purls(List.of(
                                "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7",
                                "item-8", "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15",
                                "item-16", "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23",
                                "item-24", "item-25", "item-26", "item-27", "item-28", "item-29", "item-30", "item-31",
                                "item-32", "item-33", "item-34", "item-35", "item-36", "item-37", "item-38", "item-39",
                                "item-40"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPurls_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCheckLicenseComplianceForPackagesPayload value =
                GitHubCheckLicenseComplianceForPackagesPayloadBuilder.builder(
                                DependencyGraphCatalogFixtures.checkLicenseComplianceForPackagesPayload())
                        .purls(source)
                        .build();

        source.clear();

        assertThat(value.purls()).isEqualTo(List.of("item-0"));
    }
}
