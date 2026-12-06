package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageVersionVersionTest {

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitHubManageVersionVersionBuilder builder = GitHubManageVersionVersionBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageVersionVersion())
                .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldRefuse_whenBuildIdDoesNotMatchThePattern() {
        final GitHubManageVersionVersionBuilder builder = GitHubManageVersionVersionBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageVersionVersion())
                .buildId("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("buildId");
    }
}
