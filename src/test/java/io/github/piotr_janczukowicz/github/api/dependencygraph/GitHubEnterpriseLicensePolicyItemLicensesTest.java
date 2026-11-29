package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseLicensePolicyItemLicensesTest {

    @Test
    void constructor_shouldRefuseNull_whenAllowedIsNull() {
        final GitHubEnterpriseLicensePolicyItemLicensesBuilder builder =
                GitHubEnterpriseLicensePolicyItemLicensesBuilder.builder(
                                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicenses())
                        .allowed(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("allowed");
    }

    @Test
    void constructor_shouldCopyAllowed_whenSourceChanges() {
        final List<GitHubEnterpriseLicensePolicyItemLicense> source =
                new ArrayList<>(List.of(DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicense()));
        final GitHubEnterpriseLicensePolicyItemLicenses value =
                GitHubEnterpriseLicensePolicyItemLicensesBuilder.builder(
                                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicenses())
                        .allowed(source)
                        .build();

        source.clear();

        assertThat(value.allowed())
                .isEqualTo(List.of(DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemLicense()));
    }
}
