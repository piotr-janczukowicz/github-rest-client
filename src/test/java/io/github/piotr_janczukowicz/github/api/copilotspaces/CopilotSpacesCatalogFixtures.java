package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CopilotSpacesCatalogFixtures {

    private CopilotSpacesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddCollaboratorForOrgPayload addCollaboratorForOrgPayload() {
        return GitHubAddCollaboratorForOrgPayloadBuilder.builder()
                .actorType(GitHubCopilotSpaceActorType.USER)
                .actorIdentifier("actor_identifier")
                .role(GitHubCopilotSpaceCollaboratorRole.READER)
                .build();
    }

    public static GitHubAddCollaboratorForUserPayload addCollaboratorForUserPayload() {
        return GitHubAddCollaboratorForUserPayloadBuilder.builder()
                .actorType(GitHubCopilotSpaceActorType.USER)
                .actorIdentifier("actor_identifier")
                .role(GitHubCopilotSpaceCollaboratorRole.READER)
                .build();
    }

    public static GitHubCopilotSpace copilotSpace() {
        return GitHubCopilotSpaceBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .name("My Development Space")
                .description("A space for discussing React development patterns")
                .generalInstructions("Help with React development patterns and best practices")
                .baseRole(GitHubCopilotSpaceBaseRole.READER)
                .owner(CommonCatalogFixtures.simpleUser())
                .creator(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("https://github.com/copilot/spaces/octo-org/5")
                .apiUrl("https://api.github.com/organizations/1/copilot-spaces/5")
                .resourcesAttributes(List.of(copilotSpaceResourceAttribute()))
                .build();
    }

    public static GitHubCopilotSpaceCollaboratorsPage copilotSpaceCollaboratorsPage() {
        return GitHubCopilotSpaceCollaboratorsPageBuilder.builder()
                .collaborators(List.of(copilotSpaceUserCollaborator()))
                .build();
    }

    public static GitHubCopilotSpaceResource copilotSpaceResource() {
        return GitHubCopilotSpaceResourceBuilder.builder()
                .id(3_000_000_000L)
                .resourceType(GitHubCopilotSpaceResourceType.REPOSITORY)
                .copilotChatAttachmentId(3_000_000_000L)
                .metadata(Map.of("key", "value"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCopilotSpaceResourceAttribute copilotSpaceResourceAttribute() {
        return GitHubCopilotSpaceResourceAttributeBuilder.builder()
                .id(3_000_000_000L)
                .resourceType(GitHubCopilotSpaceResourceType.REPOSITORY)
                .copilotChatAttachmentId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .metadata(copilotSpaceResourceAttributeMetadata())
                .build();
    }

    public static GitHubCopilotSpaceResourceAttributeInput copilotSpaceResourceAttributeInput() {
        return GitHubCopilotSpaceResourceAttributeInputBuilder.builder()
                .resourceType(GitHubCopilotSpaceResourceType.REPOSITORY)
                .metadata(copilotSpaceResourceAttributeInputMetadata())
                .build();
    }

    public static GitHubCopilotSpaceResourceAttributeInputMetadata copilotSpaceResourceAttributeInputMetadata() {
        return GitHubCopilotSpaceResourceAttributeInputMetadataBuilder.builder()
                .repositoryId(3_000_000_000L)
                .filePath("file_path")
                .text("text")
                .name("name")
                .number(1)
                .build();
    }

    public static GitHubCopilotSpaceResourceAttributeMetadata copilotSpaceResourceAttributeMetadata() {
        return GitHubCopilotSpaceResourceAttributeMetadataBuilder.builder()
                .repositoryId(3_000_000_000L)
                .filePath("file_path")
                .text("text")
                .name("name")
                .number(1)
                .copilotChatAttachmentId(3_000_000_000L)
                .mediaType("media_type")
                .url("url")
                .height(1)
                .width(1)
                .build();
    }

    public static GitHubCopilotSpaceResourcesPage copilotSpaceResourcesPage() {
        return GitHubCopilotSpaceResourcesPageBuilder.builder()
                .resources(List.of(copilotSpaceResource()))
                .build();
    }

    public static GitHubCopilotSpaceTeamCollaborator copilotSpaceTeamCollaborator() {
        return GitHubCopilotSpaceTeamCollaboratorBuilder.builder()
                .actorType(GitHubCopilotSpaceTeamCollaboratorActorType.TEAM)
                .role(GitHubCopilotSpaceCollaboratorRole.READER)
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .slug("slug")
                .type(GitHubCopilotSpaceTeamCollaboratorType.TEAM)
                .description("description")
                .privacy("privacy")
                .notificationSetting("notification_setting")
                .url("url")
                .htmlUrl("html_url")
                .membersUrl("members_url")
                .repositoriesUrl("repositories_url")
                .organizationId(3_000_000_000L)
                .build();
    }

    public static GitHubCopilotSpaceUserCollaborator copilotSpaceUserCollaborator() {
        return GitHubCopilotSpaceUserCollaboratorBuilder.builder()
                .name("name")
                .email("email")
                .login("octocat")
                .id(3_000_000_000L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("41d064eb2195891e12d0413f63227ea7")
                .url("https://api.github.com/users/octocat")
                .htmlUrl("https://github.com/octocat")
                .followersUrl("https://api.github.com/users/octocat/followers")
                .followingUrl("https://api.github.com/users/octocat/following{/other_user}")
                .gistsUrl("https://api.github.com/users/octocat/gists{/gist_id}")
                .starredUrl("https://api.github.com/users/octocat/starred{/owner}{/repo}")
                .subscriptionsUrl("https://api.github.com/users/octocat/subscriptions")
                .organizationsUrl("https://api.github.com/users/octocat/orgs")
                .reposUrl("https://api.github.com/users/octocat/repos")
                .eventsUrl("https://api.github.com/users/octocat/events{/privacy}")
                .receivedEventsUrl("https://api.github.com/users/octocat/received_events")
                .type("User")
                .siteAdmin(true)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .actorType(GitHubCopilotSpaceUserCollaboratorActorType.USER)
                .role(GitHubCopilotSpaceCollaboratorRole.READER)
                .build();
    }

    public static GitHubCopilotSpacesPage copilotSpacesPage() {
        return GitHubCopilotSpacesPageBuilder.builder()
                .spaces(List.of(copilotSpace()))
                .build();
    }

    public static GitHubCreateCopilotSpaceForOrgPayload createCopilotSpaceForOrgPayload() {
        return GitHubCreateCopilotSpaceForOrgPayloadBuilder.builder()
                .name("Team Planning Space")
                .description("Organization space for team planning and coordination")
                .generalInstructions("Help the team with planning and coordination tasks")
                .baseRole(GitHubCopilotSpaceBaseRole.READER)
                .resourcesAttributes(List.of(copilotSpaceResourceAttributeInput()))
                .build();
    }

    public static GitHubCreateCopilotSpaceForUserPayload createCopilotSpaceForUserPayload() {
        return GitHubCreateCopilotSpaceForUserPayloadBuilder.builder()
                .name("My Development Space")
                .description("Personal space for development assistance")
                .generalInstructions("Help me with React development patterns and best practices")
                .baseRole(GitHubCopilotSpaceUserBaseRole.READER)
                .resourcesAttributes(List.of(copilotSpaceResourceAttributeInput()))
                .build();
    }

    public static GitHubCreateResourcePayload createResourcePayload() {
        return GitHubCreateResourcePayloadBuilder.builder()
                .resourceType(GitHubCreateResourceType.REPOSITORY)
                .metadata(Map.of("key", "value"))
                .build();
    }

    public static GitHubUpdateCollaboratorPayload updateCollaboratorPayload() {
        return GitHubUpdateCollaboratorPayloadBuilder.builder()
                .role(GitHubUpdateCollaboratorRole.READER)
                .build();
    }

    public static GitHubUpdateCopilotSpaceForOrgPayload updateCopilotSpaceForOrgPayload() {
        return GitHubUpdateCopilotSpaceForOrgPayloadBuilder.builder()
                .name("Updated Team Planning Space")
                .description("Updated organization space for team planning and coordination")
                .generalInstructions("Updated instructions to help the team with planning and coordination tasks")
                .baseRole(GitHubCopilotSpaceBaseRole.READER)
                .resourcesAttributes(List.of(copilotSpaceResourceAttributeInput()))
                .build();
    }

    public static GitHubUpdateCopilotSpaceForUserPayload updateCopilotSpaceForUserPayload() {
        return GitHubUpdateCopilotSpaceForUserPayloadBuilder.builder()
                .name("Updated Development Space")
                .description("Updated personal space for development assistance")
                .generalInstructions(
                        "Updated instructions to help me with React development patterns and best practices")
                .baseRole(GitHubCopilotSpaceUserBaseRole.READER)
                .resourcesAttributes(List.of(copilotSpaceResourceAttributeInput()))
                .build();
    }

    public static GitHubUpdateResourcePayload updateResourcePayload() {
        return GitHubUpdateResourcePayloadBuilder.builder()
                .metadata(Map.of("key", "value"))
                .build();
    }
}
