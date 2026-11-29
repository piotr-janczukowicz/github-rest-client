package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubNetworkSettings(
        String id, @Nullable String networkConfigurationId, String name, String subnetId, String region) {
    public GitHubNetworkSettings {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
        requireNonNull(subnetId, "subnetId");
        requireNonNull(region, "region");
    }
}
