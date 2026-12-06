package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import java.time.Instant;

public final class CollaboratorsCatalogFixtures {

    private CollaboratorsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubAddCollaboratorPayload addCollaboratorPayload() {
        return GitHubAddCollaboratorPayloadBuilder.builder()
                .permission("permission")
                .build();
    }

    public static GitHubCollaborator collaborator() {
        return GitHubCollaboratorBuilder.builder()
                .login("octocat")
                .id(3_000_000_000L)
                .email("email")
                .name("name")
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
                .permissions(collaboratorPermissions())
                .roleName("admin")
                .userViewType("public")
                .build();
    }

    public static GitHubCollaboratorPermissions collaboratorPermissions() {
        return GitHubCollaboratorPermissionsBuilder.builder()
                .pull(true)
                .triage(true)
                .push(true)
                .maintain(true)
                .admin(true)
                .build();
    }

    public static GitHubListCollaboratorsFilter listCollaboratorsFilter() {
        return GitHubListCollaboratorsFilterBuilder.builder()
                .affiliation(GitHubCollaboratorAffiliation.OUTSIDE)
                .permission(GitHubCollaboratorPermission.PULL)
                .build();
    }

    public static GitHubRepositoryCollaboratorPermission repositoryCollaboratorPermission() {
        return GitHubRepositoryCollaboratorPermissionBuilder.builder()
                .permission("permission")
                .roleName("admin")
                .user(collaborator())
                .build();
    }

    public static GitHubRepositoryInvitation repositoryInvitation() {
        return GitHubRepositoryInvitationBuilder.builder()
                .id(3_000_000_000L)
                .repository(CommonCatalogFixtures.minimalRepository())
                .invitee(CommonCatalogFixtures.simpleUser())
                .inviter(CommonCatalogFixtures.simpleUser())
                .permissions(GitHubRepositoryInvitationPermission.READ)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expired(true)
                .url("https://api.github.com/user/repository-invitations/1")
                .htmlUrl("https://github.com/octocat/Hello-World/invitations")
                .nodeId("node_id")
                .build();
    }

    public static GitHubUpdateRepositoryInvitationPayload updateRepositoryInvitationPayload() {
        return GitHubUpdateRepositoryInvitationPayloadBuilder.builder()
                .permissions(GitHubRepositoryInvitationPermission.READ)
                .build();
    }
}
