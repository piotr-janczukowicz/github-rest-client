package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubLiveMigrationDetailsMigrationRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenSourceRepositoryUrlIsNull() {
        final GitHubLiveMigrationDetailsMigrationRepositoryBuilder builder =
                GitHubLiveMigrationDetailsMigrationRepositoryBuilder.builder(
                                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigrationRepository())
                        .sourceRepositoryUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sourceRepositoryUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenTargetRepositoryUrlIsNull() {
        final GitHubLiveMigrationDetailsMigrationRepositoryBuilder builder =
                GitHubLiveMigrationDetailsMigrationRepositoryBuilder.builder(
                                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigrationRepository())
                        .targetRepositoryUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("targetRepositoryUrl");
    }
}
