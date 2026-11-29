package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubOrganizationSimple(
        String login,
        long id,
        String nodeId,
        String url,
        String reposUrl,
        String eventsUrl,
        String hooksUrl,
        String issuesUrl,
        String membersUrl,
        String publicMembersUrl,
        String avatarUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description)
        implements GitHubCopilotSpaceOwner {
    public GitHubOrganizationSimple {
        requireNonNull(login, "login");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(reposUrl, "reposUrl");
        requireNonNull(eventsUrl, "eventsUrl");
        requireNonNull(hooksUrl, "hooksUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(publicMembersUrl, "publicMembersUrl");
        requireNonNull(avatarUrl, "avatarUrl");
    }
}
