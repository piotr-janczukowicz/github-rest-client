package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class ScimCatalogFixtures {

    private ScimCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubListProvisionedIdentitiesFilter listProvisionedIdentitiesFilter() {
        return GitHubListProvisionedIdentitiesFilterBuilder.builder()
                .filter("filter")
                .build();
    }

    public static GitHubProvisionAndInviteUserEmail provisionAndInviteUserEmail() {
        return GitHubProvisionAndInviteUserEmailBuilder.builder()
                .value("value")
                .primary(true)
                .type("type")
                .build();
    }

    public static GitHubProvisionAndInviteUserName provisionAndInviteUserName() {
        return GitHubProvisionAndInviteUserNameBuilder.builder()
                .givenName("givenName")
                .familyName("familyName")
                .formatted("formatted")
                .build();
    }

    public static GitHubProvisionAndInviteUserPayload provisionAndInviteUserPayload() {
        return GitHubProvisionAndInviteUserPayloadBuilder.builder()
                .userName("someone@example.com")
                .displayName("Jon Doe")
                .name(provisionAndInviteUserName())
                .emails(List.of(provisionAndInviteUserEmail()))
                .schemas(List.of("schema"))
                .externalId("externalId")
                .groups(List.of("group"))
                .active(true)
                .build();
    }

    public static GitHubScimUser scimUser() {
        return GitHubScimUserBuilder.builder()
                .schemas(List.of("urn:ietf:params:scim:schemas:core:2.0:User"))
                .id("1b78eada-9baa-11e6-9eb6-a431576d590e")
                .externalId("a7b0f98395")
                .userName("someone@example.com")
                .profileUrl("https://github.com/octocat")
                .displayName("Jon Doe")
                .name(scimUserName())
                .emails(List.of(scimUserEmail()))
                .active(true)
                .meta(scimUserMeta())
                .organizationId(3_000_000_000L)
                .operations(List.of(scimUserOperation()))
                .groups(List.of(scimUserGroup()))
                .roles(List.of(scimUserRole()))
                .build();
    }

    public static GitHubScimUserEmail scimUserEmail() {
        return GitHubScimUserEmailBuilder.builder()
                .value("value")
                .primary(true)
                .type("type")
                .build();
    }

    public static GitHubScimUserGroup scimUserGroup() {
        return GitHubScimUserGroupBuilder.builder()
                .value("value")
                .display("display")
                .build();
    }

    public static GitHubScimUserList scimUserList() {
        return GitHubScimUserListBuilder.builder()
                .schemas(List.of("urn:ietf:params:scim:api:messages:2.0:ListResponse"))
                .totalResults(1)
                .itemsPerPage(1)
                .startIndex(1)
                .resources(List.of(scimUser()))
                .build();
    }

    public static GitHubScimUserMeta scimUserMeta() {
        return GitHubScimUserMetaBuilder.builder()
                .resourceType("User")
                .created(Instant.parse("2026-01-01T00:00:00Z"))
                .lastModified(Instant.parse("2026-01-01T00:00:00Z"))
                .location(
                        "https://api.github.com/scim/v2/organizations/myorg-123abc55141bfd8f/Users/c42772b5-2029-11e9-8543-9264a97dec8d")
                .build();
    }

    public static GitHubScimUserName scimUserName() {
        return GitHubScimUserNameBuilder.builder()
                .givenName("givenName")
                .familyName("familyName")
                .formatted("formatted")
                .build();
    }

    public static GitHubScimUserOperation scimUserOperation() {
        return GitHubScimUserOperationBuilder.builder()
                .op(GitHubScimUserOperationOp.ADD)
                .path("path")
                .value(GitHubScimOperationValue.of("text"))
                .build();
    }

    public static GitHubScimUserRole scimUserRole() {
        return GitHubScimUserRoleBuilder.builder()
                .value("value")
                .primary(true)
                .type("type")
                .display("display")
                .build();
    }

    public static GitHubSetInformationForProvisionedUserEmail setInformationForProvisionedUserEmail() {
        return GitHubSetInformationForProvisionedUserEmailBuilder.builder()
                .type("type")
                .value("value")
                .primary(true)
                .build();
    }

    public static GitHubSetInformationForProvisionedUserName setInformationForProvisionedUserName() {
        return GitHubSetInformationForProvisionedUserNameBuilder.builder()
                .givenName("givenName")
                .familyName("familyName")
                .formatted("formatted")
                .build();
    }

    public static GitHubSetInformationForProvisionedUserPayload setInformationForProvisionedUserPayload() {
        return GitHubSetInformationForProvisionedUserPayloadBuilder.builder()
                .schemas(List.of("schema"))
                .displayName("Jon Doe")
                .externalId("externalId")
                .groups(List.of("group"))
                .active(true)
                .userName("someone@example.com")
                .name(setInformationForProvisionedUserName())
                .emails(List.of(setInformationForProvisionedUserEmail()))
                .build();
    }

    public static GitHubUpdateAttributeForUserOperation updateAttributeForUserOperation() {
        return GitHubUpdateAttributeForUserOperationBuilder.builder()
                .op(GitHubUpdateAttributeForUserOperationOp.ADD)
                .path("path")
                .value(updateAttributeForUserValueObject())
                .build();
    }

    public static GitHubUpdateAttributeForUserPayload updateAttributeForUserPayload() {
        return GitHubUpdateAttributeForUserPayloadBuilder.builder()
                .schemas(List.of("schema"))
                .operations(List.of(updateAttributeForUserOperation()))
                .build();
    }

    public static GitHubUpdateAttributeForUserValueEmail updateAttributeForUserValueEmail() {
        return GitHubUpdateAttributeForUserValueEmailBuilder.builder()
                .value("value")
                .primary(true)
                .build();
    }

    public static GitHubUpdateAttributeForUserValueObject updateAttributeForUserValueObject() {
        return GitHubUpdateAttributeForUserValueObjectBuilder.builder()
                .active(OptionalNull.of(true))
                .userName(OptionalNull.of("userName"))
                .externalId(OptionalNull.of("externalId"))
                .givenName(OptionalNull.of("givenName"))
                .familyName(OptionalNull.of("familyName"))
                .build();
    }
}
