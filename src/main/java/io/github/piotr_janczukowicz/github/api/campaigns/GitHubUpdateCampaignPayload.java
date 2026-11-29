package io.github.piotr_janczukowicz.github.api.campaigns;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubUpdateCampaignPayload(
        @Nullable String name,
        @Nullable String description,
        @Nullable List<String> managers,
        @Nullable List<String> teamManagers,
        @Nullable Instant endsAt,
        @Nullable OptionalNull<String> contactLink,
        @Nullable GitHubCampaignState state) {
    public GitHubUpdateCampaignPayload {
        requireMaxLength(requireMinLength(name, 1, "name"), 50, "name");
        requireMaxLength(requireMinLength(description, 1, "description"), 255, "description");
        managers = ListUtils.copy(requireSizeAtMost(managers, 10, "managers"));
        teamManagers = ListUtils.copy(requireSizeAtMost(teamManagers, 10, "teamManagers"));
    }
}
