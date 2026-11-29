package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateEnterpriseValuesPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationLoginsIsNull() {
        final GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .organizationLogins(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationLogins");
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationLoginsHasTooFewItems() {
        final GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .organizationLogins(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenOrganizationLoginsHasTooManyItems() {
        final GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .organizationLogins(List.of(
                                "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7",
                                "item-8", "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15",
                                "item-16", "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23",
                                "item-24", "item-25", "item-26", "item-27", "item-28", "item-29", "item-30"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyOrganizationLogins_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateOrUpdateEnterpriseValuesPayload value =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .organizationLogins(source)
                        .build();

        source.clear();

        assertThat(value.organizationLogins()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .properties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }

    @Test
    void constructor_shouldCopyProperties_whenSourceChanges() {
        final List<GitHubCustomPropertyValue> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.customPropertyValue()));
        final GitHubCreateOrUpdateEnterpriseValuesPayload value =
                GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload())
                        .properties(source)
                        .build();

        source.clear();

        assertThat(value.properties()).isEqualTo(List.of(CommonCatalogFixtures.customPropertyValue()));
    }
}
