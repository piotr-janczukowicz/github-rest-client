package io.github.piotr_janczukowicz.github.api.campaigns;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonEmpty;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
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
public record GitHubCreateCampaignPayload(
        String name,
        String description,
        @Nullable List<String> managers,
        @Nullable List<String> teamManagers,
        Instant endsAt,
        @Nullable OptionalNull<String> contactLink,
        @Nullable OptionalNull<List<GitHubCreateCampaignCodeScanningAlert>> codeScanningAlerts,
        @Nullable OptionalNull<List<GitHubCreateCampaignSecretScanningAlert>> secretScanningAlerts,
        @Nullable Boolean generateIssues) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_DESCRIPTION = "description";

    public GitHubCreateCampaignPayload {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 50, PARAM_NAME);
        requireNonNull(description, PARAM_DESCRIPTION);
        requireMaxLength(requireMinLength(description, 1, PARAM_DESCRIPTION), 255, PARAM_DESCRIPTION);
        managers = ListUtils.copy(requireSizeAtMost(managers, 10, "managers"));
        teamManagers = ListUtils.copy(requireSizeAtMost(teamManagers, 10, "teamManagers"));
        requireNonNull(endsAt, "endsAt");
        if (codeScanningAlerts != null && codeScanningAlerts.value() != null) {
            codeScanningAlerts = OptionalNull.of(ListUtils.copyOf(
                    requireNonEmpty(codeScanningAlerts.value(), "codeScanningAlerts"), "codeScanningAlerts"));
        }
        if (secretScanningAlerts != null && secretScanningAlerts.value() != null) {
            secretScanningAlerts = OptionalNull.of(ListUtils.copyOf(
                    requireNonEmpty(secretScanningAlerts.value(), "secretScanningAlerts"), "secretScanningAlerts"));
        }
        if ((codeScanningAlerts == null && secretScanningAlerts == null)
                || (codeScanningAlerts != null && secretScanningAlerts != null)) {
            throw new IllegalArgumentException("exactly one of codeScanningAlerts or secretScanningAlerts is required");
        }
    }
}
