package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamOwnershipType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

public final class TeamsCatalogFixtures {

    private TeamsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup createOrUpdateIdpGroupConnectionsInOrgGroup() {
        return GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroupBuilder.builder()
                .groupId("group_id")
                .groupName("group_name")
                .groupDescription("group_description")
                .build();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload createOrUpdateIdpGroupConnectionsInOrgPayload() {
        return GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayloadBuilder.builder()
                .groups(List.of(createOrUpdateIdpGroupConnectionsInOrgGroup()))
                .build();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup createOrUpdateIdpGroupConnectionsLegacyGroup() {
        return GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroupBuilder.builder()
                .groupId("group_id")
                .groupName("group_name")
                .groupDescription("group_description")
                .id("\"caceab43fc9ffa20081c\"")
                .name("\"external-team-6c13e7288ef7\"")
                .description("\"moar cheese pleese\"")
                .build();
    }

    public static GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload
            createOrUpdateIdpGroupConnectionsLegacyPayload() {
        return GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayloadBuilder.builder()
                .groups(List.of(createOrUpdateIdpGroupConnectionsLegacyGroup()))
                .syncedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCreateTeamPayload createTeamPayload() {
        return GitHubCreateTeamPayloadBuilder.builder()
                .name("name")
                .description("description")
                .maintainers(List.of("maintainer"))
                .repoNames(List.of("repo_name"))
                .privacy(GitHubTeamPrivacy.SECRET)
                .notificationSetting(GitHubTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .parentTeamId(3_000_000_000L)
                .parentTeamSlug("parent_team_slug")
                .ldapDn("ldap_dn")
                .build();
    }

    public static GitHubExternalGroup externalGroup() {
        return GitHubExternalGroupBuilder.builder()
                .groupId(3_000_000_000L)
                .groupName("group-azuread-test")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .teams(List.of(externalGroupTeam()))
                .members(List.of(externalGroupMember()))
                .build();
    }

    public static GitHubExternalGroupMember externalGroupMember() {
        return GitHubExternalGroupMemberBuilder.builder()
                .memberId(3_000_000_000L)
                .memberLogin("mona-lisa_eocsaxrs")
                .memberName("Mona Lisa")
                .memberEmail("mona_lisa@github.com")
                .build();
    }

    public static GitHubExternalGroupTeam externalGroupTeam() {
        return GitHubExternalGroupTeamBuilder.builder()
                .teamId(3_000_000_000L)
                .teamName("team-test")
                .build();
    }

    public static GitHubExternalGroups externalGroups() {
        return GitHubExternalGroupsBuilder.builder()
                .groups(List.of(externalGroupsGroup()))
                .build();
    }

    public static GitHubExternalGroupsGroup externalGroupsGroup() {
        return GitHubExternalGroupsGroupBuilder.builder()
                .groupId(3_000_000_000L)
                .groupName("group-azuread-test")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubGroupMapping groupMapping() {
        return GitHubGroupMappingBuilder.builder()
                .groups(List.of(groupMappingGroup()))
                .build();
    }

    public static GitHubGroupMappingGroup groupMappingGroup() {
        return GitHubGroupMappingGroupBuilder.builder()
                .groupId("111a1a11-aaa1-1aaa-11a1-a1a1a1a1a1aa")
                .groupName("saml-azuread-test")
                .groupDescription("A group of Developers working on AzureAD SAML SSO")
                .status("unsynced")
                .syncedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubLinkExternalIdpGroupToTeamForOrgPayload linkExternalIdpGroupToTeamForOrgPayload() {
        return GitHubLinkExternalIdpGroupToTeamForOrgPayloadBuilder.builder()
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitHubListExternalIdpGroupsForOrgFilter listExternalIdpGroupsForOrgFilter() {
        return GitHubListExternalIdpGroupsForOrgFilterBuilder.builder()
                .displayName("display_name")
                .build();
    }

    public static GitHubListIdpGroupsForOrgFilter listIdpGroupsForOrgFilter() {
        return GitHubListIdpGroupsForOrgFilterBuilder.builder().q("q").build();
    }

    public static GitHubListTeamMembersFilter listTeamMembersFilter() {
        return GitHubListTeamMembersFilterBuilder.builder()
                .role(GitHubTeamMembersListRole.MEMBER)
                .build();
    }

    public static GitHubListTeamsFilter listTeamsFilter() {
        return GitHubListTeamsFilterBuilder.builder()
                .teamType(GitHubTeamListType.ALL)
                .build();
    }

    public static GitHubTeamFull teamFull() {
        return GitHubTeamFullBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDQ6VGVhbTE=")
                .url("https://api.github.com/organizations/1/team/1")
                .htmlUrl("https://github.com/orgs/rails/teams/core")
                .name("Developers")
                .slug("justice-league")
                .description("A great team.")
                .privacy(GitHubTeamPrivacy.SECRET)
                .notificationSetting(GitHubTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .permission("push")
                .membersUrl("https://api.github.com/organizations/1/team/1/members{/member}")
                .repositoriesUrl("https://api.github.com/organizations/1/team/1/repos")
                .parent(CommonCatalogFixtures.teamSimple())
                .membersCount(1)
                .reposCount(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .organization(teamOrganization())
                .ldapDn("cn=Enterprise Ops,ou=teams,dc=github,dc=com")
                .type(GitHubTeamOwnershipType.ENTERPRISE)
                .organizationId(3_000_000_000L)
                .enterpriseId(3_000_000_000L)
                .build();
    }

    public static GitHubTeamMember teamMember() {
        return GitHubTeamMemberBuilder.builder()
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
                .role(GitHubTeamRole.MEMBER)
                .inherited(true)
                .build();
    }

    public static GitHubTeamMembership teamMembership() {
        return GitHubTeamMembershipBuilder.builder()
                .url("url")
                .role(GitHubTeamRole.MEMBER)
                .state(GitHubTeamMembershipState.ACTIVE)
                .build();
    }

    public static GitHubTeamOrganization teamOrganization() {
        return GitHubTeamOrganizationBuilder.builder()
                .login("github")
                .id(3_000_000_000L)
                .nodeId("MDEyOk9yZ2FuaXphdGlvbjE=")
                .url("https://api.github.com/orgs/github")
                .reposUrl("https://api.github.com/orgs/github/repos")
                .eventsUrl("https://api.github.com/orgs/github/events")
                .hooksUrl("https://api.github.com/orgs/github/hooks")
                .issuesUrl("https://api.github.com/orgs/github/issues")
                .membersUrl("https://api.github.com/orgs/github/members{/member}")
                .publicMembersUrl("https://api.github.com/orgs/github/public_members{/member}")
                .avatarUrl("https://github.com/images/error/octocat_happy.gif")
                .description("A great organization")
                .name("github")
                .company("GitHub")
                .blog("https://github.com/blog")
                .location("San Francisco")
                .email("octocat@github.com")
                .twitterUsername("github")
                .isVerified(true)
                .hasOrganizationProjects(true)
                .hasRepositoryProjects(true)
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .htmlUrl("https://github.com/octocat")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .type("Organization")
                .totalPrivateRepos(1)
                .ownedPrivateRepos(1)
                .privateGists(1)
                .diskUsage(1)
                .collaborators(1)
                .billingEmail("org@example.com")
                .plan(CommonCatalogFixtures.teamOrganizationPlan())
                .defaultRepositoryPermission("default_repository_permission")
                .membersCanCreateRepositories(true)
                .twoFactorRequirementEnabled(true)
                .membersAllowedRepositoryCreationType("all")
                .membersCanCreatePublicRepositories(true)
                .membersCanCreatePrivateRepositories(true)
                .membersCanCreateInternalRepositories(true)
                .membersCanCreatePages(true)
                .membersCanCreatePublicPages(true)
                .membersCanCreatePrivatePages(true)
                .membersCanForkPrivateRepositories(true)
                .webCommitSignoffRequired(true)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubTeamRepository teamRepository() {
        return GitHubTeamRepositoryBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .name("Team Environment")
                .fullName("octocat/Hello-World")
                .license(CommonCatalogFixtures.licenseSimple())
                .forks(1)
                .permissions(teamRepositoryPermissions())
                .roleName("admin")
                .owner(CommonCatalogFixtures.simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .archiveUrl("http://api.github.com/repos/octocat/Hello-World/{archive_format}{/ref}")
                .assigneesUrl("http://api.github.com/repos/octocat/Hello-World/assignees{/user}")
                .blobsUrl("http://api.github.com/repos/octocat/Hello-World/git/blobs{/sha}")
                .branchesUrl("http://api.github.com/repos/octocat/Hello-World/branches{/branch}")
                .collaboratorsUrl("http://api.github.com/repos/octocat/Hello-World/collaborators{/collaborator}")
                .commentsUrl("http://api.github.com/repos/octocat/Hello-World/comments{/number}")
                .commitsUrl("http://api.github.com/repos/octocat/Hello-World/commits{/sha}")
                .compareUrl("http://api.github.com/repos/octocat/Hello-World/compare/{base}...{head}")
                .contentsUrl("http://api.github.com/repos/octocat/Hello-World/contents/{+path}")
                .contributorsUrl("http://api.github.com/repos/octocat/Hello-World/contributors")
                .deploymentsUrl("http://api.github.com/repos/octocat/Hello-World/deployments")
                .downloadsUrl("http://api.github.com/repos/octocat/Hello-World/downloads")
                .eventsUrl("http://api.github.com/repos/octocat/Hello-World/events")
                .forksUrl("http://api.github.com/repos/octocat/Hello-World/forks")
                .gitCommitsUrl("http://api.github.com/repos/octocat/Hello-World/git/commits{/sha}")
                .gitRefsUrl("http://api.github.com/repos/octocat/Hello-World/git/refs{/sha}")
                .gitTagsUrl("http://api.github.com/repos/octocat/Hello-World/git/tags{/sha}")
                .gitUrl("git:github.com/octocat/Hello-World.git")
                .issueCommentUrl("http://api.github.com/repos/octocat/Hello-World/issues/comments{/number}")
                .issueEventsUrl("http://api.github.com/repos/octocat/Hello-World/issues/events{/number}")
                .issuesUrl("http://api.github.com/repos/octocat/Hello-World/issues{/number}")
                .keysUrl("http://api.github.com/repos/octocat/Hello-World/keys{/key_id}")
                .labelsUrl("http://api.github.com/repos/octocat/Hello-World/labels{/name}")
                .languagesUrl("http://api.github.com/repos/octocat/Hello-World/languages")
                .mergesUrl("http://api.github.com/repos/octocat/Hello-World/merges")
                .milestonesUrl("http://api.github.com/repos/octocat/Hello-World/milestones{/number}")
                .notificationsUrl(
                        "http://api.github.com/repos/octocat/Hello-World/notifications{?since,all,participating}")
                .pullsUrl("http://api.github.com/repos/octocat/Hello-World/pulls{/number}")
                .releasesUrl("http://api.github.com/repos/octocat/Hello-World/releases{/id}")
                .sshUrl("git@github.com:octocat/Hello-World.git")
                .stargazersUrl("http://api.github.com/repos/octocat/Hello-World/stargazers")
                .statusesUrl("http://api.github.com/repos/octocat/Hello-World/statuses/{sha}")
                .subscribersUrl("http://api.github.com/repos/octocat/Hello-World/subscribers")
                .subscriptionUrl("http://api.github.com/repos/octocat/Hello-World/subscription")
                .tagsUrl("http://api.github.com/repos/octocat/Hello-World/tags")
                .teamsUrl("http://api.github.com/repos/octocat/Hello-World/teams")
                .treesUrl("http://api.github.com/repos/octocat/Hello-World/git/trees{/sha}")
                .cloneUrl("https://github.com/octocat/Hello-World.git")
                .mirrorUrl("git:git.example.com/octocat/Hello-World")
                .hooksUrl("http://api.github.com/repos/octocat/Hello-World/hooks")
                .svnUrl("https://svn.github.com/octocat/Hello-World")
                .homepage("https://github.com")
                .language("language")
                .forksCount(1)
                .stargazersCount(1)
                .watchersCount(1)
                .size(3_000_000_000L)
                .defaultBranch("master")
                .openIssuesCount(1)
                .isTemplate(true)
                .topics(List.of("topic"))
                .hasIssues(true)
                .hasProjects(true)
                .hasWiki(true)
                .hasPages(true)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowRebaseMerge(true)
                .tempCloneToken("temp_clone_token")
                .allowSquashMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .subscribersCount(1)
                .networkCount(1)
                .openIssues(1)
                .watchers(1)
                .masterBranch("master_branch")
                .build();
    }

    public static GitHubTeamRepositoryPermissions teamRepositoryPermissions() {
        return GitHubTeamRepositoryPermissionsBuilder.builder()
                .admin(true)
                .pull(true)
                .triage(true)
                .push(true)
                .maintain(true)
                .build();
    }

    public static GitHubUpdateTeamLegacyPayload updateTeamLegacyPayload() {
        return GitHubUpdateTeamLegacyPayloadBuilder.builder()
                .name("name")
                .description("description")
                .privacy(GitHubTeamPrivacy.SECRET)
                .notificationSetting(GitHubTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .permission(GitHubTeamLegacyPermission.PULL)
                .parentTeamId(OptionalNull.of(3_000_000_000L))
                .parentTeamSlug(OptionalNull.of("parent_team_slug"))
                .build();
    }

    public static GitHubUpdateTeamPayload updateTeamPayload() {
        return GitHubUpdateTeamPayloadBuilder.builder()
                .name("name")
                .description("description")
                .privacy(GitHubTeamPrivacy.SECRET)
                .notificationSetting(GitHubTeamNotificationSetting.NOTIFICATIONS_ENABLED)
                .permission(GitHubTeamLegacyPermission.PULL)
                .parentTeamId(OptionalNull.of(3_000_000_000L))
                .parentTeamSlug(OptionalNull.of("parent_team_slug"))
                .build();
    }

    public static GitHubUpsertTeamMembershipPayload upsertTeamMembershipPayload() {
        return GitHubUpsertTeamMembershipPayloadBuilder.builder()
                .role(GitHubTeamRole.MEMBER)
                .build();
    }

    public static GitHubUpsertTeamRepositoryPermissionLegacyPayload upsertTeamRepositoryPermissionLegacyPayload() {
        return GitHubUpsertTeamRepositoryPermissionLegacyPayloadBuilder.builder()
                .permission(GitHubUpsertTeamRepositoryPermissionLegacyPermission.PULL)
                .build();
    }

    public static GitHubUpsertTeamRepositoryPermissionPayload upsertTeamRepositoryPermissionPayload() {
        return GitHubUpsertTeamRepositoryPermissionPayloadBuilder.builder()
                .permission("permission")
                .build();
    }
}
