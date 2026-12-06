package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestUpdateState;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import java.time.Instant;
import java.util.List;

public final class ActivityCatalogFixtures {

    private ActivityCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubActor actor() {
        return GitHubActorBuilder.builder()
                .id(3_000_000_000L)
                .login("login")
                .displayLogin("display_login")
                .gravatarId("gravatar_id")
                .url("url")
                .avatarUrl("avatar_url")
                .build();
    }

    public static GitHubCommitCommentEvent commitCommentEvent() {
        return GitHubCommitCommentEventBuilder.builder()
                .action("action")
                .comment(commitCommentEventComment())
                .build();
    }

    public static GitHubCommitCommentEventComment commitCommentEventComment() {
        return GitHubCommitCommentEventCommentBuilder.builder()
                .htmlUrl("html_url")
                .url("url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .body("body")
                .path("path")
                .position(1)
                .line(1)
                .commitId("commit_id")
                .user(CommonCatalogFixtures.simpleUser())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .reactions(CommonCatalogFixtures.reactionRollup())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .build();
    }

    public static GitHubCreateEvent createEvent() {
        return GitHubCreateEventBuilder.builder()
                .ref("ref")
                .refType("ref_type")
                .fullRef("full_ref")
                .masterBranch("master_branch")
                .description("description")
                .pusherType("pusher_type")
                .build();
    }

    public static GitHubDeleteEvent deleteEvent() {
        return GitHubDeleteEventBuilder.builder()
                .ref("ref")
                .refType("ref_type")
                .fullRef("full_ref")
                .pusherType("pusher_type")
                .build();
    }

    public static GitHubDiscussion discussion() {
        return GitHubDiscussionBuilder.builder()
                .activeLockReason("active_lock_reason")
                .answerChosenAt(Instant.parse("2026-01-01T00:00:00Z"))
                .answerChosenBy(discussionUser())
                .answerHtmlUrl("answer_html_url")
                .authorAssociation(GitHubDiscussionAuthorAssociation.COLLABORATOR)
                .body("body")
                .category(discussionCategory())
                .comments(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .locked(true)
                .nodeId("node_id")
                .number(1)
                .reactions(discussionReactions())
                .repositoryUrl("repository_url")
                .state(GitHubDiscussionState.OPEN)
                .stateReason(GitHubDiscussionStateReason.RESOLVED)
                .timelineUrl("timeline_url")
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(discussionUser())
                .labels(List.of(CommonCatalogFixtures.label()))
                .build();
    }

    public static GitHubDiscussionCategory discussionCategory() {
        return GitHubDiscussionCategoryBuilder.builder()
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .description("description")
                .emoji("emoji")
                .id(3_000_000_000L)
                .isAnswerable(true)
                .name("name")
                .nodeId("node_id")
                .repositoryId(3_000_000_000L)
                .slug("slug")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubDiscussionEvent discussionEvent() {
        return GitHubDiscussionEventBuilder.builder()
                .action("action")
                .discussion(discussion())
                .build();
    }

    public static GitHubDiscussionReactions discussionReactions() {
        return GitHubDiscussionReactionsBuilder.builder()
                .plusOne(1)
                .minusOne(1)
                .confused(1)
                .eyes(1)
                .heart(1)
                .hooray(1)
                .laugh(1)
                .rocket(1)
                .totalCount(1)
                .url("url")
                .build();
    }

    public static GitHubDiscussionUser discussionUser() {
        return GitHubDiscussionUserBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubDiscussionUserType.BOT)
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubEvent event() {
        return GitHubEventBuilder.builder()
                .id("id")
                .type("CreateEvent")
                .actor(actor())
                .repo(eventRepo())
                .org(actor())
                .payload(createEvent())
                .isPublic(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubEventRepo eventRepo() {
        return GitHubEventRepoBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .url("url")
                .build();
    }

    public static GitHubFeed feed() {
        return GitHubFeedBuilder.builder()
                .timelineUrl("https://github.com/timeline")
                .userUrl("https://github.com/{user}")
                .currentUserPublicUrl("https://github.com/octocat")
                .currentUserUrl("https://github.com/octocat.private?token=abc123")
                .currentUserActorUrl("https://github.com/octocat.private.actor?token=abc123")
                .currentUserOrganizationUrl("https://github.com/octocat-org")
                .currentUserOrganizationUrls(List.of("current_user_organization_url"))
                .securityAdvisoriesUrl("https://github.com/security-advisories")
                .repositoryDiscussionsUrl("https://github.com/{user}/{repo}/discussions")
                .repositoryDiscussionsCategoryUrl("https://github.com/{user}/{repo}/discussions/categories/{category}")
                .links(feedLinks())
                .build();
    }

    public static GitHubFeedLinks feedLinks() {
        return GitHubFeedLinksBuilder.builder()
                .timeline(linkWithType())
                .user(linkWithType())
                .securityAdvisories(linkWithType())
                .currentUser(linkWithType())
                .currentUserPublic(linkWithType())
                .currentUserActor(linkWithType())
                .currentUserOrganization(linkWithType())
                .currentUserOrganizations(List.of(linkWithType()))
                .repositoryDiscussions(linkWithType())
                .repositoryDiscussionsCategory(linkWithType())
                .build();
    }

    public static GitHubForkEvent forkEvent() {
        return GitHubForkEventBuilder.builder()
                .action("action")
                .forkee(forkEventForkee())
                .build();
    }

    public static GitHubForkEventForkee forkEventForkee() {
        return GitHubForkEventForkeeBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .fullName("full_name")
                .isPrivate(true)
                .owner(CommonCatalogFixtures.simpleUser())
                .htmlUrl("html_url")
                .description("description")
                .fork(true)
                .url("url")
                .forksUrl("forks_url")
                .keysUrl("keys_url")
                .collaboratorsUrl("collaborators_url")
                .teamsUrl("teams_url")
                .hooksUrl("hooks_url")
                .issueEventsUrl("issue_events_url")
                .eventsUrl("events_url")
                .assigneesUrl("assignees_url")
                .branchesUrl("branches_url")
                .tagsUrl("tags_url")
                .blobsUrl("blobs_url")
                .gitTagsUrl("git_tags_url")
                .gitRefsUrl("git_refs_url")
                .treesUrl("trees_url")
                .statusesUrl("statuses_url")
                .languagesUrl("languages_url")
                .stargazersUrl("stargazers_url")
                .contributorsUrl("contributors_url")
                .subscribersUrl("subscribers_url")
                .subscriptionUrl("subscription_url")
                .commitsUrl("commits_url")
                .gitCommitsUrl("git_commits_url")
                .commentsUrl("comments_url")
                .issueCommentUrl("issue_comment_url")
                .contentsUrl("contents_url")
                .compareUrl("compare_url")
                .mergesUrl("merges_url")
                .archiveUrl("archive_url")
                .downloadsUrl("downloads_url")
                .issuesUrl("issues_url")
                .pullsUrl("pulls_url")
                .milestonesUrl("milestones_url")
                .notificationsUrl("notifications_url")
                .labelsUrl("labels_url")
                .releasesUrl("releases_url")
                .deploymentsUrl("deployments_url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .gitUrl("git_url")
                .sshUrl("ssh_url")
                .cloneUrl("clone_url")
                .svnUrl("svn_url")
                .homepage("homepage")
                .size(3_000_000_000L)
                .stargazersCount(1)
                .watchersCount(1)
                .language("language")
                .hasIssues(true)
                .hasProjects(true)
                .hasDownloads(true)
                .hasWiki(true)
                .hasPages(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubForkEventForkeePullRequestCreationPolicy.ALL)
                .forksCount(1)
                .mirrorUrl("mirror_url")
                .archived(true)
                .disabled(true)
                .openIssuesCount(1)
                .license(CommonCatalogFixtures.licenseSimple())
                .allowForking(true)
                .isTemplate(true)
                .webCommitSignoffRequired(true)
                .topics(List.of("topic"))
                .visibility("visibility")
                .forks(1)
                .openIssues(1)
                .watchers(1)
                .defaultBranch("default_branch")
                .isPublic(true)
                .build();
    }

    public static GitHubGetStargazerCountForRepoResponse getStargazerCountForRepoResponse() {
        return GitHubGetStargazerCountForRepoResponseBuilder.builder().count(1).build();
    }

    public static GitHubGollumEvent gollumEvent() {
        return GitHubGollumEventBuilder.builder()
                .pages(List.of(gollumEventPage()))
                .build();
    }

    public static GitHubGollumEventPage gollumEventPage() {
        return GitHubGollumEventPageBuilder.builder()
                .pageName("page_name")
                .title("title")
                .summary("summary")
                .action("action")
                .sha("sha")
                .htmlUrl("html_url")
                .build();
    }

    public static GitHubIssueCommentEvent issueCommentEvent() {
        return GitHubIssueCommentEventBuilder.builder()
                .action("action")
                .issue(CommonCatalogFixtures.issue())
                .comment(CommonCatalogFixtures.issueComment())
                .build();
    }

    public static GitHubIssuesEvent issuesEvent() {
        return GitHubIssuesEventBuilder.builder()
                .action("action")
                .issue(CommonCatalogFixtures.issue())
                .assignee(CommonCatalogFixtures.simpleUser())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .label(CommonCatalogFixtures.label())
                .labels(List.of(CommonCatalogFixtures.label()))
                .build();
    }

    public static GitHubLinkWithType linkWithType() {
        return GitHubLinkWithTypeBuilder.builder().href("href").type("type").build();
    }

    public static GitHubListNotificationsForAuthenticatedUserFilter listNotificationsForAuthenticatedUserFilter() {
        return GitHubListNotificationsForAuthenticatedUserFilterBuilder.builder()
                .all(true)
                .isDone(true)
                .participating(true)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .before(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListRepoNotificationsForAuthenticatedUserFilter
            listRepoNotificationsForAuthenticatedUserFilter() {
        return GitHubListRepoNotificationsForAuthenticatedUserFilterBuilder.builder()
                .all(true)
                .isDone(true)
                .participating(true)
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .before(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubListReposStarredByAuthenticatedUserFilter listReposStarredByAuthenticatedUserFilter() {
        return GitHubListReposStarredByAuthenticatedUserFilterBuilder.builder()
                .sort(GitHubSortStarred.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubListReposStarredByUserFilter listReposStarredByUserFilter() {
        return GitHubListReposStarredByUserFilterBuilder.builder()
                .sort(GitHubSortStarred.CREATED)
                .direction(GitHubDirection.ASC)
                .build();
    }

    public static GitHubMarkNotificationsAsReadPayload markNotificationsAsReadPayload() {
        return GitHubMarkNotificationsAsReadPayloadBuilder.builder()
                .lastReadAt(Instant.parse("2026-01-01T00:00:00Z"))
                .read(true)
                .build();
    }

    public static GitHubMarkNotificationsAsReadResponse markNotificationsAsReadResponse() {
        return GitHubMarkNotificationsAsReadResponseBuilder.builder()
                .message("message")
                .build();
    }

    public static GitHubMarkRepoNotificationsAsReadPayload markRepoNotificationsAsReadPayload() {
        return GitHubMarkRepoNotificationsAsReadPayloadBuilder.builder()
                .lastReadAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubMarkRepoNotificationsAsReadResponse markRepoNotificationsAsReadResponse() {
        return GitHubMarkRepoNotificationsAsReadResponseBuilder.builder()
                .message("message")
                .url("url")
                .build();
    }

    public static GitHubMemberEvent memberEvent() {
        return GitHubMemberEventBuilder.builder()
                .action("action")
                .member(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubPublicEvent publicEvent() {
        return GitHubPublicEventBuilder.builder().build();
    }

    public static GitHubPullRequestEvent pullRequestEvent() {
        return GitHubPullRequestEventBuilder.builder()
                .action("action")
                .number(1)
                .pullRequest(pullRequestEventPullRequest())
                .assignee(CommonCatalogFixtures.simpleUser())
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .label(CommonCatalogFixtures.label())
                .labels(List.of(CommonCatalogFixtures.label()))
                .build();
    }

    public static GitHubPullRequestEventPullRequest pullRequestEventPullRequest() {
        return GitHubPullRequestEventPullRequestBuilder.builder()
                .id(3_000_000_000L)
                .number(1)
                .url("https://api.github.com/repos/octocat/Hello-World/pulls/1347")
                .head(pullRequestEventPullRequestRef())
                .base(pullRequestEventPullRequestRef())
                .nodeId("MDExOlB1bGxSZXF1ZXN0MQ==")
                .htmlUrl("https://github.com/octocat/Hello-World/pull/1347")
                .diffUrl("https://github.com/octocat/Hello-World/pull/1347.diff")
                .patchUrl("https://github.com/octocat/Hello-World/pull/1347.patch")
                .issueUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347")
                .commitsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/commits")
                .reviewCommentsUrl("https://api.github.com/repos/octocat/Hello-World/pulls/1347/comments")
                .reviewCommentUrl("https://api.github.com/repos/octocat/Hello-World/pulls/comments{/number}")
                .commentsUrl("https://api.github.com/repos/octocat/Hello-World/issues/1347/comments")
                .statusesUrl(
                        "https://api.github.com/repos/octocat/Hello-World/statuses/6dcb09b5b57875f334f61aebed695e2e4193db5e")
                .state(GitHubPullRequestUpdateState.OPEN)
                .locked(true)
                .title("Amazing new feature")
                .user(CommonCatalogFixtures.simpleUser())
                .body("Please pull these awesome changes")
                .labels(List.of(CommonCatalogFixtures.pullRequestLabel()))
                .milestone(CommonCatalogFixtures.milestone())
                .activeLockReason("too heated")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .requestedReviewers(List.of(CommonCatalogFixtures.simpleUser()))
                .requestedTeams(List.of(CommonCatalogFixtures.teamSimple()))
                .links(CommonCatalogFixtures.pullRequestSimpleLinks())
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .autoMerge(CommonCatalogFixtures.autoMerge())
                .stack(CommonCatalogFixtures.pullRequestStack())
                .draft(true)
                .merged(true)
                .mergeable(true)
                .rebaseable(true)
                .mergeableState("clean")
                .mergedBy(CommonCatalogFixtures.simpleUser())
                .comments(1)
                .reviewComments(1)
                .maintainerCanModify(true)
                .commits(1)
                .additions(1)
                .deletions(1)
                .changedFiles(1)
                .build();
    }

    public static GitHubPullRequestEventPullRequestRef pullRequestEventPullRequestRef() {
        return GitHubPullRequestEventPullRequestRefBuilder.builder()
                .ref("ref")
                .sha("sha")
                .repo(pullRequestEventPullRequestRepo())
                .label("label")
                .user(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubPullRequestEventPullRequestRepo pullRequestEventPullRequestRepo() {
        return GitHubPullRequestEventPullRequestRepoBuilder.builder()
                .id(3_000_000_000L)
                .url("https://api.github.com/repos/octocat/Hello-World")
                .name("Team Environment")
                .nodeId("MDEwOlJlcG9zaXRvcnkxMjk2MjY5")
                .fullName("octocat/Hello-World")
                .license(CommonCatalogFixtures.licenseSimple())
                .forks(1)
                .permissions(CommonCatalogFixtures.repositoryPermissions())
                .owner(CommonCatalogFixtures.simpleUser())
                .isPrivate(true)
                .htmlUrl("https://github.com/octocat/Hello-World")
                .description("This your first repo!")
                .fork(true)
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
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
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
                .allowUpdateBranch(true)
                .squashMergeCommitTitle(GitHubSquashMergeCommitTitle.PR_TITLE)
                .squashMergeCommitMessage(GitHubSquashMergeCommitMessage.PR_BODY)
                .mergeCommitTitle(GitHubMergeCommitTitle.PR_TITLE)
                .mergeCommitMessage(GitHubMergeCommitMessage.PR_BODY)
                .allowMergeCommit(true)
                .allowForking(true)
                .webCommitSignoffRequired(true)
                .openIssues(1)
                .watchers(1)
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .anonymousAccessEnabled(true)
                .codeSearchIndexStatus(CommonCatalogFixtures.codeSearchIndexStatus())
                .build();
    }

    public static GitHubPullRequestReviewCommentEvent pullRequestReviewCommentEvent() {
        return GitHubPullRequestReviewCommentEventBuilder.builder()
                .action("action")
                .pullRequest(pullRequestEventPullRequest())
                .comment(pullRequestReviewCommentEventComment())
                .build();
    }

    public static GitHubPullRequestReviewCommentEventComment pullRequestReviewCommentEventComment() {
        return GitHubPullRequestReviewCommentEventCommentBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .pullRequestReviewId(3_000_000_000L)
                .diffHunk("diff_hunk")
                .path("path")
                .position(1)
                .originalPosition(1)
                .subjectType("subject_type")
                .commitId("commit_id")
                .user(pullRequestReviewCommentEventCommentUser())
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .htmlUrl("html_url")
                .pullRequestUrl("pull_request_url")
                .links(pullRequestReviewCommentEventCommentLinks())
                .originalCommitId("original_commit_id")
                .reactions(pullRequestReviewCommentEventCommentReactions())
                .inReplyToId(3_000_000_000L)
                .authorAssociation("author_association")
                .startLine(1)
                .originalStartLine(1)
                .startSide("start_side")
                .line(1)
                .originalLine(1)
                .side("side")
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinks pullRequestReviewCommentEventCommentLinks() {
        return GitHubPullRequestReviewCommentEventCommentLinksBuilder.builder()
                .html(pullRequestReviewCommentEventCommentLinksHtml())
                .pullRequest(pullRequestReviewCommentEventCommentLinksPullRequest())
                .self(pullRequestReviewCommentEventCommentLinksSelf())
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksHtml pullRequestReviewCommentEventCommentLinksHtml() {
        return GitHubPullRequestReviewCommentEventCommentLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksPullRequest
            pullRequestReviewCommentEventCommentLinksPullRequest() {
        return GitHubPullRequestReviewCommentEventCommentLinksPullRequestBuilder.builder()
                .href("href")
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentLinksSelf pullRequestReviewCommentEventCommentLinksSelf() {
        return GitHubPullRequestReviewCommentEventCommentLinksSelfBuilder.builder()
                .href("href")
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentReactions pullRequestReviewCommentEventCommentReactions() {
        return GitHubPullRequestReviewCommentEventCommentReactionsBuilder.builder()
                .plusOne(1)
                .minusOne(1)
                .confused(1)
                .eyes(1)
                .heart(1)
                .hooray(1)
                .laugh(1)
                .rocket(1)
                .totalCount(1)
                .url("url")
                .build();
    }

    public static GitHubPullRequestReviewCommentEventCommentUser pullRequestReviewCommentEventCommentUser() {
        return GitHubPullRequestReviewCommentEventCommentUserBuilder.builder()
                .avatarUrl("avatar_url")
                .deleted(true)
                .email("email")
                .eventsUrl("events_url")
                .followersUrl("followers_url")
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .gravatarId("gravatar_id")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .login("login")
                .name("name")
                .nodeId("node_id")
                .organizationsUrl("organizations_url")
                .receivedEventsUrl("received_events_url")
                .reposUrl("repos_url")
                .siteAdmin(true)
                .starredUrl("starred_url")
                .subscriptionsUrl("subscriptions_url")
                .type(GitHubPullRequestReviewCommentEventCommentUserType.BOT)
                .url("url")
                .userViewType("user_view_type")
                .build();
    }

    public static GitHubPullRequestReviewEvent pullRequestReviewEvent() {
        return GitHubPullRequestReviewEventBuilder.builder()
                .action("action")
                .review(pullRequestReviewEventReview())
                .pullRequest(pullRequestEventPullRequest())
                .build();
    }

    public static GitHubPullRequestReviewEventReview pullRequestReviewEventReview() {
        return GitHubPullRequestReviewEventReviewBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .user(CommonCatalogFixtures.simpleUser())
                .body("body")
                .commitId("commit_id")
                .submittedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .state("state")
                .htmlUrl("html_url")
                .pullRequestUrl("pull_request_url")
                .links(pullRequestReviewEventReviewLinks())
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .build();
    }

    public static GitHubPullRequestReviewEventReviewLinks pullRequestReviewEventReviewLinks() {
        return GitHubPullRequestReviewEventReviewLinksBuilder.builder()
                .html(pullRequestReviewEventReviewLinksHtml())
                .pullRequest(pullRequestReviewEventReviewLinksPullRequest())
                .build();
    }

    public static GitHubPullRequestReviewEventReviewLinksHtml pullRequestReviewEventReviewLinksHtml() {
        return GitHubPullRequestReviewEventReviewLinksHtmlBuilder.builder()
                .href("href")
                .build();
    }

    public static GitHubPullRequestReviewEventReviewLinksPullRequest pullRequestReviewEventReviewLinksPullRequest() {
        return GitHubPullRequestReviewEventReviewLinksPullRequestBuilder.builder()
                .href("href")
                .build();
    }

    public static GitHubPushEvent pushEvent() {
        return GitHubPushEventBuilder.builder()
                .repositoryId(3_000_000_000L)
                .pushId(3_000_000_000L)
                .ref("ref")
                .head("head")
                .before("before")
                .size(3_000_000_000L)
                .distinctSize(3_000_000_000L)
                .commits(List.of(pushEventCommit()))
                .build();
    }

    public static GitHubPushEventCommit pushEventCommit() {
        return GitHubPushEventCommitBuilder.builder()
                .sha("sha")
                .message("message")
                .author(pushEventCommitAuthor())
                .url("url")
                .distinct(true)
                .build();
    }

    public static GitHubPushEventCommitAuthor pushEventCommitAuthor() {
        return GitHubPushEventCommitAuthorBuilder.builder()
                .name("name")
                .email("email")
                .build();
    }

    public static GitHubReleaseEvent releaseEvent() {
        return GitHubReleaseEventBuilder.builder()
                .action("action")
                .release(releaseEventRelease())
                .build();
    }

    public static GitHubReleaseEventRelease releaseEventRelease() {
        return GitHubReleaseEventReleaseBuilder.builder()
                .url("url")
                .htmlUrl("html_url")
                .assetsUrl("assets_url")
                .uploadUrl("upload_url")
                .tarballUrl("tarball_url")
                .zipballUrl("zipball_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .tagName("v1.0.0")
                .targetCommitish("master")
                .name("name")
                .body("body")
                .draft(true)
                .prerelease(true)
                .immutable(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .publishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .author(CommonCatalogFixtures.simpleUser())
                .assets(List.of(CommonCatalogFixtures.releaseAsset()))
                .bodyHtml("body_html")
                .bodyText("body_text")
                .mentionsCount(1)
                .discussionUrl("discussion_url")
                .reactions(CommonCatalogFixtures.reactionRollup())
                .isShortDescriptionHtmlTruncated(true)
                .shortDescriptionHtml("short_description_html")
                .build();
    }

    public static GitHubRepositorySubscription repositorySubscription() {
        return GitHubRepositorySubscriptionBuilder.builder()
                .subscribed(true)
                .ignored(true)
                .reason("reason")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://api.github.com/repos/octocat/example/subscription")
                .repositoryUrl("https://api.github.com/repos/octocat/example")
                .build();
    }

    public static GitHubSetRepoSubscriptionPayload setRepoSubscriptionPayload() {
        return GitHubSetRepoSubscriptionPayloadBuilder.builder()
                .subscribed(true)
                .ignored(true)
                .build();
    }

    public static GitHubSetThreadSubscriptionPayload setThreadSubscriptionPayload() {
        return GitHubSetThreadSubscriptionPayloadBuilder.builder().ignored(true).build();
    }

    public static GitHubStargazer stargazer() {
        return GitHubStargazerBuilder.builder()
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubStargazerHistory stargazerHistory() {
        return GitHubStargazerHistoryBuilder.builder()
                .days(List.of(1))
                .total(1)
                .week(3_000_000_000L)
                .build();
    }

    public static GitHubStarredRepository starredRepository() {
        return GitHubStarredRepositoryBuilder.builder()
                .starredAt(Instant.parse("2026-01-01T00:00:00Z"))
                .repo(CommonCatalogFixtures.repository())
                .build();
    }

    public static GitHubThread thread() {
        return GitHubThreadBuilder.builder()
                .id("id")
                .repository(CommonCatalogFixtures.minimalRepository())
                .subject(threadSubject())
                .reason("reason")
                .unread(true)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastReadAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("url")
                .subscriptionUrl("https://api.github.com/notifications/threads/2/subscription")
                .build();
    }

    public static GitHubThreadSubject threadSubject() {
        return GitHubThreadSubjectBuilder.builder()
                .title("title")
                .url("url")
                .latestCommentUrl("latest_comment_url")
                .type("type")
                .build();
    }

    public static GitHubThreadSubscription threadSubscription() {
        return GitHubThreadSubscriptionBuilder.builder()
                .subscribed(true)
                .ignored(true)
                .reason("reason")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .url("https://api.github.com/notifications/threads/1/subscription")
                .threadUrl("https://api.github.com/notifications/threads/1")
                .repositoryUrl("https://api.github.com/repos/1")
                .build();
    }

    public static GitHubWatchEvent watchEvent() {
        return GitHubWatchEventBuilder.builder().action("action").build();
    }
}
