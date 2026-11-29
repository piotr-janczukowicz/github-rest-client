package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseLicensePolicyItemTest {

    @Test
    void constructor_shouldRefuseNull_whenLicensesIsNull() {
        final GitHubEnterpriseLicensePolicyItemBuilder builder = GitHubEnterpriseLicensePolicyItemBuilder.builder(
                        DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem())
                .licenses(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("licenses");
    }

    @Test
    void constructor_shouldRefuseNull_whenPackagesIsNull() {
        final GitHubEnterpriseLicensePolicyItemBuilder builder = GitHubEnterpriseLicensePolicyItemBuilder.builder(
                        DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem())
                .packages(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packages");
    }

    @Test
    void constructor_shouldCopyPackages_whenSourceChanges() {
        final List<GitHubEnterpriseLicensePolicyItemPackage> source =
                new ArrayList<>(List.of(DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage()));
        final GitHubEnterpriseLicensePolicyItem value = GitHubEnterpriseLicensePolicyItemBuilder.builder(
                        DependencyGraphCatalogFixtures.enterpriseLicensePolicyItem())
                .packages(source)
                .build();

        source.clear();

        assertThat(value.packages())
                .isEqualTo(List.of(DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage()));
    }
}
