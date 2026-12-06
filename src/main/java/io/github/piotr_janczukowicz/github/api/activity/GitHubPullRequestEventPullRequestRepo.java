package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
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
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPullRequestEventPullRequestRepo(
        long id,
        String url,
        String name,
        @Nullable String nodeId,
        @Nullable String fullName,
        @Nullable GitHubLicenseSimple license,
        @Nullable Integer forks,
        @Nullable GitHubRepositoryPermissions permissions,
        @Nullable GitHubSimpleUser owner,
        @JsonProperty("private") @Nullable Boolean isPrivate,
        @Nullable String htmlUrl,
        @Nullable String description,
        @Nullable Boolean fork,
        @Nullable String archiveUrl,
        @Nullable String assigneesUrl,
        @Nullable String blobsUrl,
        @Nullable String branchesUrl,
        @Nullable String collaboratorsUrl,
        @Nullable String commentsUrl,
        @Nullable String commitsUrl,
        @Nullable String compareUrl,
        @Nullable String contentsUrl,
        @Nullable String contributorsUrl,
        @Nullable String deploymentsUrl,
        @Nullable String downloadsUrl,
        @Nullable String eventsUrl,
        @Nullable String forksUrl,
        @Nullable String gitCommitsUrl,
        @Nullable String gitRefsUrl,
        @Nullable String gitTagsUrl,
        @Nullable String gitUrl,
        @Nullable String issueCommentUrl,
        @Nullable String issueEventsUrl,
        @Nullable String issuesUrl,
        @Nullable String keysUrl,
        @Nullable String labelsUrl,
        @Nullable String languagesUrl,
        @Nullable String mergesUrl,
        @Nullable String milestonesUrl,
        @Nullable String notificationsUrl,
        @Nullable String pullsUrl,
        @Nullable String releasesUrl,
        @Nullable String sshUrl,
        @Nullable String stargazersUrl,
        @Nullable String statusesUrl,
        @Nullable String subscribersUrl,
        @Nullable String subscriptionUrl,
        @Nullable String tagsUrl,
        @Nullable String teamsUrl,
        @Nullable String treesUrl,
        @Nullable String cloneUrl,
        @Nullable String mirrorUrl,
        @Nullable String hooksUrl,
        @Nullable String svnUrl,
        @Nullable String homepage,
        @Nullable String language,
        @Nullable Integer forksCount,
        @Nullable Integer stargazersCount,
        @Nullable Integer watchersCount,
        @Nullable Long size,
        @Nullable String defaultBranch,
        @Nullable Integer openIssuesCount,
        @Nullable Boolean isTemplate,
        @Nullable List<String> topics,
        @Nullable Boolean hasIssues,
        @Nullable Boolean hasProjects,
        @Nullable Boolean hasWiki,
        @Nullable Boolean hasPages,
        @Nullable Boolean hasDiscussions,
        @Nullable Boolean hasPullRequests,
        @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy,
        @Nullable Boolean archived,
        @Nullable Boolean disabled,
        @Nullable GitHubRepositoryVisibility visibility,
        @Nullable Instant pushedAt,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean allowRebaseMerge,
        @Nullable String tempCloneToken,
        @Nullable Boolean allowSquashMerge,
        @Nullable Boolean allowAutoMerge,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable Boolean allowUpdateBranch,
        @Nullable GitHubSquashMergeCommitTitle squashMergeCommitTitle,
        @Nullable GitHubSquashMergeCommitMessage squashMergeCommitMessage,
        @Nullable GitHubMergeCommitTitle mergeCommitTitle,
        @Nullable GitHubMergeCommitMessage mergeCommitMessage,
        @Nullable Boolean allowMergeCommit,
        @Nullable Boolean allowForking,
        @Nullable Boolean webCommitSignoffRequired,
        @Nullable Integer openIssues,
        @Nullable Integer watchers,

        @Nullable Instant starredAt,
        @Nullable Boolean anonymousAccessEnabled,
        @Nullable GitHubCodeSearchIndexStatus codeSearchIndexStatus) {
    public GitHubPullRequestEventPullRequestRepo {
        requireNonNull(url, "url");
        requireNonNull(name, "name");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempCloneToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubPullRequestEventPullRequestRepo[id=" + id + ", url=" + url + ", name=" + name + ", nodeId="
                + nodeId + ", fullName=" + fullName + ", license=" + license + ", forks=" + forks + ", permissions="
                + permissions + ", owner=" + owner + ", isPrivate=" + isPrivate + ", htmlUrl=" + htmlUrl
                + ", description=" + description + ", fork=" + fork + ", archiveUrl=" + archiveUrl + ", assigneesUrl="
                + assigneesUrl + ", blobsUrl=" + blobsUrl + ", branchesUrl=" + branchesUrl + ", collaboratorsUrl="
                + collaboratorsUrl + ", commentsUrl=" + commentsUrl + ", commitsUrl=" + commitsUrl + ", compareUrl="
                + compareUrl + ", contentsUrl=" + contentsUrl + ", contributorsUrl=" + contributorsUrl
                + ", deploymentsUrl=" + deploymentsUrl + ", downloadsUrl=" + downloadsUrl + ", eventsUrl=" + eventsUrl
                + ", forksUrl=" + forksUrl + ", gitCommitsUrl=" + gitCommitsUrl + ", gitRefsUrl=" + gitRefsUrl
                + ", gitTagsUrl=" + gitTagsUrl + ", gitUrl=" + gitUrl + ", issueCommentUrl=" + issueCommentUrl
                + ", issueEventsUrl=" + issueEventsUrl + ", issuesUrl=" + issuesUrl + ", keysUrl=" + keysUrl
                + ", labelsUrl=" + labelsUrl + ", languagesUrl=" + languagesUrl + ", mergesUrl=" + mergesUrl
                + ", milestonesUrl=" + milestonesUrl + ", notificationsUrl=" + notificationsUrl + ", pullsUrl="
                + pullsUrl + ", releasesUrl=" + releasesUrl + ", sshUrl=" + sshUrl + ", stargazersUrl=" + stargazersUrl
                + ", statusesUrl=" + statusesUrl + ", subscribersUrl=" + subscribersUrl + ", subscriptionUrl="
                + subscriptionUrl + ", tagsUrl=" + tagsUrl + ", teamsUrl=" + teamsUrl + ", treesUrl=" + treesUrl
                + ", cloneUrl=" + cloneUrl + ", mirrorUrl=" + mirrorUrl + ", hooksUrl=" + hooksUrl + ", svnUrl="
                + svnUrl + ", homepage=" + homepage + ", language=" + language + ", forksCount=" + forksCount
                + ", stargazersCount=" + stargazersCount + ", watchersCount=" + watchersCount + ", size=" + size
                + ", defaultBranch=" + defaultBranch + ", openIssuesCount=" + openIssuesCount + ", isTemplate="
                + isTemplate + ", topics=" + topics + ", hasIssues=" + hasIssues + ", hasProjects=" + hasProjects
                + ", hasWiki=" + hasWiki + ", hasPages=" + hasPages + ", hasDiscussions=" + hasDiscussions
                + ", hasPullRequests=" + hasPullRequests + ", pullRequestCreationPolicy=" + pullRequestCreationPolicy
                + ", archived=" + archived + ", disabled=" + disabled + ", visibility=" + visibility + ", pushedAt="
                + pushedAt + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", allowRebaseMerge="
                + allowRebaseMerge + ", tempCloneToken=<redacted>, allowSquashMerge=" + allowSquashMerge
                + ", allowAutoMerge=" + allowAutoMerge + ", deleteBranchOnMerge=" + deleteBranchOnMerge
                + ", allowUpdateBranch=" + allowUpdateBranch + ", squashMergeCommitTitle=" + squashMergeCommitTitle
                + ", squashMergeCommitMessage=" + squashMergeCommitMessage + ", mergeCommitTitle=" + mergeCommitTitle
                + ", mergeCommitMessage=" + mergeCommitMessage + ", allowMergeCommit=" + allowMergeCommit
                + ", allowForking=" + allowForking + ", webCommitSignoffRequired=" + webCommitSignoffRequired
                + ", openIssues=" + openIssues + ", watchers=" + watchers + ", starredAt=" + starredAt
                + ", anonymousAccessEnabled=" + anonymousAccessEnabled + ", codeSearchIndexStatus="
                + codeSearchIndexStatus + "]";
    }
}
