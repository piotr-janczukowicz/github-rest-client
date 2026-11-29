package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTeamSimple(
        long id,
        String nodeId,
        String url,
        String membersUrl,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String permission,
        @Nullable String privacy,
        @Nullable String notificationSetting,
        String htmlUrl,
        String repositoriesUrl,
        String slug,
        @Nullable String ldapDn,
        GitHubTeamOwnershipType type,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId) {
    public GitHubTeamSimple {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(name, "name");
        requireNonNull(permission, "permission");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(repositoriesUrl, "repositoriesUrl");
        requireNonNull(slug, "slug");
        requireNonNull(type, "type");
    }
}
