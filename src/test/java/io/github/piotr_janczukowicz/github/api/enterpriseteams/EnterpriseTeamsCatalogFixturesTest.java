package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EnterpriseTeamsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBulkAddEnterpriseTeamMembershipsPayloadIsCopied() {
        final GitHubBulkAddEnterpriseTeamMembershipsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamMembershipsPayload();

        assertThat(GitHubBulkAddEnterpriseTeamMembershipsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkAddEnterpriseTeamOrganizationsPayloadIsCopied() {
        final GitHubBulkAddEnterpriseTeamOrganizationsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkAddEnterpriseTeamOrganizationsPayload();

        assertThat(GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkRemoveEnterpriseTeamMembershipsPayloadIsCopied() {
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload();

        assertThat(GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkRemoveEnterpriseTeamOrganizationsPayloadIsCopied() {
        final GitHubBulkRemoveEnterpriseTeamOrganizationsPayload fixture =
                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamOrganizationsPayload();

        assertThat(GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCreateEnterpriseTeamPayloadIsCopied() {
        final GitHubCreateEnterpriseTeamPayload fixture = EnterpriseTeamsCatalogFixtures.createEnterpriseTeamPayload();

        assertThat(GitHubCreateEnterpriseTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenEnterpriseTeamWithMemberCountIsCopied() {
        final GitHubEnterpriseTeamWithMemberCount fixture =
                EnterpriseTeamsCatalogFixtures.enterpriseTeamWithMemberCount();

        assertThat(GitHubEnterpriseTeamWithMemberCountBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateEnterpriseTeamPayloadIsCopied() {
        final GitHubUpdateEnterpriseTeamPayload fixture = EnterpriseTeamsCatalogFixtures.updateEnterpriseTeamPayload();

        assertThat(GitHubUpdateEnterpriseTeamPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
