package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ScimCatalogFixturesTest {

    @Test
    void listProvisionedIdentitiesFilter_shouldEqualItsBuilderCopy() {
        final GitHubListProvisionedIdentitiesFilter fixture = ScimCatalogFixtures.listProvisionedIdentitiesFilter();

        assertThat(GitHubListProvisionedIdentitiesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void provisionAndInviteUserEmail_shouldEqualItsBuilderCopy() {
        final GitHubProvisionAndInviteUserEmail fixture = ScimCatalogFixtures.provisionAndInviteUserEmail();

        assertThat(GitHubProvisionAndInviteUserEmailBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void provisionAndInviteUserName_shouldEqualItsBuilderCopy() {
        final GitHubProvisionAndInviteUserName fixture = ScimCatalogFixtures.provisionAndInviteUserName();

        assertThat(GitHubProvisionAndInviteUserNameBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void provisionAndInviteUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubProvisionAndInviteUserPayload fixture = ScimCatalogFixtures.provisionAndInviteUserPayload();

        assertThat(GitHubProvisionAndInviteUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void scimUser_shouldEqualItsBuilderCopy() {
        final GitHubScimUser fixture = ScimCatalogFixtures.scimUser();

        assertThat(GitHubScimUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserEmail_shouldEqualItsBuilderCopy() {
        final GitHubScimUserEmail fixture = ScimCatalogFixtures.scimUserEmail();

        assertThat(GitHubScimUserEmailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserGroup_shouldEqualItsBuilderCopy() {
        final GitHubScimUserGroup fixture = ScimCatalogFixtures.scimUserGroup();

        assertThat(GitHubScimUserGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserList_shouldEqualItsBuilderCopy() {
        final GitHubScimUserList fixture = ScimCatalogFixtures.scimUserList();

        assertThat(GitHubScimUserListBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserMeta_shouldEqualItsBuilderCopy() {
        final GitHubScimUserMeta fixture = ScimCatalogFixtures.scimUserMeta();

        assertThat(GitHubScimUserMetaBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserName_shouldEqualItsBuilderCopy() {
        final GitHubScimUserName fixture = ScimCatalogFixtures.scimUserName();

        assertThat(GitHubScimUserNameBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserOperation_shouldEqualItsBuilderCopy() {
        final GitHubScimUserOperation fixture = ScimCatalogFixtures.scimUserOperation();

        assertThat(GitHubScimUserOperationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void scimUserRole_shouldEqualItsBuilderCopy() {
        final GitHubScimUserRole fixture = ScimCatalogFixtures.scimUserRole();

        assertThat(GitHubScimUserRoleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void setInformationForProvisionedUserEmail_shouldEqualItsBuilderCopy() {
        final GitHubSetInformationForProvisionedUserEmail fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserEmail();

        assertThat(GitHubSetInformationForProvisionedUserEmailBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setInformationForProvisionedUserName_shouldEqualItsBuilderCopy() {
        final GitHubSetInformationForProvisionedUserName fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserName();

        assertThat(GitHubSetInformationForProvisionedUserNameBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void setInformationForProvisionedUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubSetInformationForProvisionedUserPayload fixture =
                ScimCatalogFixtures.setInformationForProvisionedUserPayload();

        assertThat(GitHubSetInformationForProvisionedUserPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAttributeForUserOperation_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAttributeForUserOperation fixture = ScimCatalogFixtures.updateAttributeForUserOperation();

        assertThat(GitHubUpdateAttributeForUserOperationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAttributeForUserPayload_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAttributeForUserPayload fixture = ScimCatalogFixtures.updateAttributeForUserPayload();

        assertThat(GitHubUpdateAttributeForUserPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAttributeForUserValueEmail_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAttributeForUserValueEmail fixture = ScimCatalogFixtures.updateAttributeForUserValueEmail();

        assertThat(GitHubUpdateAttributeForUserValueEmailBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void updateAttributeForUserValueObject_shouldEqualItsBuilderCopy() {
        final GitHubUpdateAttributeForUserValueObject fixture = ScimCatalogFixtures.updateAttributeForUserValueObject();

        assertThat(GitHubUpdateAttributeForUserValueObjectBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
