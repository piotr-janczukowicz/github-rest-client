package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder builder =
                GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload())
                        .properties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }

    @Test
    void constructor_shouldCopyProperties_whenSourceChanges() {
        final List<GitHubCustomPropertyValue> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.customPropertyValue()));
        final GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayload value =
                GitHubCustomPropertiesForOrgsCreateOrUpdateValuesPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload())
                        .properties(source)
                        .build();

        source.clear();

        assertThat(value.properties()).isEqualTo(List.of(CommonCatalogFixtures.customPropertyValue()));
    }
}
