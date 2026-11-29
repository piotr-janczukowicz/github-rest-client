package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCustomPropertyTest {

    @Test
    void constructor_shouldRefuseNull_whenPropertyNameIsNull() {
        final GitHubOrganizationCustomPropertyBuilder builder = GitHubOrganizationCustomPropertyBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomProperty())
                .propertyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("propertyName");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueTypeIsNull() {
        final GitHubOrganizationCustomPropertyBuilder builder = GitHubOrganizationCustomPropertyBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomProperty())
                .valueType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("valueType");
    }

    @Test
    void constructor_shouldCopyAllowedValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubOrganizationCustomProperty value = GitHubOrganizationCustomPropertyBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomProperty())
                .allowedValues(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.allowedValues()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepAllowedValuesCleared_whenAllowedValuesIsOfNull() {
        final GitHubOrganizationCustomProperty value = GitHubOrganizationCustomPropertyBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomProperty())
                .allowedValues(OptionalNull.ofNull())
                .build();

        assertThat(value.allowedValues()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveAllowedValuesNull_whenAllowedValuesIsNull() {
        final GitHubOrganizationCustomProperty value = GitHubOrganizationCustomPropertyBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomProperty())
                .allowedValues(null)
                .build();

        assertThat(value.allowedValues()).isNull();
    }
}
