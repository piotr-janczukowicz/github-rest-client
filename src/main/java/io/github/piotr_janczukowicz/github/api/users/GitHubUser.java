package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubUser(
        String login,
        long id,
        @Nullable GitHubUserViewType userViewType,
        String nodeId,
        String avatarUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gravatarId,
        String url,
        String htmlUrl,
        String followersUrl,
        String followingUrl,
        String gistsUrl,
        String starredUrl,
        String subscriptionsUrl,
        String organizationsUrl,
        String reposUrl,
        String eventsUrl,
        String receivedEventsUrl,
        GitHubUserType type,
        boolean siteAdmin,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String company,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String blog,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String location,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String email,
        @Nullable String notificationEmail,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean hireable,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String bio,
        @Nullable String twitterUsername,
        int publicRepos,
        int publicGists,
        int followers,
        int following,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubPlan plan,
        @Nullable Integer privateGists,
        @Nullable Integer totalPrivateRepos,
        @Nullable Integer ownedPrivateRepos,
        @Nullable Integer diskUsage,
        @Nullable Integer collaborators)
        implements GitHubUserView {
    public GitHubUser {
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(followersUrl, "followersUrl");
        requireNonNull(followingUrl, "followingUrl");
        requireNonNull(gistsUrl, "gistsUrl");
        requireNonNull(starredUrl, "starredUrl");
        requireNonNull(subscriptionsUrl, "subscriptionsUrl");
        requireNonNull(organizationsUrl, "organizationsUrl");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(receivedEventsUrl, "receivedEventsUrl");
        requireNonNull(type, "type");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
