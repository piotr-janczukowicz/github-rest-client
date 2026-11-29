package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationCustomPropertyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenValueTypeIsNull() {
        final GitHubOrganizationCustomPropertyPayloadBuilder builder =
                GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                        .valueType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("valueType");
    }

    @Test
    void constructor_shouldRefuse_whenAllowedValuesHasTooManyItems() {
        final GitHubOrganizationCustomPropertyPayloadBuilder builder =
                GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                        .allowedValues(OptionalNull.of(IntStream.rangeClosed(0, 200)
                                .mapToObj(i -> "item-" + i)
                                .toList()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAllowedValues_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .allowedValues(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.allowedValues()).isEqualTo(OptionalNull.of(List.of("item-0")));
    }

    @Test
    void constructor_shouldKeepAllowedValuesCleared_whenAllowedValuesIsOfNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .allowedValues(OptionalNull.ofNull())
                .build();

        assertThat(value.allowedValues()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveAllowedValuesNull_whenAllowedValuesIsNull() {
        final GitHubOrganizationCustomPropertyPayload value = GitHubOrganizationCustomPropertyPayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload())
                .allowedValues(null)
                .build();

        assertThat(value.allowedValues()).isNull();
    }
}
