package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCodeSearchIndexStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubMergeCommitTitle;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryPermissions;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitMessage;
import io.github.piotr_janczukowicz.github.api.common.GitHubSquashMergeCommitTitle;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestEventPullRequestRepoBuilder {

    private long id;
    private String url;
    private String name;
    private String nodeId;
    private String fullName;
    private GitHubLicenseSimple license;
    private Integer forks;
    private GitHubRepositoryPermissions permissions;
    private GitHubSimpleUser owner;
    private Boolean isPrivate;
    private String htmlUrl;
    private String description;
    private Boolean fork;
    private String archiveUrl;
    private String assigneesUrl;
    private String blobsUrl;
    private String branchesUrl;
    private String collaboratorsUrl;
    private String commentsUrl;
    private String commitsUrl;
    private String compareUrl;
    private String contentsUrl;
    private String contributorsUrl;
    private String deploymentsUrl;
    private String downloadsUrl;
    private String eventsUrl;
    private String forksUrl;
    private String gitCommitsUrl;
    private String gitRefsUrl;
    private String gitTagsUrl;
    private String gitUrl;
    private String issueCommentUrl;
    private String issueEventsUrl;
    private String issuesUrl;
    private String keysUrl;
    private String labelsUrl;
    private String languagesUrl;
    private String mergesUrl;
    private String milestonesUrl;
    private String notificationsUrl;
    private String pullsUrl;
    private String releasesUrl;
    private String sshUrl;
    private String stargazersUrl;
    private String statusesUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String tagsUrl;
    private String teamsUrl;
    private String treesUrl;
    private String cloneUrl;
    private String mirrorUrl;
    private String hooksUrl;
    private String svnUrl;
    private String homepage;
    private String language;
    private Integer forksCount;
    private Integer stargazersCount;
    private Integer watchersCount;
    private Long size;
    private String defaultBranch;
    private Integer openIssuesCount;
    private Boolean isTemplate;
    private List<String> topics;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasWiki;
    private Boolean hasPages;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubPullRequestCreationPolicy pullRequestCreationPolicy;
    private Boolean archived;
    private Boolean disabled;
    private GitHubRepositoryVisibility visibility;
    private Instant pushedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean allowRebaseMerge;
    private String tempCloneToken;
    private Boolean allowSquashMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean allowUpdateBranch;
    private GitHubSquashMergeCommitTitle squashMergeCommitTitle;
    private GitHubSquashMergeCommitMessage squashMergeCommitMessage;
    private GitHubMergeCommitTitle mergeCommitTitle;
    private GitHubMergeCommitMessage mergeCommitMessage;
    private Boolean allowMergeCommit;
    private Boolean allowForking;
    private Boolean webCommitSignoffRequired;
    private Integer openIssues;
    private Integer watchers;
    private Instant starredAt;
    private Boolean anonymousAccessEnabled;
    private GitHubCodeSearchIndexStatus codeSearchIndexStatus;

    private GitHubPullRequestEventPullRequestRepoBuilder() {}

    public static GitHubPullRequestEventPullRequestRepoBuilder builder() {
        return new GitHubPullRequestEventPullRequestRepoBuilder();
    }

    public static GitHubPullRequestEventPullRequestRepoBuilder builder(final GitHubPullRequestEventPullRequestRepo from) {
        return new GitHubPullRequestEventPullRequestRepoBuilder()
                .id(from.id())
                .url(from.url())
                .name(from.name())
                .nodeId(from.nodeId())
                .fullName(from.fullName())
                .license(from.license())
                .forks(from.forks())
                .permissions(from.permissions())
                .owner(from.owner())
                .isPrivate(from.isPrivate())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .fork(from.fork())
                .archiveUrl(from.archiveUrl())
                .assigneesUrl(from.assigneesUrl())
                .blobsUrl(from.blobsUrl())
                .branchesUrl(from.branchesUrl())
                .collaboratorsUrl(from.collaboratorsUrl())
                .commentsUrl(from.commentsUrl())
                .commitsUrl(from.commitsUrl())
                .compareUrl(from.compareUrl())
                .contentsUrl(from.contentsUrl())
                .contributorsUrl(from.contributorsUrl())
                .deploymentsUrl(from.deploymentsUrl())
                .downloadsUrl(from.downloadsUrl())
                .eventsUrl(from.eventsUrl())
                .forksUrl(from.forksUrl())
                .gitCommitsUrl(from.gitCommitsUrl())
                .gitRefsUrl(from.gitRefsUrl())
                .gitTagsUrl(from.gitTagsUrl())
                .gitUrl(from.gitUrl())
                .issueCommentUrl(from.issueCommentUrl())
                .issueEventsUrl(from.issueEventsUrl())
                .issuesUrl(from.issuesUrl())
                .keysUrl(from.keysUrl())
                .labelsUrl(from.labelsUrl())
                .languagesUrl(from.languagesUrl())
                .mergesUrl(from.mergesUrl())
                .milestonesUrl(from.milestonesUrl())
                .notificationsUrl(from.notificationsUrl())
                .pullsUrl(from.pullsUrl())
                .releasesUrl(from.releasesUrl())
                .sshUrl(from.sshUrl())
                .stargazersUrl(from.stargazersUrl())
                .statusesUrl(from.statusesUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .tagsUrl(from.tagsUrl())
                .teamsUrl(from.teamsUrl())
                .treesUrl(from.treesUrl())
                .cloneUrl(from.cloneUrl())
                .mirrorUrl(from.mirrorUrl())
                .hooksUrl(from.hooksUrl())
                .svnUrl(from.svnUrl())
                .homepage(from.homepage())
                .language(from.language())
                .forksCount(from.forksCount())
                .stargazersCount(from.stargazersCount())
                .watchersCount(from.watchersCount())
                .size(from.size())
                .defaultBranch(from.defaultBranch())
                .openIssuesCount(from.openIssuesCount())
                .isTemplate(from.isTemplate())
                .topics(from.topics())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasWiki(from.hasWiki())
                .hasPages(from.hasPages())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .archived(from.archived())
                .disabled(from.disabled())
                .visibility(from.visibility())
                .pushedAt(from.pushedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .allowRebaseMerge(from.allowRebaseMerge())
                .tempCloneToken(from.tempCloneToken())
                .allowSquashMerge(from.allowSquashMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .allowUpdateBranch(from.allowUpdateBranch())
                .squashMergeCommitTitle(from.squashMergeCommitTitle())
                .squashMergeCommitMessage(from.squashMergeCommitMessage())
                .mergeCommitTitle(from.mergeCommitTitle())
                .mergeCommitMessage(from.mergeCommitMessage())
                .allowMergeCommit(from.allowMergeCommit())
                .allowForking(from.allowForking())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .starredAt(from.starredAt())
                .anonymousAccessEnabled(from.anonymousAccessEnabled())
                .codeSearchIndexStatus(from.codeSearchIndexStatus());
    }

    public GitHubPullRequestEventPullRequestRepoBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder forks(final Integer forks) {
        this.forks = forks;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder permissions(final GitHubRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder fork(final Boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder stargazersCount(final Integer stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder watchersCount(final Integer watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasPages(final Boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder pullRequestCreationPolicy(final GitHubPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder squashMergeCommitTitle(final GitHubSquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder squashMergeCommitMessage(final GitHubSquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder mergeCommitTitle(final GitHubMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder mergeCommitMessage(final GitHubMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder openIssues(final Integer openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder watchers(final Integer watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder anonymousAccessEnabled(final Boolean anonymousAccessEnabled) {
        this.anonymousAccessEnabled = anonymousAccessEnabled;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepoBuilder codeSearchIndexStatus(final GitHubCodeSearchIndexStatus codeSearchIndexStatus) {
        this.codeSearchIndexStatus = codeSearchIndexStatus;
        return this;
    }

    public GitHubPullRequestEventPullRequestRepo build() {
        return new GitHubPullRequestEventPullRequestRepo(id, url, name, nodeId, fullName, license, forks, permissions, owner, isPrivate, htmlUrl, description, fork, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, sshUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, cloneUrl, mirrorUrl, hooksUrl, svnUrl, homepage, language, forksCount, stargazersCount, watchersCount, size, defaultBranch, openIssuesCount, isTemplate, topics, hasIssues, hasProjects, hasWiki, hasPages, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, pushedAt, createdAt, updatedAt, allowRebaseMerge, tempCloneToken, allowSquashMerge, allowAutoMerge, deleteBranchOnMerge, allowUpdateBranch, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, allowMergeCommit, allowForking, webCommitSignoffRequired, openIssues, watchers, starredAt, anonymousAccessEnabled, codeSearchIndexStatus);
    }
}
