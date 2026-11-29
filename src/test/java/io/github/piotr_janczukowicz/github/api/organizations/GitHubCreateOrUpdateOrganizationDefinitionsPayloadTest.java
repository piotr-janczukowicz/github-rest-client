package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyBatchItemPayload;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateOrganizationDefinitionsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload())
                        .properties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }

    @Test
    void constructor_shouldRefuse_whenPropertiesHasTooFewItems() {
        final GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload())
                        .properties(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPropertiesHasTooManyItems() {
        final GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder builder =
                GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload())
                        .properties(Collections.nCopies(101, CommonCatalogFixtures.customPropertyBatchItemPayload()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyProperties_whenSourceChanges() {
        final List<GitHubCustomPropertyBatchItemPayload> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.customPropertyBatchItemPayload()));
        final GitHubCreateOrUpdateOrganizationDefinitionsPayload value =
                GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload())
                        .properties(source)
                        .build();

        source.clear();

        assertThat(value.properties()).isEqualTo(List.of(CommonCatalogFixtures.customPropertyBatchItemPayload()));
    }
}
