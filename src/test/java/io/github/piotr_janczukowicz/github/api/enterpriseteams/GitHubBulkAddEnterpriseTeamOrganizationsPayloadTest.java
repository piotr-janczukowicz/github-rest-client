package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkAddEnterpriseTeamOrganizationsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationSlugsIsNull() {
        final GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder builder =
                GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder.builder(
                                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload())
                        .organizationSlugs(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationSlugs");
    }

    @Test
    void constructor_shouldCopyOrganizationSlugs_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubBulkAddEnterpriseTeamOrganizationsPayload value =
                GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder.builder(
                                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload())
                        .organizationSlugs(source)
                        .build();

        source.clear();

        assertThat(value.organizationSlugs()).isEqualTo(List.of("item-0"));
    }
}
