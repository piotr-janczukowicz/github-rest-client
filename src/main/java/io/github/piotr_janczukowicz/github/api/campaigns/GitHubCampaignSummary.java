package io.github.piotr_janczukowicz.github.api.campaigns;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCampaignSummary(
        int number,
        Instant createdAt,
        Instant updatedAt,
        @Nullable String name,
        String description,
        List<GitHubSimpleUser> managers,
        @Nullable List<GitHubTeam> teamManagers,
        @Nullable Instant publishedAt,
        Instant endsAt,
        @Nullable Instant closedAt,
        GitHubCampaignState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String contactLink,
        @Nullable GitHubCampaignSummaryAlertStats alertStats) {
    public GitHubCampaignSummary {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(description, "description");
        requireNonNull(managers, "managers");
        requireNonNull(endsAt, "endsAt");
        requireNonNull(state, "state");
    }
}
