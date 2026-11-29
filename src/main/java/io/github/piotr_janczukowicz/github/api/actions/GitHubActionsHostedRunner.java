package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubActionsHostedRunner(
        long id,
        String name,
        @Nullable Long runnerGroupId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubActionsHostedRunnerPoolImage imageDetails,
        GitHubActionsHostedRunnerMachineSpec machineSizeDetails,
        GitHubHostedRunnerStatus status,
        String platform,
        @Nullable Integer maximumRunners,
        boolean publicIpEnabled,
        @Nullable List<GitHubPublicIp> publicIps,
        @Nullable Instant lastActiveOn,
        @Nullable Boolean imageGen) {
    public GitHubActionsHostedRunner {
        requireNonNull(name, "name");
        requireNonNull(machineSizeDetails, "machineSizeDetails");
        requireNonNull(status, "status");
        requireNonNull(platform, "platform");
    }
}
