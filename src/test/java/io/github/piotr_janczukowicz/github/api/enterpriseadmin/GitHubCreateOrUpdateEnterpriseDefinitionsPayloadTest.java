package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateEnterpriseDefinitionsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload())
                        .properties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }

    @Test
    void constructor_shouldRefuse_whenPropertiesHasTooFewItems() {
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload())
                        .properties(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPropertiesHasTooManyItems() {
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload())
                        .properties(
                                Collections.nCopies(101, EnterpriseAdminCatalogFixtures.organizationCustomProperty()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyProperties_whenSourceChanges() {
        final List<GitHubOrganizationCustomProperty> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.organizationCustomProperty()));
        final GitHubCreateOrUpdateEnterpriseDefinitionsPayload value =
                GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload())
                        .properties(source)
                        .build();

        source.clear();

        assertThat(value.properties()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.organizationCustomProperty()));
    }
}
