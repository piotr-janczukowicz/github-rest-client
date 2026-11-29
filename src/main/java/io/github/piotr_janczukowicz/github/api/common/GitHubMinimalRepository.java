package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubMinimalRepository(
        long id,
        String nodeId,
        String name,
        String fullName,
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
        @Nullable String gitUrl,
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
        @Nullable String sshUrl,
        String stargazersUrl,
        String statusesUrl,
        String subscribersUrl,
        String subscriptionUrl,
        String tagsUrl,
        String teamsUrl,
        String treesUrl,
        @Nullable String cloneUrl,
        @Nullable String mirrorUrl,
        String hooksUrl,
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
        @Nullable String visibility,
        @Nullable Instant pushedAt,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitHubRepositoryPermissions permissions,
        @Nullable String roleName,
        @Nullable String tempCloneToken,
        @Nullable Boolean deleteBranchOnMerge,
        @Nullable Integer subscribersCount,
        @Nullable Integer networkCount,
        @Nullable GitHubCodeOfConduct codeOfConduct,
        @Nullable GitHubMinimalRepositoryLicense license,
        @Nullable Integer forks,
        @Nullable Integer openIssues,
        @Nullable Integer watchers,
        @Nullable Boolean allowForking,
        @Nullable Boolean webCommitSignoffRequired,
        @Nullable GitHubSecurityAndAnalysis securityAndAnalysis,
        @Nullable Map<String, Object> customProperties) {
    public GitHubMinimalRepository {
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
        requireNonNull(stargazersUrl, "stargazersUrl");
        requireNonNull(statusesUrl, "statusesUrl");
        requireNonNull(subscribersUrl, "subscribersUrl");
        requireNonNull(subscriptionUrl, "subscriptionUrl");
        requireNonNull(tagsUrl, "tagsUrl");
        requireNonNull(teamsUrl, "teamsUrl");
        requireNonNull(treesUrl, "treesUrl");
        requireNonNull(hooksUrl, "hooksUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempCloneToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubMinimalRepository[id=" + id + ", nodeId=" + nodeId + ", name=" + name + ", fullName=" + fullName
                + ", owner=" + owner + ", isPrivate=" + isPrivate + ", htmlUrl=" + htmlUrl + ", description="
                + description + ", fork=" + fork + ", url=" + url + ", archiveUrl=" + archiveUrl + ", assigneesUrl="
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
                + pushedAt + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", permissions=" + permissions
                + ", roleName=" + roleName + ", tempCloneToken=<redacted>, deleteBranchOnMerge=" + deleteBranchOnMerge
                + ", subscribersCount=" + subscribersCount + ", networkCount=" + networkCount + ", codeOfConduct="
                + codeOfConduct + ", license=" + license + ", forks=" + forks + ", openIssues=" + openIssues
                + ", watchers=" + watchers + ", allowForking=" + allowForking + ", webCommitSignoffRequired="
                + webCommitSignoffRequired + ", securityAndAnalysis=" + securityAndAnalysis + ", customProperties="
                + customProperties + "]";
    }
}
