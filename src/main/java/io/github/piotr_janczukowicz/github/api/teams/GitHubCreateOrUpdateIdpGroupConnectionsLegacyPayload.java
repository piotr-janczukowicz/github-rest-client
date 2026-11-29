package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
@Deprecated
public record GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload(
        List<GitHubCreateOrUpdateIdpGroupConnectionsLegacyGroup> groups,

        @Nullable Instant syncedAt) {
    public GitHubCreateOrUpdateIdpGroupConnectionsLegacyPayload {
        groups = ListUtils.copyOf(groups, "groups");
    }
}
