package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubContributor(
        @Nullable String login,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String avatarUrl,
        @Nullable String gravatarId,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String followersUrl,
        @Nullable String followingUrl,
        @Nullable String gistsUrl,
        @Nullable String starredUrl,
        @Nullable String subscriptionsUrl,
        @Nullable String organizationsUrl,
        @Nullable String reposUrl,
        @Nullable String eventsUrl,
        @Nullable String receivedEventsUrl,
        String type,
        @Nullable Boolean siteAdmin,
        int contributions,
        @Nullable String email,
        @Nullable String name,
        @Nullable String userViewType) {
    public GitHubContributor {
        requireNonNull(type, "type");
    }
}
