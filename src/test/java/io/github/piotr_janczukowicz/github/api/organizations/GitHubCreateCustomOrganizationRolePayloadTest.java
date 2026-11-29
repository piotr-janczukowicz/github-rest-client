package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCustomOrganizationRolePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateCustomOrganizationRolePayloadBuilder builder =
                GitHubCreateCustomOrganizationRolePayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPermissionsIsNull() {
        final GitHubCreateCustomOrganizationRolePayloadBuilder builder =
                GitHubCreateCustomOrganizationRolePayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload())
                        .permissions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("permissions");
    }

    @Test
    void constructor_shouldCopyPermissions_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateCustomOrganizationRolePayload value =
                GitHubCreateCustomOrganizationRolePayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload())
                        .permissions(source)
                        .build();

        source.clear();

        assertThat(value.permissions()).isEqualTo(List.of("item-0"));
    }
}
