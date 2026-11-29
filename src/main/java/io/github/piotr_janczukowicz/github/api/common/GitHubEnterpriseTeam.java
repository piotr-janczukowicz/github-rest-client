package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubEnterpriseTeam(
        long id,
        String name,
        @Nullable String description,
        String slug,
        String url,
        @Nullable String syncToOrganizations,
        @Nullable String organizationSelectionType,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String groupId,
        @Nullable String groupName,
        String htmlUrl,
        String membersUrl,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubEnterpriseTeamNotificationSetting notificationSetting)
        implements GitHubCopilotAssigningTeam {
    public GitHubEnterpriseTeam {
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
