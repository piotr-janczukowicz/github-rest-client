package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseLicensePolicyResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenLicensesIsNull() {
        final GitHubEnterpriseLicensePolicyResponseBuilder builder =
                GitHubEnterpriseLicensePolicyResponseBuilder.builder(
                                DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse())
                        .licenses(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("licenses");
    }

    @Test
    void constructor_shouldRefuseNull_whenPackagesIsNull() {
        final GitHubEnterpriseLicensePolicyResponseBuilder builder =
                GitHubEnterpriseLicensePolicyResponseBuilder.builder(
                                DependencyGraphCatalogFixtures.enterpriseLicensePolicyResponse())
                        .packages(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packages");
    }
}
