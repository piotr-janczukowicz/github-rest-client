package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertGist;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubPublicMonitoringAlert(
        int number,
        String url,
        @Nullable String secretType,
        @Nullable String secretTypeDisplayName,
        @Nullable GitHubPublicMonitoringAlertValidity validity,
        @Nullable Instant createdAt,
        @Nullable GitHubSecretScanningAlertState state,
        @Nullable GitHubPublicMonitoringAlertResolution resolution,
        @Nullable GitHubSimpleUser resolvedBy,
        @Nullable Instant resolvedAt,
        @Nullable String resolutionComment,
        @Nullable String secret,
        @Nullable GitHubPublicMonitoringAlertRepository repository,
        @Nullable GitHubPublicMonitoringAlertGist gist,
        @Nullable GitHubPublicMonitoringAlertAttribution attribution) {
    public GitHubPublicMonitoringAlert {
        requireAtLeast(number, 1, "number");
        requireNonNull(url, "url");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubPublicMonitoringAlert[number=" + number + ", url=" + url + ", secretType=" + secretType
                + ", secretTypeDisplayName=" + secretTypeDisplayName + ", validity=" + validity + ", createdAt="
                + createdAt + ", state=" + state + ", resolution=" + resolution + ", resolvedBy=" + resolvedBy
                + ", resolvedAt=" + resolvedAt + ", resolutionComment=" + resolutionComment
                + ", secret=<redacted>, repository=" + repository + ", gist=" + gist + ", attribution=" + attribution
                + "]";
    }
}
