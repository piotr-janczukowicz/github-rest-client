package io.github.piotr_janczukowicz.github.api.apps;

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
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubListInstallationReposForAuthenticatedUserRepository(
        long id,
        String nodeId,
        String name,
        String fullName,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubLicenseSimple license,
        int forks,
        @Nullable GitHubRepositoryPermissions permissions,
        GitHubSimpleUser owner,
        @JsonProperty("private") boolean isPrivate,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        boolean fork,
        String url,
        String archiveUrl,
        String assigneesUrl,
        String blobsUrl,
        String branchesUrl,
        String collaboratorsUrl,
        String commentsUrl,
        String commitsUrl,
        String compareUrl,
        String contentsUrl,
        String contributorsUrl,
        String deploymentsUrl,
        String downloadsUrl,
        String eventsUrl,
        String forksUrl,
        String gitCommitsUrl,
        String gitRefsUrl,
        String gitTagsUrl,
        String gitUrl,
        String issueCommentUrl,
        String issueEventsUrl,
        String issuesUrl,
        String keysUrl,
        String labelsUrl,
        String languagesUrl,
        String mergesUrl,
        String milestonesUrl,
        String notificationsUrl,
        String pullsUrl,
        String releasesUrl,
        String sshUrl,
        String stargazersUrl,
        String statusesUrl,
        String subscribersUrl,
        String subscriptionUrl,
        String tagsUrl,
        String teamsUrl,
        String treesUrl,
        String cloneUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String mirrorUrl,
        String hooksUrl,
        String svnUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String homepage,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String language,
        int forksCount,
        int stargazersCount,
        int watchersCount,
        long size,
        String defaultBranch,
        int openIssuesCount,
        @Nullable Boolean isTemplate,
        @Nullable List<String> topics,
        boolean hasIssues,
        boolean hasProjects,
        boolean hasWiki,
        boolean hasPages,
        @Nullable Boolean hasDiscussions,
        @Nullable Boolean hasPullRequests,
        @Nullable GitHubPullRequestCreationPolicy pullRequestCreationPolicy,
        boolean archived,
        boolean disabled,
        @Nullable GitHubRepositoryVisibility visibility,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant pushedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant updatedAt,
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
        int openIssues,
        int watchers,

        @Nullable Instant starredAt,
        @Nullable Boolean anonymousAccessEnabled,
        @Nullable GitHubCodeSearchIndexStatus codeSearchIndexStatus,
        @Nullable Map<String, Object> customProperties) {
    public GitHubListInstallationReposForAuthenticatedUserRepository {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(fullName, "fullName");
        requireNonNull(owner, "owner");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(url, "url");
        requireNonNull(archiveUrl, "archiveUrl");
        requireNonNull(assigneesUrl, "assigneesUrl");
        requireNonNull(blobsUrl, "blobsUrl");
        requireNonNull(branchesUrl, "branchesUrl");
        requireNonNull(collaboratorsUrl, "collaboratorsUrl");
        requireNonNull(commentsUrl, "commentsUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(compareUrl, "compareUrl");
        requireNonNull(contentsUrl, "contentsUrl");
        requireNonNull(contributorsUrl, "contributorsUrl");
        requireNonNull(deploymentsUrl, "deploymentsUrl");
        requireNonNull(downloadsUrl, "downloadsUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(forksUrl, "forksUrl");
        requireNonNull(gitCommitsUrl, "gitCommitsUrl");
        requireNonNull(gitRefsUrl, "gitRefsUrl");
        requireNonNull(gitTagsUrl, "gitTagsUrl");
        requireNonNull(gitUrl, "gitUrl");
        requireNonNull(issueCommentUrl, "issueCommentUrl");
        requireNonNull(issueEventsUrl, "issueEventsUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(keysUrl, "keysUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(languagesUrl, "languagesUrl");
        requireNonNull(mergesUrl, "mergesUrl");
        requireNonNull(milestonesUrl, "milestonesUrl");
        requireNonNull(notificationsUrl, "notificationsUrl");
        requireNonNull(pullsUrl, "pullsUrl");
        requireNonNull(releasesUrl, "releasesUrl");
        requireNonNull(sshUrl, "sshUrl");
        requireNonNull(stargazersUrl, "stargazersUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(subscribersUrl, "subscribersUrl");
        requireNonNull(subscriptionUrl, "subscriptionUrl");
        requireNonNull(tagsUrl, "tagsUrl");
        requireNonNull(teamsUrl, "teamsUrl");
        requireNonNull(treesUrl, "treesUrl");
        requireNonNull(cloneUrl, "cloneUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(svnUrl, "svnUrl");
        requireNonNull(defaultBranch, "defaultBranch");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempCloneToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubListInstallationReposForAuthenticatedUserRepository[id=" + id + ", nodeId=" + nodeId + ", name="
                + name + ", fullName=" + fullName + ", license=" + license + ", forks=" + forks + ", permissions="
                + permissions + ", owner=" + owner + ", isPrivate=" + isPrivate + ", htmlUrl=" + htmlUrl
                + ", description=" + description + ", fork=" + fork + ", url=" + url + ", archiveUrl=" + archiveUrl
                + ", assigneesUrl=" + assigneesUrl + ", blobsUrl=" + blobsUrl + ", branchesUrl=" + branchesUrl
                + ", collaboratorsUrl=" + collaboratorsUrl + ", commentsUrl=" + commentsUrl + ", commitsUrl="
                + commitsUrl + ", compareUrl=" + compareUrl + ", contentsUrl=" + contentsUrl + ", contributorsUrl="
                + contributorsUrl + ", deploymentsUrl=" + deploymentsUrl + ", downloadsUrl=" + downloadsUrl
                + ", eventsUrl=" + eventsUrl + ", forksUrl=" + forksUrl + ", gitCommitsUrl=" + gitCommitsUrl
                + ", gitRefsUrl=" + gitRefsUrl + ", gitTagsUrl=" + gitTagsUrl + ", gitUrl=" + gitUrl
                + ", issueCommentUrl=" + issueCommentUrl + ", issueEventsUrl=" + issueEventsUrl + ", issuesUrl="
                + issuesUrl + ", keysUrl=" + keysUrl + ", labelsUrl=" + labelsUrl + ", languagesUrl=" + languagesUrl
                + ", mergesUrl=" + mergesUrl + ", milestonesUrl=" + milestonesUrl + ", notificationsUrl="
                + notificationsUrl + ", pullsUrl=" + pullsUrl + ", releasesUrl=" + releasesUrl + ", sshUrl=" + sshUrl
                + ", stargazersUrl=" + stargazersUrl + ", statusesUrl=" + statusesUrl + ", subscribersUrl="
                + subscribersUrl + ", subscriptionUrl=" + subscriptionUrl + ", tagsUrl=" + tagsUrl + ", teamsUrl="
                + teamsUrl + ", treesUrl=" + treesUrl + ", cloneUrl=" + cloneUrl + ", mirrorUrl=" + mirrorUrl
                + ", hooksUrl=" + hooksUrl + ", svnUrl=" + svnUrl + ", homepage=" + homepage + ", language=" + language
                + ", forksCount=" + forksCount + ", stargazersCount=" + stargazersCount + ", watchersCount="
                + watchersCount + ", size=" + size + ", defaultBranch=" + defaultBranch + ", openIssuesCount="
                + openIssuesCount + ", isTemplate=" + isTemplate + ", topics=" + topics + ", hasIssues=" + hasIssues
                + ", hasProjects=" + hasProjects + ", hasWiki=" + hasWiki + ", hasPages=" + hasPages
                + ", hasDiscussions=" + hasDiscussions + ", hasPullRequests=" + hasPullRequests
                + ", pullRequestCreationPolicy=" + pullRequestCreationPolicy + ", archived=" + archived + ", disabled="
                + disabled + ", visibility=" + visibility + ", pushedAt=" + pushedAt + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt + ", allowRebaseMerge=" + allowRebaseMerge
                + ", tempCloneToken=<redacted>, allowSquashMerge=" + allowSquashMerge + ", allowAutoMerge="
                + allowAutoMerge + ", deleteBranchOnMerge=" + deleteBranchOnMerge + ", allowUpdateBranch="
                + allowUpdateBranch + ", squashMergeCommitTitle=" + squashMergeCommitTitle
                + ", squashMergeCommitMessage=" + squashMergeCommitMessage + ", mergeCommitTitle=" + mergeCommitTitle
                + ", mergeCommitMessage=" + mergeCommitMessage + ", allowMergeCommit=" + allowMergeCommit
                + ", allowForking=" + allowForking + ", webCommitSignoffRequired=" + webCommitSignoffRequired
                + ", openIssues=" + openIssues + ", watchers=" + watchers + ", starredAt=" + starredAt
                + ", anonymousAccessEnabled=" + anonymousAccessEnabled + ", codeSearchIndexStatus="
                + codeSearchIndexStatus + ", customProperties=" + customProperties + "]";
    }
}
