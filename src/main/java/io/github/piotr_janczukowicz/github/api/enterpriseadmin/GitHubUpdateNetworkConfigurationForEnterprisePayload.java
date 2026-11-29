package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubUpdateNetworkConfigurationForEnterprisePayload(
        @Nullable String name,
        @Nullable GitHubUpdateNetworkConfigurationForEnterpriseComputeService computeService,
        @Nullable List<String> networkSettingsIds,
        @Nullable List<String> failoverNetworkSettingsIds,
        @Nullable Boolean failoverNetworkEnabled) {
    public GitHubUpdateNetworkConfigurationForEnterprisePayload {
        requireMaxLength(requireMinLength(name, 1, "name"), 100, "name");
        networkSettingsIds = ListUtils.copy(requireSizeAtMost(networkSettingsIds, 1, "networkSettingsIds"));
        failoverNetworkSettingsIds =
                ListUtils.copy(requireSizeAtMost(failoverNetworkSettingsIds, 1, "failoverNetworkSettingsIds"));
    }
}
