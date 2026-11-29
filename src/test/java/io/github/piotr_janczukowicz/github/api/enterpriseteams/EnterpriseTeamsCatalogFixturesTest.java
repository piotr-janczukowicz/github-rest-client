package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseTeamsCatalogFixturesTest {

    @Test
    void bulkAddEnterpriseTeamMembershipsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkAddEnterpriseTeamMembershipsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload();

        assertThat(GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkAddEnterpriseTeamOrganizationsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkAddEnterpriseTeamOrganizationsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload();

        assertThat(GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkRemoveEnterpriseTeamMembershipsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload();

        assertThat(GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void bulkRemoveEnterpriseTeamOrganizationsPayload_shouldEqualItsBuilderCopy() {
        final GitHubBulkRemoveEnterpriseTeamOrganizationsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload();

        assertThat(GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void createEnterpriseTeamPayload_shouldEqualItsBuilderCopy() {
        final GitHubCreateEnterpriseTeamPayload fixture = EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload();

        assertThat(GitHubCreateEnterpriseTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void enterpriseTeamWithMemberCount_shouldEqualItsBuilderCopy() {
        final GitHubEnterpriseTeamWithMemberCount fixture =
                EnterpriseTeamsCatalogFixtures.enterpriseTeamWithMemberCount();

        assertThat(GitHubEnterpriseTeamWithMemberCountBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateEnterpriseTeamPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateEnterpriseTeamPayload fixture = EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload();

        assertThat(GitHubUpdateEnterpriseTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
