package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateTeamPayload(
        String name,
        @Nullable String description,
        @Nullable List<String> maintainers,
        @Nullable List<String> repoNames,
        @Nullable GitHubTeamPrivacy privacy,
        @Nullable GitHubTeamNotificationSetting notificationSetting,
        @Nullable Long parentTeamId,
        @Nullable String parentTeamSlug,
        @Nullable String ldapDn) {
    public GitHubCreateTeamPayload {
        requireNonNull(name, "name");
        maintainers = ListUtils.copy(maintainers);
        repoNames = ListUtils.copy(repoNames);
    }
}
