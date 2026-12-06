package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestCreationPolicy;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepoSearchResultItem(
        long id,
        String nodeId,
        String name,
        String fullName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser owner,
        @JsonProperty("private") boolean isPrivate,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        boolean fork,
        String url,
        Instant createdAt,
        Instant updatedAt,
        Instant pushedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String homepage,
        long size,
        int stargazersCount,
        int watchersCount,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String language,
        int forksCount,
        int openIssuesCount,
        @Nullable String masterBranch,
        String defaultBranch,
        double score,
        String forksUrl,
        String keysUrl,
        String collaboratorsUrl,
        String teamsUrl,
        String hooksUrl,
        String issueEventsUrl,
        String eventsUrl,
        String assigneesUrl,
        String branchesUrl,
        String tagsUrl,
        String blobsUrl,
        String gitTagsUrl,
        String gitRefsUrl,
        String treesUrl,
        String statusesUrl,
        String languagesUrl,
        String stargazersUrl,
        String contributorsUrl,
        String subscribersUrl,
        String subscriptionUrl,
        String commitsUrl,
        String gitCommitsUrl,
        String commentsUrl,
        String issueCommentUrl,
        String contentsUrl,
        String compareUrl,
        String mergesUrl,
        String archiveUrl,
        String downloadsUrl,
        String issuesUrl,
        String pullsUrl,
        String milestonesUrl,
        String notificationsUrl,
        String labelsUrl,
        String releasesUrl,
        String deploymentsUrl,
        String gitUrl,
        String sshUrl,
        String cloneUrl,
        String svnUrl,
        int forks,
        int openIssues,
        int watchers,
        @Nullable List<String> topics,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String mirrorUrl,
        boolean hasIssues,
        boolean hasProjects,
        boolean hasPages,
        boolean hasWiki,
        @Nullable Boolean hasDownloads,
        @Nullable Boolean hasDiscussions,
        @Nullable Boolean hasPullRequests,
        @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy,
        boolean archived,
        boolean disabled,
        @Nullable GitHubRepositoryVisibility visibility,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLicenseSimple license,
        @Nullable GitHubRepoSearchResultItemPermissions permissions,
        @Nullable List<GitHubSearchTextMatchItem> textMatches,
        @Nullable String tempCloneToken,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowRebaseMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable Boolean allowForking,
        @Nullable Boolean isTemplate,
        @Nullable Boolean webCommitSignoffRequired) {
    public GitHubRepoSearchResultItem {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(fullName, "fullName");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(url, "url");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(pushedAt, "pushedAt");
        requireNonNull(defaultBranch, "defaultBranch");
        requireNonNull(forksUrl, "forksUrl");
        requireNonNull(keysUrl, "keysUrl");
        requireNonNull(collaboratorsUrl, "collaboratorsUrl");
        requireNonNull(teamsUrl, "teamsUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(issueEventsUrl, "issueEventsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(assigneesUrl, "assigneesUrl");
        requireNonNull(branchesUrl, "branchesUrl");
        requireNonNull(tagsUrl, "tagsUrl");
        requireNonNull(blobsUrl, "blobsUrl");
        requireNonNull(gitTagsUrl, "gitTagsUrl");
        requireNonNull(gitRefsUrl, "gitRefsUrl");
        requireNonNull(treesUrl, "treesUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(languagesUrl, "languagesUrl");
        requireNonNull(stargazersUrl, "stargazersUrl");
        requireNonNull(contributorsUrl, "contributorsUrl");
        requireNonNull(subscribersUrl, "subscribersUrl");
        requireNonNull(subscriptionUrl, "subscriptionUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(gitCommitsUrl, "gitCommitsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(issueCommentUrl, "issueCommentUrl");
        requireNonNull(contentsUrl, "contentsUrl");
        requireNonNull(compareUrl, "compareUrl");
        requireNonNull(mergesUrl, "mergesUrl");
        requireNonNull(archiveUrl, "archiveUrl");
        requireNonNull(downloadsUrl, "downloadsUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(pullsUrl, "pullsUrl");
        requireNonNull(milestonesUrl, "milestonesUrl");
        requireNonNull(notificationsUrl, "notificationsUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(releasesUrl, "releasesUrl");
        requireNonNull(deploymentsUrl, "deploymentsUrl");
        requireNonNull(gitUrl, "gitUrl");
        requireNonNull(sshUrl, "sshUrl");
        requireNonNull(cloneUrl, "cloneUrl");
        requireNonNull(svnUrl, "svnUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempCloneToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubRepoSearchResultItem[id=" + id + ", nodeId=" + nodeId + ", name=" + name + ", fullName="
                + fullName + ", owner=" + owner + ", isPrivate=" + isPrivate + ", htmlUrl=" + htmlUrl + ", description="
                + description + ", fork=" + fork + ", url=" + url + ", createdAt=" + createdAt + ", updatedAt="
                + updatedAt + ", pushedAt=" + pushedAt + ", homepage=" + homepage + ", size=" + size
                + ", stargazersCount=" + stargazersCount + ", watchersCount=" + watchersCount + ", language=" + language
                + ", forksCount=" + forksCount + ", openIssuesCount=" + openIssuesCount + ", masterBranch="
                + masterBranch + ", defaultBranch=" + defaultBranch + ", score=" + score + ", forksUrl=" + forksUrl
                + ", keysUrl=" + keysUrl + ", collaboratorsUrl=" + collaboratorsUrl + ", teamsUrl=" + teamsUrl
                + ", hooksUrl=" + hooksUrl + ", issueEventsUrl=" + issueEventsUrl + ", eventsUrl=" + eventsUrl
                + ", assigneesUrl=" + assigneesUrl + ", branchesUrl=" + branchesUrl + ", tagsUrl=" + tagsUrl
                + ", blobsUrl=" + blobsUrl + ", gitTagsUrl=" + gitTagsUrl + ", gitRefsUrl=" + gitRefsUrl + ", treesUrl="
                + treesUrl + ", statusesUrl=" + statusesUrl + ", languagesUrl=" + languagesUrl + ", stargazersUrl="
                + stargazersUrl + ", contributorsUrl=" + contributorsUrl + ", subscribersUrl=" + subscribersUrl
                + ", subscriptionUrl=" + subscriptionUrl + ", commitsUrl=" + commitsUrl + ", gitCommitsUrl="
                + gitCommitsUrl + ", commentsUrl=" + commentsUrl + ", issueCommentUrl=" + issueCommentUrl
                + ", contentsUrl=" + contentsUrl + ", compareUrl=" + compareUrl + ", mergesUrl=" + mergesUrl
                + ", archiveUrl=" + archiveUrl + ", downloadsUrl=" + downloadsUrl + ", issuesUrl=" + issuesUrl
                + ", pullsUrl=" + pullsUrl + ", milestonesUrl=" + milestonesUrl + ", notificationsUrl="
                + notificationsUrl + ", labelsUrl=" + labelsUrl + ", releasesUrl=" + releasesUrl + ", deploymentsUrl="
                + deploymentsUrl + ", gitUrl=" + gitUrl + ", sshUrl=" + sshUrl + ", cloneUrl=" + cloneUrl + ", svnUrl="
                + svnUrl + ", forks=" + forks + ", openIssues=" + openIssues + ", watchers=" + watchers + ", topics="
                + topics + ", mirrorUrl=" + mirrorUrl + ", hasIssues=" + hasIssues + ", hasProjects=" + hasProjects
                + ", hasPages=" + hasPages + ", hasWiki=" + hasWiki + ", hasDownloads=" + hasDownloads
                + ", hasDiscussions=" + hasDiscussions + ", hasPullRequests=" + hasPullRequests
                + ", pullRequestCreationPolicy=" + pullRequestCreationPolicy + ", archived=" + archived + ", disabled="
                + disabled + ", visibility=" + visibility + ", license=" + license + ", permissions=" + permissions
                + ", textMatches=" + textMatches + ", tempCloneToken=<redacted>, allowMergeCommit=" + allowMergeCommit
                + ", allowSquashMerge=" + allowSquashMerge + ", allowRebaseMerge=" + allowRebaseMerge
                + ", allowAutoMerge=" + allowAutoMerge + ", deleteBranchOnMerge=" + deleteBranchOnMerge
                + ", allowForking=" + allowForking + ", isTemplate=" + isTemplate + ", webCommitSignoffRequired="
                + webCommitSignoffRequired + "]";
    }
}
