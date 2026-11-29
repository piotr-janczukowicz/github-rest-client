package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubCreateEnterpriseTeamPayload(
        String name,
        @Nullable OptionalNull<String> description,
        @Nullable GitHubCreateEnterpriseTeamSyncToOrganizations syncToOrganizations,
        @Nullable GitHubCreateEnterpriseTeamOrganizationSelectionType organizationSelectionType,
        @Nullable OptionalNull<String> groupId,
        @Nullable GitHubCreateEnterpriseTeamNotificationSetting notificationSetting) {
    public GitHubCreateEnterpriseTeamPayload {
        requireNonNull(name, "name");
    }
}
