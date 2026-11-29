package io.github.piotr_janczukowicz.github.api.collaborators;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryCollaboratorPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenPermissionIsNull() {
        final GitHubRepositoryCollaboratorPermissionBuilder builder =
                GitHubRepositoryCollaboratorPermissionBuilder.builder(
                                CollaboratorsCatalogFixtures.repositoryCollaboratorPermission())
                        .permission(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permission");
    }

    @Test
    void constructor_shouldRefuseNull_whenRoleNameIsNull() {
        final GitHubRepositoryCollaboratorPermissionBuilder builder =
                GitHubRepositoryCollaboratorPermissionBuilder.builder(
                                CollaboratorsCatalogFixtures.repositoryCollaboratorPermission())
                        .roleName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("roleName");
    }
}
