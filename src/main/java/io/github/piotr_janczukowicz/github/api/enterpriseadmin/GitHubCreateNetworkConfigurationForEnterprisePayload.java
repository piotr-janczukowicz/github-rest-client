package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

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
public record GitHubCreateNetworkConfigurationForEnterprisePayload(
        String name,
        @Nullable GitHubCreateNetworkConfigurationForEnterpriseComputeService computeService,
        List<String> networkSettingsIds,
        @Nullable List<String> failoverNetworkSettingsIds,
        @Nullable Boolean failoverNetworkEnabled) {
    private static final String PARAM_NAME = "name";

    public GitHubCreateNetworkConfigurationForEnterprisePayload {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 100, PARAM_NAME);
        networkSettingsIds = ListUtils.copyOf(
                requireSizeBetween(networkSettingsIds, 1, 1, "networkSettingsIds"), "networkSettingsIds");
        failoverNetworkSettingsIds =
                ListUtils.copy(requireSizeAtMost(failoverNetworkSettingsIds, 1, "failoverNetworkSettingsIds"));
    }
}
