package io.github.piotr_janczukowicz.github.api.secretscanning;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationSecretScanningAlert(
        @Nullable Integer number,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String locationsUrl,
        @Nullable GitHubSecretScanningAlertState state,
        @Nullable GitHubSecretScanningAlertResolution resolution,
        @Nullable Instant resolvedAt,
        @Nullable GitHubSimpleUser resolvedBy,
        @Nullable String secretType,
        @Nullable String secretTypeDisplayName,
        @Nullable String provider,
        @Nullable String providerSlug,
        @Nullable String secret,
        @Nullable GitHubSimpleRepository repository,
        @Nullable Boolean pushProtectionBypassed,
        @Nullable GitHubSimpleUser pushProtectionBypassedBy,
        @Nullable Instant pushProtectionBypassedAt,
        @Nullable GitHubSimpleUser pushProtectionBypassRequestReviewer,
        @Nullable String pushProtectionBypassRequestReviewerComment,
        @Nullable String pushProtectionBypassRequestComment,
        @Nullable String pushProtectionBypassRequestHtmlUrl,
        @Nullable String resolutionComment,
        @Nullable GitHubSecretScanningAlertValidity validity,
        @Nullable Boolean publiclyLeaked,
        @Nullable Boolean multiRepo,
        @Nullable Boolean isBase64Encoded,
        @Nullable GitHubSecretScanningFirstDetectedLocation firstLocationDetected,
        @Nullable Boolean hasMoreLocations,
        @Nullable GitHubSimpleUser assignedTo,
        @Nullable String closureRequestComment,
        @Nullable String closureRequestReviewerComment,
        @Nullable GitHubSimpleUser closureRequestReviewer) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secret} redacted
     */
    @Override
    public String toString() {
        return "GitHubOrganizationSecretScanningAlert[number=" + number + ", createdAt=" + createdAt + ", updatedAt="
                + updatedAt + ", url=" + url + ", htmlUrl=" + htmlUrl + ", locationsUrl=" + locationsUrl + ", state="
                + state + ", resolution=" + resolution + ", resolvedAt=" + resolvedAt + ", resolvedBy=" + resolvedBy
                + ", secretType=" + secretType + ", secretTypeDisplayName=" + secretTypeDisplayName + ", provider="
                + provider + ", providerSlug=" + providerSlug + ", secret=<redacted>, repository=" + repository
                + ", pushProtectionBypassed=" + pushProtectionBypassed + ", pushProtectionBypassedBy="
                + pushProtectionBypassedBy + ", pushProtectionBypassedAt=" + pushProtectionBypassedAt
                + ", pushProtectionBypassRequestReviewer=" + pushProtectionBypassRequestReviewer
                + ", pushProtectionBypassRequestReviewerComment=" + pushProtectionBypassRequestReviewerComment
                + ", pushProtectionBypassRequestComment=" + pushProtectionBypassRequestComment
                + ", pushProtectionBypassRequestHtmlUrl=" + pushProtectionBypassRequestHtmlUrl + ", resolutionComment="
                + resolutionComment + ", validity=" + validity + ", publiclyLeaked=" + publiclyLeaked + ", multiRepo="
                + multiRepo + ", isBase64Encoded=" + isBase64Encoded + ", firstLocationDetected="
                + firstLocationDetected + ", hasMoreLocations=" + hasMoreLocations + ", assignedTo=" + assignedTo
                + ", closureRequestComment=" + closureRequestComment + ", closureRequestReviewerComment="
                + closureRequestReviewerComment + ", closureRequestReviewer=" + closureRequestReviewer + "]";
    }
}
