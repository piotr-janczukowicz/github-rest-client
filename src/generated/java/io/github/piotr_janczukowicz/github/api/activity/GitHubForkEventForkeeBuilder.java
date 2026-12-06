package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubForkEventForkeeBuilder {

    private Long id;
    private String nodeId;
    private String name;
    private String fullName;
    private Boolean isPrivate;
    private GitHubSimpleUser owner;
    private String htmlUrl;
    private String description;
    private Boolean fork;
    private String url;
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
    private Instant createdAt;
    private Instant updatedAt;
    private Instant pushedAt;
    private String gitUrl;
    private String sshUrl;
    private String cloneUrl;
    private String svnUrl;
    private String homepage;
    private Long size;
    private Integer stargazersCount;
    private Integer watchersCount;
    private String language;
    private Boolean hasIssues;
    private Boolean hasProjects;
    private Boolean hasDownloads;
    private Boolean hasWiki;
    private Boolean hasPages;
    private Boolean hasDiscussions;
    private Boolean hasPullRequests;
    private GitHubForkEventForkeePullRequestCreationPolicy pullRequestCreationPolicy;
    private Integer forksCount;
    private String mirrorUrl;
    private Boolean archived;
    private Boolean disabled;
    private Integer openIssuesCount;
    private GitHubLicenseSimple license;
    private Boolean allowForking;
    private Boolean isTemplate;
    private Boolean webCommitSignoffRequired;
    private List<String> topics;
    private String visibility;
    private Integer forks;
    private Integer openIssues;
    private Integer watchers;
    private String defaultBranch;
    private Boolean isPublic;

    private GitHubForkEventForkeeBuilder() {}

    public static GitHubForkEventForkeeBuilder builder() {
        return new GitHubForkEventForkeeBuilder();
    }

    public static GitHubForkEventForkeeBuilder builder(final GitHubForkEventForkee from) {
        return new GitHubForkEventForkeeBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .name(from.name())
                .fullName(from.fullName())
                .isPrivate(from.isPrivate())
                .owner(from.owner())
                .htmlUrl(from.htmlUrl())
                .description(from.description())
                .fork(from.fork())
                .url(from.url())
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
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .pushedAt(from.pushedAt())
                .gitUrl(from.gitUrl())
                .sshUrl(from.sshUrl())
                .cloneUrl(from.cloneUrl())
                .svnUrl(from.svnUrl())
                .homepage(from.homepage())
                .size(from.size())
                .stargazersCount(from.stargazersCount())
                .watchersCount(from.watchersCount())
                .language(from.language())
                .hasIssues(from.hasIssues())
                .hasProjects(from.hasProjects())
                .hasDownloads(from.hasDownloads())
                .hasWiki(from.hasWiki())
                .hasPages(from.hasPages())
                .hasDiscussions(from.hasDiscussions())
                .hasPullRequests(from.hasPullRequests())
                .pullRequestCreationPolicy(from.pullRequestCreationPolicy())
                .forksCount(from.forksCount())
                .mirrorUrl(from.mirrorUrl())
                .archived(from.archived())
                .disabled(from.disabled())
                .openIssuesCount(from.openIssuesCount())
                .license(from.license())
                .allowForking(from.allowForking())
                .isTemplate(from.isTemplate())
                .webCommitSignoffRequired(from.webCommitSignoffRequired())
                .topics(from.topics())
                .visibility(from.visibility())
                .forks(from.forks())
                .openIssues(from.openIssues())
                .watchers(from.watchers())
                .defaultBranch(from.defaultBranch())
                .isPublic(from.isPublic());
    }

    public GitHubForkEventForkeeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubForkEventForkeeBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubForkEventForkeeBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubForkEventForkeeBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitHubForkEventForkeeBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubForkEventForkeeBuilder owner(final GitHubSimpleUser owner) {
        this.owner = owner;
        return this;
    }

    public GitHubForkEventForkeeBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubForkEventForkeeBuilder fork(final Boolean fork) {
        this.fork = fork;
        return this;
    }

    public GitHubForkEventForkeeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubForkEventForkeeBuilder forksUrl(final String forksUrl) {
        this.forksUrl = forksUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder keysUrl(final String keysUrl) {
        this.keysUrl = keysUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder collaboratorsUrl(final String collaboratorsUrl) {
        this.collaboratorsUrl = collaboratorsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder teamsUrl(final String teamsUrl) {
        this.teamsUrl = teamsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder hooksUrl(final String hooksUrl) {
        this.hooksUrl = hooksUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder issueEventsUrl(final String issueEventsUrl) {
        this.issueEventsUrl = issueEventsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder eventsUrl(final String eventsUrl) {
        this.eventsUrl = eventsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder assigneesUrl(final String assigneesUrl) {
        this.assigneesUrl = assigneesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder branchesUrl(final String branchesUrl) {
        this.branchesUrl = branchesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder tagsUrl(final String tagsUrl) {
        this.tagsUrl = tagsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder blobsUrl(final String blobsUrl) {
        this.blobsUrl = blobsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder gitTagsUrl(final String gitTagsUrl) {
        this.gitTagsUrl = gitTagsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder gitRefsUrl(final String gitRefsUrl) {
        this.gitRefsUrl = gitRefsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder treesUrl(final String treesUrl) {
        this.treesUrl = treesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder statusesUrl(final String statusesUrl) {
        this.statusesUrl = statusesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder languagesUrl(final String languagesUrl) {
        this.languagesUrl = languagesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder stargazersUrl(final String stargazersUrl) {
        this.stargazersUrl = stargazersUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder contributorsUrl(final String contributorsUrl) {
        this.contributorsUrl = contributorsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder subscribersUrl(final String subscribersUrl) {
        this.subscribersUrl = subscribersUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder subscriptionUrl(final String subscriptionUrl) {
        this.subscriptionUrl = subscriptionUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder commitsUrl(final String commitsUrl) {
        this.commitsUrl = commitsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder gitCommitsUrl(final String gitCommitsUrl) {
        this.gitCommitsUrl = gitCommitsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder commentsUrl(final String commentsUrl) {
        this.commentsUrl = commentsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder issueCommentUrl(final String issueCommentUrl) {
        this.issueCommentUrl = issueCommentUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder contentsUrl(final String contentsUrl) {
        this.contentsUrl = contentsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder compareUrl(final String compareUrl) {
        this.compareUrl = compareUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder mergesUrl(final String mergesUrl) {
        this.mergesUrl = mergesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder archiveUrl(final String archiveUrl) {
        this.archiveUrl = archiveUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder downloadsUrl(final String downloadsUrl) {
        this.downloadsUrl = downloadsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder issuesUrl(final String issuesUrl) {
        this.issuesUrl = issuesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder pullsUrl(final String pullsUrl) {
        this.pullsUrl = pullsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder milestonesUrl(final String milestonesUrl) {
        this.milestonesUrl = milestonesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder notificationsUrl(final String notificationsUrl) {
        this.notificationsUrl = notificationsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder labelsUrl(final String labelsUrl) {
        this.labelsUrl = labelsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder releasesUrl(final String releasesUrl) {
        this.releasesUrl = releasesUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder deploymentsUrl(final String deploymentsUrl) {
        this.deploymentsUrl = deploymentsUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubForkEventForkeeBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubForkEventForkeeBuilder pushedAt(final Instant pushedAt) {
        this.pushedAt = pushedAt;
        return this;
    }

    public GitHubForkEventForkeeBuilder gitUrl(final String gitUrl) {
        this.gitUrl = gitUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder sshUrl(final String sshUrl) {
        this.sshUrl = sshUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder cloneUrl(final String cloneUrl) {
        this.cloneUrl = cloneUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder svnUrl(final String svnUrl) {
        this.svnUrl = svnUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder homepage(final String homepage) {
        this.homepage = homepage;
        return this;
    }

    public GitHubForkEventForkeeBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitHubForkEventForkeeBuilder stargazersCount(final Integer stargazersCount) {
        this.stargazersCount = stargazersCount;
        return this;
    }

    public GitHubForkEventForkeeBuilder watchersCount(final Integer watchersCount) {
        this.watchersCount = watchersCount;
        return this;
    }

    public GitHubForkEventForkeeBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasIssues(final Boolean hasIssues) {
        this.hasIssues = hasIssues;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasProjects(final Boolean hasProjects) {
        this.hasProjects = hasProjects;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasDownloads(final Boolean hasDownloads) {
        this.hasDownloads = hasDownloads;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasWiki(final Boolean hasWiki) {
        this.hasWiki = hasWiki;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasPages(final Boolean hasPages) {
        this.hasPages = hasPages;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasDiscussions(final Boolean hasDiscussions) {
        this.hasDiscussions = hasDiscussions;
        return this;
    }

    public GitHubForkEventForkeeBuilder hasPullRequests(final Boolean hasPullRequests) {
        this.hasPullRequests = hasPullRequests;
        return this;
    }

    public GitHubForkEventForkeeBuilder pullRequestCreationPolicy(final GitHubForkEventForkeePullRequestCreationPolicy pullRequestCreationPolicy) {
        this.pullRequestCreationPolicy = pullRequestCreationPolicy;
        return this;
    }

    public GitHubForkEventForkeeBuilder forksCount(final Integer forksCount) {
        this.forksCount = forksCount;
        return this;
    }

    public GitHubForkEventForkeeBuilder mirrorUrl(final String mirrorUrl) {
        this.mirrorUrl = mirrorUrl;
        return this;
    }

    public GitHubForkEventForkeeBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitHubForkEventForkeeBuilder disabled(final Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public GitHubForkEventForkeeBuilder openIssuesCount(final Integer openIssuesCount) {
        this.openIssuesCount = openIssuesCount;
        return this;
    }

    public GitHubForkEventForkeeBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubForkEventForkeeBuilder allowForking(final Boolean allowForking) {
        this.allowForking = allowForking;
        return this;
    }

    public GitHubForkEventForkeeBuilder isTemplate(final Boolean isTemplate) {
        this.isTemplate = isTemplate;
        return this;
    }

    public GitHubForkEventForkeeBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubForkEventForkeeBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitHubForkEventForkeeBuilder visibility(final String visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubForkEventForkeeBuilder forks(final Integer forks) {
        this.forks = forks;
        return this;
    }

    public GitHubForkEventForkeeBuilder openIssues(final Integer openIssues) {
        this.openIssues = openIssues;
        return this;
    }

    public GitHubForkEventForkeeBuilder watchers(final Integer watchers) {
        this.watchers = watchers;
        return this;
    }

    public GitHubForkEventForkeeBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitHubForkEventForkeeBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubForkEventForkee build() {
        return new GitHubForkEventForkee(id, nodeId, name, fullName, isPrivate, owner, htmlUrl, description, fork, url, forksUrl, keysUrl, collaboratorsUrl, teamsUrl, hooksUrl, issueEventsUrl, eventsUrl, assigneesUrl, branchesUrl, tagsUrl, blobsUrl, gitTagsUrl, gitRefsUrl, treesUrl, statusesUrl, languagesUrl, stargazersUrl, contributorsUrl, subscribersUrl, subscriptionUrl, commitsUrl, gitCommitsUrl, commentsUrl, issueCommentUrl, contentsUrl, compareUrl, mergesUrl, archiveUrl, downloadsUrl, issuesUrl, pullsUrl, milestonesUrl, notificationsUrl, labelsUrl, releasesUrl, deploymentsUrl, createdAt, updatedAt, pushedAt, gitUrl, sshUrl, cloneUrl, svnUrl, homepage, size, stargazersCount, watchersCount, language, hasIssues, hasProjects, hasDownloads, hasWiki, hasPages, hasDiscussions, hasPullRequests, pullRequestCreationPolicy, forksCount, mirrorUrl, archived, disabled, openIssuesCount, license, allowForking, isTemplate, webCommitSignoffRequired, topics, visibility, forks, openIssues, watchers, defaultBranch, isPublic);
    }
}
