package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLdapMappingUser(
        @Nullable String ldapDn,
        String login,
        long id,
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
        String type,
        boolean siteAdmin,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String company,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String blog,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String location,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String email,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Boolean hireable,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String bio,
        @Nullable String twitterUsername,
        int publicRepos,
        int publicGists,
        int followers,
        int following,
        Instant createdAt,
        Instant updatedAt,
        int privateGists,
        int totalPrivateRepos,
        int ownedPrivateRepos,
        int diskUsage,
        int collaborators,
        boolean twoFactorAuthentication,
        @Nullable GitHubLdapMappingUserPlan plan,
        @Nullable Instant suspendedAt,
        @Nullable Boolean businessPlus,
        @Nullable String userViewType) {
    public GitHubLdapMappingUser {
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
