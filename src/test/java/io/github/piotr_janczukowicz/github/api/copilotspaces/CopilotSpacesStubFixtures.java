package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;

/**
 * The collaborators the rest/json stubs {@code copilot-space-user-collaborator.json} and
 * {@code copilot-space-team-collaborator.json} hold, with their HEAD values (the generated
 * {@code CopilotSpacesCatalogFixtures} holds sample values).
 */
public final class CopilotSpacesStubFixtures {

    private static final String OCTOCAT_API = "https://api.github.com/users/octocat";

    private CopilotSpacesStubFixtures() {}

    public static GitHubCopilotSpaceUserCollaborator userCollaborator() {
        return GitHubCopilotSpaceUserCollaboratorBuilder.builder()
                .name("monalisa octocat")
                .email("octocat@github.com")
                .login("octocat")
                .id(1L)
                .nodeId("MDQ6VXNlcjE=")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .gravatarId("")
                .url(OCTOCAT_API)
                .htmlUrl("https://github.com/octocat")
                .followersUrl(OCTOCAT_API + "/followers")
                .followingUrl(OCTOCAT_API + "/following{/other_user}")
                .gistsUrl(OCTOCAT_API + "/gists{/gist_id}")
                .starredUrl(OCTOCAT_API + "/starred{/owner}{/repo}")
                .subscriptionsUrl(OCTOCAT_API + "/subscriptions")
                .organizationsUrl(OCTOCAT_API + "/orgs")
                .reposUrl(OCTOCAT_API + "/repos")
                .eventsUrl(OCTOCAT_API + "/events{/privacy}")
                .receivedEventsUrl(OCTOCAT_API + "/received_events")
                .type("User")
                .siteAdmin(false)
                .starredAt(Instant.parse("2020-11-02T16:12:33Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .actorType(GitHubCopilotSpaceUserCollaboratorActorType.USER)
                .role(GitHubCopilotSpaceCollaboratorRole.WRITER)
                .build();
    }

    public static GitHubCopilotSpaceTeamCollaborator teamCollaborator() {
        return GitHubCopilotSpaceTeamCollaboratorBuilder.builder()
                .actorType(GitHubCopilotSpaceTeamCollaboratorActorType.TEAM)
                .role(GitHubCopilotSpaceCollaboratorRole.READER)
                .id(1L)
                .nodeId("MDQ6VGVhbTE=")
                .name("Justice League")
                .slug("justice-league")
                .type(GitHubCopilotSpaceTeamCollaboratorType.TEAM)
                .description("A great team.")
                .privacy("closed")
                .notificationSetting("notifications_enabled")
                .url("https://api.github.com/teams/1")
                .htmlUrl("https://github.com/orgs/github/teams/justice-league")
                .membersUrl("https://api.github.com/teams/1/members{/member}")
                .repositoriesUrl("https://api.github.com/teams/1/repos")
                .organizationId(1L)
                .build();
    }
}
