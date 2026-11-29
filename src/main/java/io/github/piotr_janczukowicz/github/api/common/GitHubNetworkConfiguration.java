package io.github.piotr_janczukowicz.github.api.common;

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
public record GitHubNetworkConfiguration(
        String id,
        String name,
        @Nullable GitHubNetworkConfigurationComputeService computeService,
        @Nullable List<String> networkSettingsIds,
        @Nullable List<String> failoverNetworkSettingsIds,
        @Nullable Boolean failoverNetworkEnabled,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant createdOn) {
    public GitHubNetworkConfiguration {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
    }
}
