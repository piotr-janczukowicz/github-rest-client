package io.github.piotr_janczukowicz.github.api.copilot;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotOrganizationSeatBreakdown(
        @Nullable Integer total,
        @Nullable Integer addedThisCycle,
        @Nullable Integer pendingCancellation,
        @Nullable Integer pendingInvitation,
        @Nullable Integer activeThisCycle,
        @Nullable Integer inactiveThisCycle) {}
