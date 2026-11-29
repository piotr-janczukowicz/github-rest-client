package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAccessibleRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubAccessibleRepositoryBuilder builder = GitHubAccessibleRepositoryBuilder.builder(
                        EnterpriseAdminCatalogFixtures.accessibleRepository())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenFullNameIsNull() {
        final GitHubAccessibleRepositoryBuilder builder = GitHubAccessibleRepositoryBuilder.builder(
                        EnterpriseAdminCatalogFixtures.accessibleRepository())
                .fullName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fullName");
    }
}
