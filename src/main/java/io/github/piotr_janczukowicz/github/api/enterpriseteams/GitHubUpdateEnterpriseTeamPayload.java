package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubUpdateEnterpriseTeamPayload(
        @Nullable OptionalNull<String> name,
        @Nullable OptionalNull<String> description,
        @Nullable GitHubUpdateEnterpriseTeamSyncToOrganizations syncToOrganizations,
        @Nullable GitHubUpdateEnterpriseTeamOrganizationSelectionType organizationSelectionType,
        @Nullable OptionalNull<String> groupId,
        @Nullable GitHubUpdateEnterpriseTeamNotificationSetting notificationSetting) {}
