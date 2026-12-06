package io.github.piotr_janczukowicz.github.api.apps;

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
import java.util.Map;

@Generated
public final class GitHubListReposAccessibleToInstallationRepositoryBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String fullName;
    private GitHubLicenseSimple license;
    private int forks;
    private GitHubRepositoryPermissions permissions;
    private GitHubSimpleUser owner;
    private boolean isPrivate;
    private String htmlUrl;
    private String description;
    private boolean fork;
    private String url;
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
    private int forksCount;
    private int stargazersCount;
    private int watchersCount;
    private long size;
    private String defaultBranch;
    private int openIssuesCount;
    private Boolean isTemplate;
    private List<String> topics;
    private boolean hasIssues;
    private boolean hasProjects;
    private boolean hasWiki;
    private boolean hasPages;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubPullRequestCreationPolicy pullRequestCreationPolicy;
    private boolean archived;
    private boolean disabled;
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
    private int openIssues;
    private int watchers;
    private Instant starredAt;
    private Boolean anonymousAccessEnabled;
    private GitHubCodeSearchIndexStatus codeSearchIndexStatus;
    private Map<String, Object> customProperties;

    private GitHubListReposAccessibleToInstallationRepositoryBuilder() {}

    public static GitHubListReposAccessibleToInstallationRepositoryBuilder builder() {
        return new GitHubListReposAccessibleToInstallationRepositoryBuilder();
    }

    public static GitHubListReposAccessibleToInstallationRepositoryBuilder builder(final GitHubListReposAccessibleToInstallationRepository from) {
        return new GitHubListReposAccessibleToInstallationRepositoryBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .fullName(from.fullName())
                .license(from.license())
                .forks(from.forks())
                .permissions(from.permissions())
                .owner(from.owner())
                .isPrivate(from.isPrivate())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .fork(from.fork())
                .url(from.url())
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
                .codeSearchIndexStatus(from.codeSearchIndexStatus())
                .customProperties(from.customProperties());
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder permissions(final GitHubRepositoryPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder pullRequestCreationPolicy(final GitHubPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder disabled(final boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowUpdateBranch(final Boolean allowUpdateBranch) {
        this.allowUpdateBranch = allowUpdateBranch;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder squashMergeCommitTitle(final GitHubSquashMergeCommitTitle squashMergeCommitTitle) {
        this.squashMergeCommitTitle = squashMergeCommitTitle;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder squashMergeCommitMessage(final GitHubSquashMergeCommitMessage squashMergeCommitMessage) {
        this.squashMergeCommitMessage = squashMergeCommitMessage;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder mergeCommitTitle(final GitHubMergeCommitTitle mergeCommitTitle) {
        this.mergeCommitTitle = mergeCommitTitle;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder mergeCommitMessage(final GitHubMergeCommitMessage mergeCommitMessage) {
        this.mergeCommitMessage = mergeCommitMessage;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder starredAt(final Instant starredAt) {
        this.starredAt = starredAt;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder anonymousAccessEnabled(final Boolean anonymousAccessEnabled) {
        this.anonymousAccessEnabled = anonymousAccessEnabled;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder codeSearchIndexStatus(final GitHubCodeSearchIndexStatus codeSearchIndexStatus) {
        this.codeSearchIndexStatus = codeSearchIndexStatus;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepositoryBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubListReposAccessibleToInstallationRepository build() {
        return new GitHubListReposAccessibleToInstallationRepository(id, nodeId, name, fullName, license, forks, permissions, owner, isPrivate, htmlUrl, description, fork, url, archiveUrl, assigneesUrl, blobsUrl, branchesUrl, collaboratorsUrl, commentsUrl, commitsUrl, compareUrl, contentsUrl, contributorsUrl, deploymentsUrl, downloadsUrl, eventsUrl, forksUrl, gitCommitsUrl, gitRefsUrl, gitTagsUrl, gitUrl, issueCommentUrl, issueEventsUrl, issuesUrl, keysUrl, labelsUrl, languagesUrl, mergesUrl, milestonesUrl, notificationsUrl, pullsUrl, releasesUrl, sshUrl, stargazersUrl, statusesUrl, subscribersUrl, subscriptionUrl, tagsUrl, teamsUrl, treesUrl, cloneUrl, mirrorUrl, hooksUrl, svnUrl, homepage, language, forksCount, stargazersCount, watchersCount, size, defaultBranch, openIssuesCount, isTemplate, topics, hasIssues, hasProjects, hasWiki, hasPages, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, pushedAt, createdAt, updatedAt, allowRebaseMerge, tempCloneToken, allowSquashMerge, allowAutoMerge, deleteBranchOnMerge, allowUpdateBranch, squashMergeCommitTitle, squashMergeCommitMessage, mergeCommitTitle, mergeCommitMessage, allowMergeCommit, allowForking, webCommitSignoffRequired, openIssues, watchers, starredAt, anonymousAccessEnabled, codeSearchIndexStatus, customProperties);
    }
}
