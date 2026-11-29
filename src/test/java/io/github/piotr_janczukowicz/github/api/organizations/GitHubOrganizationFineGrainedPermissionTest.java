package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationFineGrainedPermissionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubOrganizationFineGrainedPermissionBuilder builder =
                GitHubOrganizationFineGrainedPermissionBuilder.builder(
                                OrganizationsCatalogFixtures.organizationFineGrainedPermission())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDescriptionIsNull() {
        final GitHubOrganizationFineGrainedPermissionBuilder builder =
                GitHubOrganizationFineGrainedPermissionBuilder.builder(
                                OrganizationsCatalogFixtures.organizationFineGrainedPermission())
                        .description(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("description");
    }
}
