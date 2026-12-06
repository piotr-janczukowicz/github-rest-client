package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;

public final class SearchCatalogFixtures {

    private SearchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitHubCodeSearchResultItem codeSearchResultItem() {
        return GitHubCodeSearchResultItemBuilder.builder()
                .name("name")
                .path("path")
                .sha("sha")
                .url("url")
                .gitUrl("git_url")
                .htmlUrl("html_url")
                .repository(CommonCatalogFixtures.minimalRepository())
                .score(1.5)
                .fileSize(3_000_000_000L)
                .language("language")
                .lastModifiedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lineNumbers(List.of("line_number"))
                .textMatches(List.of(searchTextMatchItem()))
                .build();
    }

    public static GitHubCodeSearchResults codeSearchResults() {
        return GitHubCodeSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(codeSearchResultItem()))
                .build();
    }

    public static GitHubCommitSearchResultItem commitSearchResultItem() {
        return GitHubCommitSearchResultItemBuilder.builder()
                .url("url")
                .sha("sha")
                .htmlUrl("html_url")
                .commentsUrl("comments_url")
                .commit(commitSearchResultItemCommit())
                .author(CommonCatalogFixtures.simpleUser())
                .committer(CommonCatalogFixtures.gitUser())
                .parents(List.of(commitSearchResultItemParent()))
                .repository(CommonCatalogFixtures.minimalRepository())
                .score(1.5)
                .nodeId("node_id")
                .textMatches(List.of(searchTextMatchItem()))
                .build();
    }

    public static GitHubCommitSearchResultItemCommit commitSearchResultItemCommit() {
        return GitHubCommitSearchResultItemCommitBuilder.builder()
                .author(commitSearchResultItemCommitAuthor())
                .committer(CommonCatalogFixtures.gitUser())
                .commentCount(1)
                .message("message")
                .tree(commitSearchResultItemCommitTree())
                .url("url")
                .verification(CommonCatalogFixtures.verification())
                .build();
    }

    public static GitHubCommitSearchResultItemCommitAuthor commitSearchResultItemCommitAuthor() {
        return GitHubCommitSearchResultItemCommitAuthorBuilder.builder()
                .name("name")
                .email("email")
                .date(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitHubCommitSearchResultItemCommitTree commitSearchResultItemCommitTree() {
        return GitHubCommitSearchResultItemCommitTreeBuilder.builder()
                .sha("sha")
                .url("url")
                .build();
    }

    public static GitHubCommitSearchResultItemParent commitSearchResultItemParent() {
        return GitHubCommitSearchResultItemParentBuilder.builder()
                .url("url")
                .htmlUrl("html_url")
                .sha("sha")
                .build();
    }

    public static GitHubCommitSearchResults commitSearchResults() {
        return GitHubCommitSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(commitSearchResultItem()))
                .build();
    }

    public static GitHubIssueSearchResultItem issueSearchResultItem() {
        return GitHubIssueSearchResultItemBuilder.builder()
                .status(issueSearchResultItemStatus())
                .url("url")
                .repositoryUrl("repository_url")
                .labelsUrl("labels_url")
                .commentsUrl("comments_url")
                .eventsUrl("events_url")
                .htmlUrl("html_url")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .number(1)
                .title("title")
                .locked(true)
                .activeLockReason("active_lock_reason")
                .assignees(List.of(CommonCatalogFixtures.simpleUser()))
                .user(CommonCatalogFixtures.simpleUser())
                .labels(List.of(issueSearchResultItemLabel()))
                .subIssuesSummary(CommonCatalogFixtures.subIssuesSummary())
                .parentIssueUrl("parent_issue_url")
                .issueDependenciesSummary(CommonCatalogFixtures.issueDependenciesSummary())
                .issueFieldValues(List.of(CommonCatalogFixtures.issueFieldValue()))
                .state(GitHubIssueState.OPEN)
                .stateReason("state_reason")
                .milestone(CommonCatalogFixtures.milestone())
                .comments(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .textMatches(List.of(searchTextMatchItem()))
                .pullRequest(issueSearchResultItemPullRequest())
                .body("body")
                .score(1.5)
                .authorAssociation(GitHubAuthorAssociation.COLLABORATOR)
                .draft(true)
                .repository(CommonCatalogFixtures.repository())
                .bodyHtml("body_html")
                .bodyText("body_text")
                .timelineUrl("timeline_url")
                .type(CommonCatalogFixtures.issueType())
                .performedViaGithubApp(CommonCatalogFixtures.integration())
                .pinnedComment(CommonCatalogFixtures.issueComment())
                .reactions(CommonCatalogFixtures.reactionRollup())
                .build();
    }

    public static GitHubIssueSearchResultItemLabel issueSearchResultItemLabel() {
        return GitHubIssueSearchResultItemLabelBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .color("color")
                .isDefault(true)
                .description("description")
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedBy(CommonCatalogFixtures.simpleUser())
                .build();
    }

    public static GitHubIssueSearchResultItemPullRequest issueSearchResultItemPullRequest() {
        return GitHubIssueSearchResultItemPullRequestBuilder.builder()
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .diffUrl("diff_url")
                .htmlUrl("html_url")
                .patchUrl("patch_url")
                .url("url")
                .build();
    }

    public static GitHubIssueSearchResultItemStatus issueSearchResultItemStatus() {
        return GitHubIssueSearchResultItemStatusBuilder.builder()
                .id(3_000_000_000L)
                .name("In progress")
                .category("started")
                .build();
    }

    public static GitHubIssueSearchResults issueSearchResults() {
        return GitHubIssueSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(issueSearchResultItem()))
                .searchType(GitHubIssueSearchResultsSearchType.LEXICAL)
                .lexicalFallbackReason(List.of(GitHubIssueSearchResultsLexicalFallbackReason.NO_TEXT_TERMS))
                .build();
    }

    public static GitHubLabelSearchResultItem labelSearchResultItem() {
        return GitHubLabelSearchResultItemBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .url("url")
                .name("name")
                .color("color")
                .isDefault(true)
                .description("description")
                .archivedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .archivedBy(CommonCatalogFixtures.simpleUser())
                .score(1.5)
                .textMatches(List.of(searchTextMatchItem()))
                .build();
    }

    public static GitHubLabelSearchResults labelSearchResults() {
        return GitHubLabelSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(labelSearchResultItem()))
                .build();
    }

    public static GitHubRepoSearchResultItem repoSearchResultItem() {
        return GitHubRepoSearchResultItemBuilder.builder()
                .id(3_000_000_000L)
                .nodeId("node_id")
                .name("name")
                .fullName("full_name")
                .owner(CommonCatalogFixtures.simpleUser())
                .isPrivate(true)
                .htmlUrl("html_url")
                .description("description")
                .fork(true)
                .url("url")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pushedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .homepage("homepage")
                .size(3_000_000_000L)
                .stargazersCount(1)
                .watchersCount(1)
                .language("language")
                .forksCount(1)
                .openIssuesCount(1)
                .masterBranch("master_branch")
                .defaultBranch("default_branch")
                .score(1.5)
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
                .gitUrl("git_url")
                .sshUrl("ssh_url")
                .cloneUrl("clone_url")
                .svnUrl("svn_url")
                .forks(1)
                .openIssues(1)
                .watchers(1)
                .topics(List.of("topic"))
                .mirrorUrl("mirror_url")
                .hasIssues(true)
                .hasProjects(true)
                .hasPages(true)
                .hasWiki(true)
                .hasDownloads(true)
                .hasDiscussions(true)
                .hasPullRequests(true)
                .pullRequestCreationPolicy(GitHubPullRequestCreationPolicy.ALL)
                .archived(true)
                .disabled(true)
                .visibility(GitHubRepositoryVisibility.PUBLIC)
                .license(CommonCatalogFixtures.licenseSimple())
                .permissions(repoSearchResultItemPermissions())
                .textMatches(List.of(searchTextMatchItem()))
                .tempCloneToken("temp_clone_token")
                .allowMergeCommit(true)
                .allowSquashMerge(true)
                .allowRebaseMerge(true)
                .allowAutoMerge(true)
                .deleteBranchOnMerge(true)
                .allowForking(true)
                .isTemplate(true)
                .webCommitSignoffRequired(true)
                .build();
    }

    public static GitHubRepoSearchResultItemPermissions repoSearchResultItemPermissions() {
        return GitHubRepoSearchResultItemPermissionsBuilder.builder()
                .admin(true)
                .maintain(true)
                .push(true)
                .triage(true)
                .pull(true)
                .build();
    }

    public static GitHubRepoSearchResults repoSearchResults() {
        return GitHubRepoSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(repoSearchResultItem()))
                .build();
    }

    public static GitHubSearchCodeFilter searchCodeFilter() {
        return GitHubSearchCodeFilterBuilder.builder()
                .q("q")
                .sort(GitHubCodeSearchSort.INDEXED)
                .order(GitHubSearchOrder.DESC)
                .build();
    }

    public static GitHubSearchCommitsFilter searchCommitsFilter() {
        return GitHubSearchCommitsFilterBuilder.builder()
                .q("q")
                .sort(GitHubCommitSearchSort.AUTHOR_DATE)
                .order(GitHubSearchOrder.DESC)
                .build();
    }

    public static GitHubSearchIssuesFilter searchIssuesFilter() {
        return GitHubSearchIssuesFilterBuilder.builder()
                .q("q")
                .sort(GitHubIssueSearchSort.COMMENTS)
                .order(GitHubSearchOrder.DESC)
                .advancedSearch("advanced_search")
                .searchType(GitHubIssueSearchQueryType.SEMANTIC)
                .build();
    }

    public static GitHubSearchLabelsFilter searchLabelsFilter() {
        return GitHubSearchLabelsFilterBuilder.builder()
                .repositoryId(3_000_000_000L)
                .q("q")
                .sort(GitHubLabelSearchSort.CREATED)
                .order(GitHubSearchOrder.DESC)
                .build();
    }

    public static GitHubSearchReposFilter searchReposFilter() {
        return GitHubSearchReposFilterBuilder.builder()
                .q("q")
                .sort(GitHubRepoSearchSort.STARS)
                .order(GitHubSearchOrder.DESC)
                .build();
    }

    public static GitHubSearchTextMatch searchTextMatch() {
        return GitHubSearchTextMatchBuilder.builder()
                .text("text")
                .indices(List.of(1))
                .build();
    }

    public static GitHubSearchTextMatchItem searchTextMatchItem() {
        return GitHubSearchTextMatchItemBuilder.builder()
                .objectUrl("object_url")
                .objectType("object_type")
                .property("property")
                .fragment("fragment")
                .matches(List.of(searchTextMatch()))
                .build();
    }

    public static GitHubSearchTopicsFilter searchTopicsFilter() {
        return GitHubSearchTopicsFilterBuilder.builder().q("q").build();
    }

    public static GitHubSearchUsersFilter searchUsersFilter() {
        return GitHubSearchUsersFilterBuilder.builder()
                .q("q")
                .sort(GitHubUserSearchSort.FOLLOWERS)
                .order(GitHubSearchOrder.DESC)
                .build();
    }

    public static GitHubTopicRelation topicRelation() {
        return GitHubTopicRelationBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .topicId(3_000_000_000L)
                .relationType("relation_type")
                .build();
    }

    public static GitHubTopicSearchResultItem topicSearchResultItem() {
        return GitHubTopicSearchResultItemBuilder.builder()
                .name("name")
                .displayName("display_name")
                .shortDescription("short_description")
                .description("description")
                .createdBy("created_by")
                .released("released")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .featured(true)
                .curated(true)
                .score(1.5)
                .repositoryCount(1)
                .logoUrl("logo_url")
                .textMatches(List.of(searchTextMatchItem()))
                .related(List.of(topicSearchResultItemRelatedTopic()))
                .aliases(List.of(topicSearchResultItemRelatedTopic()))
                .build();
    }

    public static GitHubTopicSearchResultItemRelatedTopic topicSearchResultItemRelatedTopic() {
        return GitHubTopicSearchResultItemRelatedTopicBuilder.builder()
                .topicRelation(topicRelation())
                .build();
    }

    public static GitHubTopicSearchResults topicSearchResults() {
        return GitHubTopicSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(topicSearchResultItem()))
                .build();
    }

    public static GitHubUserSearchResultItem userSearchResultItem() {
        return GitHubUserSearchResultItemBuilder.builder()
                .login("login")
                .id(3_000_000_000L)
                .nodeId("node_id")
                .avatarUrl("avatar_url")
                .gravatarId("gravatar_id")
                .url("url")
                .htmlUrl("html_url")
                .followersUrl("followers_url")
                .subscriptionsUrl("subscriptions_url")
                .organizationsUrl("organizations_url")
                .reposUrl("repos_url")
                .receivedEventsUrl("received_events_url")
                .type(GitHubUserType.USER)
                .score(1.5)
                .followingUrl("following_url")
                .gistsUrl("gists_url")
                .starredUrl("starred_url")
                .eventsUrl("events_url")
                .publicRepos(1)
                .publicGists(1)
                .followers(1)
                .following(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .name("name")
                .bio("bio")
                .email("email")
                .location("location")
                .siteAdmin(true)
                .hireable(true)
                .textMatches(List.of(searchTextMatchItem()))
                .blog("blog")
                .company("company")
                .suspendedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .userViewType(GitHubUserViewType.PUBLIC)
                .build();
    }

    public static GitHubUserSearchResults userSearchResults() {
        return GitHubUserSearchResultsBuilder.builder()
                .totalCount(1)
                .incompleteResults(true)
                .items(List.of(userSearchResultItem()))
                .build();
    }
}
