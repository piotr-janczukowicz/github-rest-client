package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryAdvisoryPackagePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEcosystemIsNull() {
        final GitHubRepositoryAdvisoryPackagePayloadBuilder builder =
                GitHubRepositoryAdvisoryPackagePayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryPackagePayload())
                        .ecosystem(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ecosystem");
    }
}
