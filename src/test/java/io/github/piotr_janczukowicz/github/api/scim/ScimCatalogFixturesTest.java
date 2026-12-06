package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ScimCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenListProvisionedIdentitiesFilterIsCopied() {
        final GitHubListProvisionedIdentitiesFilter fixture = ScimCatalogFixtures.listProvisionedIdentitiesFilter();

        assertThat(GitHubListProvisionedIdentitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProvisionAndInviteUserEmailIsCopied() {
        final GitHubProvisionAndInviteUserEmail fixture = ScimCatalogFixtures.provisionAndInviteUserEmail();

        assertThat(GitHubProvisionAndInviteUserEmailBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProvisionAndInviteUserNameIsCopied() {
        final GitHubProvisionAndInviteUserName fixture = ScimCatalogFixtures.provisionAndInviteUserName();

        assertThat(GitHubProvisionAndInviteUserNameBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProvisionAndInviteUserPayloadIsCopied() {
        final GitHubProvisionAndInviteUserPayload fixture = ScimCatalogFixtures.provisionAndInviteUserPayload();

        assertThat(GitHubProvisionAndInviteUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserIsCopied() {
        final GitHubScimUser fixture = ScimCatalogFixtures.scimUser();

        assertThat(GitHubScimUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserEmailIsCopied() {
        final GitHubScimUserEmail fixture = ScimCatalogFixtures.scimUserEmail();

        assertThat(GitHubScimUserEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserGroupIsCopied() {
        final GitHubScimUserGroup fixture = ScimCatalogFixtures.scimUserGroup();

        assertThat(GitHubScimUserGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserListIsCopied() {
        final GitHubScimUserList fixture = ScimCatalogFixtures.scimUserList();

        assertThat(GitHubScimUserListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserMetaIsCopied() {
        final GitHubScimUserMeta fixture = ScimCatalogFixtures.scimUserMeta();

        assertThat(GitHubScimUserMetaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserNameIsCopied() {
        final GitHubScimUserName fixture = ScimCatalogFixtures.scimUserName();

        assertThat(GitHubScimUserNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserOperationIsCopied() {
        final GitHubScimUserOperation fixture = ScimCatalogFixtures.scimUserOperation();

        assertThat(GitHubScimUserOperationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenScimUserRoleIsCopied() {
        final GitHubScimUserRole fixture = ScimCatalogFixtures.scimUserRole();

        assertThat(GitHubScimUserRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetInformationForProvisionedUserEmailIsCopied() {
        final GitHubSetInformationForProvisionedUserEmail fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserEmail();

        assertThat(GitHubSetInformationForProvisionedUserEmailBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetInformationForProvisionedUserNameIsCopied() {
        final GitHubSetInformationForProvisionedUserName fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserName();

        assertThat(GitHubSetInformationForProvisionedUserNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSetInformationForProvisionedUserPayloadIsCopied() {
        final GitHubSetInformationForProvisionedUserPayload fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserPayload();

        assertThat(GitHubSetInformationForProvisionedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAttributeForUserOperationIsCopied() {
        final GitHubUpdateAttributeForUserOperation fixture = ScimCatalogFixtures.updateAttributeForUserOperation();

        assertThat(GitHubUpdateAttributeForUserOperationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAttributeForUserPayloadIsCopied() {
        final GitHubUpdateAttributeForUserPayload fixture = ScimCatalogFixtures.updateAttributeForUserPayload();

        assertThat(GitHubUpdateAttributeForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAttributeForUserValueEmailIsCopied() {
        final GitHubUpdateAttributeForUserValueEmail fixture = ScimCatalogFixtures.updateAttributeForUserValueEmail();

        assertThat(GitHubUpdateAttributeForUserValueEmailBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUpdateAttributeForUserValueObjectIsCopied() {
        final GitHubUpdateAttributeForUserValueObject fixture = ScimCatalogFixtures.updateAttributeForUserValueObject();

        assertThat(GitHubUpdateAttributeForUserValueObjectBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
