package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubRepoSearchResultItemBuilder {

    private long id;
    private String nodeId;
    private String name;
    private String fullName;
    private GitHubSimpleUser owner;
    private boolean isPrivate;
    private String htmlUrl;
    private String description;
    private boolean fork;
    private String url;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant pushedAt;
    private String homepage;
    private long size;
    private int stargazersCount;
    private int watchersCount;
    private String language;
    private int forksCount;
    private int openIssuesCount;
    private String masterBranch;
    private String defaultBranch;
    private double score;
    private String forksUrl;
    private String keysUrl;
    private String collaboratorsUrl;
    private String teamsUrl;
    private String hooksUrl;
    private String issueEventsUrl;
    private String eventsUrl;
    private String assigneesUrl;
    private String branchesUrl;
    private String tagsUrl;
    private String blobsUrl;
    private String gitTagsUrl;
    private String gitRefsUrl;
    private String treesUrl;
    private String statusesUrl;
    private String languagesUrl;
    private String stargazersUrl;
    private String contributorsUrl;
    private String subscribersUrl;
    private String subscriptionUrl;
    private String commitsUrl;
    private String gitCommitsUrl;
    private String commentsUrl;
    private String issueCommentUrl;
    private String contentsUrl;
    private String compareUrl;
    private String mergesUrl;
    private String archiveUrl;
    private String downloadsUrl;
    private String issuesUrl;
    private String pullsUrl;
    private String milestonesUrl;
    private String notificationsUrl;
    private String labelsUrl;
    private String releasesUrl;
    private String deploymentsUrl;
    private String gitUrl;
    private String sshUrl;
    private String cloneUrl;
    private String svnUrl;
    private int forks;
    private int openIssues;
    private int watchers;
    private List<String> topics;
    private String mirrorUrl;
    private boolean hasIssues;
    private boolean hasProjects;
    private boolean hasPages;
    private boolean hasWiki;
    private Boolean hasDownloads;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubPullRequestCreationPolicy pullRequestCreationPolicy;
    private boolean archived;
    private boolean disabled;
    private GitHubRepositoryVisibility visibility;
    private GitHubLicenseSimple license;
    private GitHubRepoSearchResultItemPermissions permissions;
    private List<GitHubSearchTextMatchItem> textMatches;
    private String tempCloneToken;
    private Boolean allowMergeCommit;
    private Boolean allowSquashMerge;
    private Boolean allowRebaseMerge;
    private Boolean allowAutoMerge;
    private Boolean deleteBranchOnMerge;
    private Boolean allowForking;
    private Boolean isTemplate;
    private Boolean webCommitSignoffRequired;

    private GitHubRepoSearchResultItemBuilder() {}

    public static GitHubRepoSearchResultItemBuilder builder() {
        return new GitHubRepoSearchResultItemBuilder();
    }

    public static GitHubRepoSearchResultItemBuilder builder(final GitHubRepoSearchResultItem from) {
        return new GitHubRepoSearchResultItemBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .fullName(from.fullName())
                .owner(from.owner())
                .isPrivate(from.isPrivate())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .fork(from.fork())
                .url(from.url())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .pushedAt(from.pushedAt())
                .homepage(from.homepage())
                .size(from.size())
                .stargazersCount(from.stargazersCount())
                .watchersCount(from.watchersCount())
                .language(from.language())
                .forksCount(from.forksCount())
                .openIssuesCount(from.openIssuesCount())
                .masterBranch(from.masterBranch())
                .defaultBranch(from.defaultBranch())
                .score(from.score())
                .forksUrl(from.forksUrl())
                .keysUrl(from.keysUrl())
                .collaboratorsUrl(from.collaboratorsUrl())
                .teamsUrl(from.teamsUrl())
                .hooksUrl(from.hooksUrl())
                .issueEventsUrl(from.issueEventsUrl())
                .eventsUrl(from.eventsUrl())
                .assigneesUrl(from.assigneesUrl())
                .branchesUrl(from.branchesUrl())
                .tagsUrl(from.tagsUrl())
                .blobsUrl(from.blobsUrl())
                .gitTagsUrl(from.gitTagsUrl())
                .gitRefsUrl(from.gitRefsUrl())
                .treesUrl(from.treesUrl())
                .statusesUrl(from.statusesUrl())
                .languagesUrl(from.languagesUrl())
                .stargazersUrl(from.stargazersUrl())
                .contributorsUrl(from.contributorsUrl())
                .subscribersUrl(from.subscribersUrl())
                .subscriptionUrl(from.subscriptionUrl())
                .commitsUrl(from.commitsUrl())
                .gitCommitsUrl(from.gitCommitsUrl())
                .commentsUrl(from.commentsUrl())
                .issueCommentUrl(from.issueCommentUrl())
                .contentsUrl(from.contentsUrl())
                .compareUrl(from.compareUrl())
                .mergesUrl(from.mergesUrl())
                .archiveUrl(from.archiveUrl())
                .downloadsUrl(from.downloadsUrl())
                .issuesUrl(from.issuesUrl())
                .pullsUrl(from.pullsUrl())
                .milestonesUrl(from.milestonesUrl())
                .notificationsUrl(from.notificationsUrl())
                .labelsUrl(from.labelsUrl())
                .releasesUrl(from.releasesUrl())
                .deploymentsUrl(from.deploymentsUrl())
                .gitUrl(from.gitUrl())
                .sshUrl(from.sshUrl())
                .cloneUrl(from.cloneUrl())
                .svnUrl(from.svnUrl())
                .forks(from.forks())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .topics(from.topics())
                .mirrorUrl(from.mirrorUrl())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasPages(from.hasPages())
                .hasWiki(from.hasWiki())
                .hasDownloads(from.hasDownloads())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .archived(from.archived())
                .disabled(from.disabled())
                .visibility(from.visibility())
                .license(from.license())
                .permissions(from.permissions())
                .textMatches(from.textMatches())
                .tempCloneToken(from.tempCloneToken())
                .allowMergeCommit(from.allowMergeCommit())
                .allowSquashMerge(from.allowSquashMerge())
                .allowRebaseMerge(from.allowRebaseMerge())
                .allowAutoMerge(from.allowAutoMerge())
                .deleteBranchOnMerge(from.deleteBranchOnMerge())
                .allowForking(from.allowForking())
                .isTemplate(from.isTemplate())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubRepoSearchResultItemBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder isPrivate(final boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder fork(final boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder stargazersCount(final int stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder watchersCount(final int watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder forksCount(final int forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder openIssuesCount(final int openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder masterBranch(final String masterBranch) {
        this.masterBranch = masterBranch;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder score(final double score) {
        this.score = score;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder forks(final int forks) {
        this.forks = forks;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder openIssues(final int openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder watchers(final int watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasIssues(final boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasProjects(final boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasPages(final boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasWiki(final boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasDownloads(final Boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder pullRequestCreationPolicy(final GitHubPullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder archived(final boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder disabled(final boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder permissions(final GitHubRepoSearchResultItemPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder textMatches(final List<GitHubSearchTextMatchItem> textMatches) {
        this.textMatches = textMatches;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder tempCloneToken(final String tempCloneToken) {
        this.tempCloneToken = tempCloneToken;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder allowMergeCommit(final Boolean allowMergeCommit) {
        this.allowMergeCommit = allowMergeCommit;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder allowSquashMerge(final Boolean allowSquashMerge) {
        this.allowSquashMerge = allowSquashMerge;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder allowRebaseMerge(final Boolean allowRebaseMerge) {
        this.allowRebaseMerge = allowRebaseMerge;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder allowAutoMerge(final Boolean allowAutoMerge) {
        this.allowAutoMerge = allowAutoMerge;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder deleteBranchOnMerge(final Boolean deleteBranchOnMerge) {
        this.deleteBranchOnMerge = deleteBranchOnMerge;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubRepoSearchResultItemBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubRepoSearchResultItem build() {
        return new GitHubRepoSearchResultItem(id, nodeId, name, fullName, owner, isPrivate, htmlUrl, description, fork, url, createdAt, updatedAt, pushedAt, homepage, size, stargazersCount, watchersCount, language, forksCount, openIssuesCount, masterBranch, defaultBranch, score, forksUrl, keysUrl, collaboratorsUrl, teamsUrl, hooksUrl, issueEventsUrl, eventsUrl, assigneesUrl, branchesUrl, tagsUrl, blobsUrl, gitTagsUrl, gitRefsUrl, treesUrl, statusesUrl, languagesUrl, stargazersUrl, contributorsUrl, subscribersUrl, subscriptionUrl, commitsUrl, gitCommitsUrl, commentsUrl, issueCommentUrl, contentsUrl, compareUrl, mergesUrl, archiveUrl, downloadsUrl, issuesUrl, pullsUrl, milestonesUrl, notificationsUrl, labelsUrl, releasesUrl, deploymentsUrl, gitUrl, sshUrl, cloneUrl, svnUrl, forks, openIssues, watchers, topics, mirrorUrl, hasIssues, hasProjects, hasPages, hasWiki, hasDownloads, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, archived, disabled, visibility, license, permissions, textMatches, tempCloneToken, allowMergeCommit, allowSquashMerge, allowRebaseMerge, allowAutoMerge, deleteBranchOnMerge, allowForking, isTemplate, webCommitSignoffRequired);
    }
}
