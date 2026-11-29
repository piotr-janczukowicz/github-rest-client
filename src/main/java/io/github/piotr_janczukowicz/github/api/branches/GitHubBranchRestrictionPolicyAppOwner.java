package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubBranchRestrictionPolicyAppOwner(
        @Nullable String login,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable String reposUrl,
        @Nullable String eventsUrl,
        @Nullable String hooksUrl,
        @Nullable String issuesUrl,
        @Nullable String membersUrl,
        @Nullable String publicMembersUrl,
        @Nullable String avatarUrl,
        @Nullable String description,
        @Nullable String gravatarId,
        @Nullable String htmlUrl,
        @Nullable String followersUrl,
        @Nullable String followingUrl,
        @Nullable String gistsUrl,
        @Nullable String starredUrl,
        @Nullable String subscriptionsUrl,
        @Nullable String organizationsUrl,
        @Nullable String receivedEventsUrl,
        @Nullable String type,
        @Nullable Boolean siteAdmin,
        @Nullable String userViewType) {}
