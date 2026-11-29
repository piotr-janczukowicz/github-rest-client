package io.github.piotr_janczukowicz.github.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserType;
import io.github.piotr_janczukowicz.github.api.common.GitHubUserViewType;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUserSearchResultItem(
        String login,
        long id,
        String nodeId,
        String avatarUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String gravatarId,
        String url,
        String htmlUrl,
        String followersUrl,
        String subscriptionsUrl,
        String organizationsUrl,
        String reposUrl,
        String receivedEventsUrl,
        GitHubUserType type,
        double score,
        String followingUrl,
        String gistsUrl,
        String starredUrl,
        String eventsUrl,
        @Nullable Integer publicRepos,
        @Nullable Integer publicGists,
        @Nullable Integer followers,
        @Nullable Integer following,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String name,
        @Nullable String bio,
        @Nullable String email,
        @Nullable String location,
        boolean siteAdmin,
        @Nullable Boolean hireable,
        @Nullable List<GitHubSearchTextMatchItem> textMatches,
        @Nullable String blog,
        @Nullable String company,
        @Nullable Instant suspendedAt,
        @Nullable GitHubUserViewType userViewType) {
    public GitHubUserSearchResultItem {
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(avatarUrl, "avatarUrl");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(followersUrl, "followersUrl");
        requireNonNull(subscriptionsUrl, "subscriptionsUrl");
        requireNonNull(organizationsUrl, "organizationsUrl");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(receivedEventsUrl, "receivedEventsUrl");
        requireNonNull(type, "type");
        requireNonNull(followingUrl, "followingUrl");
        requireNonNull(gistsUrl, "gistsUrl");
        requireNonNull(starredUrl, "starredUrl");
        requireNonNull(eventsUrl, "eventsUrl");
    }
}
