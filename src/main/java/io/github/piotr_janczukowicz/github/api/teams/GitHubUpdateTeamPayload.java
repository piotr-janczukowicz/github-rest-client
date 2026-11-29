package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateTeamPayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable GitHubTeamPrivacy privacy,
        @Nullable GitHubTeamNotificationSetting notificationSetting,
        @Nullable GitHubTeamLegacyPermission permission,
        @Nullable OptionalNull<Long> parentTeamId,
        @Nullable OptionalNull<String> parentTeamSlug) {}
