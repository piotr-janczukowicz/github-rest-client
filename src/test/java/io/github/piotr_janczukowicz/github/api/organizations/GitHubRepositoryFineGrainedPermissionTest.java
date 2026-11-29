package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryFineGrainedPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubRepositoryFineGrainedPermissionBuilder builder =
                GitHubRepositoryFineGrainedPermissionBuilder.builder(
                                OrganizationsCatalogFixtures.repositoryFineGrainedPermission())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitHubRepositoryFineGrainedPermissionBuilder builder =
                GitHubRepositoryFineGrainedPermissionBuilder.builder(
                                OrganizationsCatalogFixtures.repositoryFineGrainedPermission())
                        .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }
}
