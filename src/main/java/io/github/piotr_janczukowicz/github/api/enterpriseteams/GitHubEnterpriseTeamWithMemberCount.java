package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubEnterpriseTeamWithMemberCount(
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
        int membersCount,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubEnterpriseTeamWithMemberCountNotificationSetting notificationSetting) {
    public GitHubEnterpriseTeamWithMemberCount {
        requireNonNull(name, "name");
        requireNonNull(slug, "slug");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(membersUrl, "membersUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
