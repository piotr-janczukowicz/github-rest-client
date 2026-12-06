package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListSecretScanningAlertsFilterBuilder {

    private GitHubSecretScanningAlertState state;
    private String secretType;
    private String excludeSecretTypes;
    private String excludeProviders;
    private String providers;
    private String resolution;
    private String assignee;
    private GitHubSecretScanningAlertSort sort;
    private GitHubDirection direction;
    private String validity;
    private Boolean isPubliclyLeaked;
    private Boolean isMultiRepo;
    private Boolean hideSecret;
    private Boolean isBypassed;
    private String includedMetadata;
    private String ownerEmailHash;

    private GitHubListSecretScanningAlertsFilterBuilder() {}

    public static GitHubListSecretScanningAlertsFilterBuilder builder() {
        return new GitHubListSecretScanningAlertsFilterBuilder();
    }

    public static GitHubListSecretScanningAlertsFilterBuilder builder(final GitHubListSecretScanningAlertsFilter from) {
        return new GitHubListSecretScanningAlertsFilterBuilder()
                .state(from.state())
                .secretType(from.secretType())
                .excludeSecretTypes(from.excludeSecretTypes())
                .excludeProviders(from.excludeProviders())
                .providers(from.providers())
                .resolution(from.resolution())
                .assignee(from.assignee())
                .sort(from.sort())
                .direction(from.direction())
                .validity(from.validity())
                .isPubliclyLeaked(from.isPubliclyLeaked())
                .isMultiRepo(from.isMultiRepo())
                .hideSecret(from.hideSecret())
                .isBypassed(from.isBypassed())
                .includedMetadata(from.includedMetadata())
                .ownerEmailHash(from.ownerEmailHash());
    }

    public GitHubListSecretScanningAlertsFilterBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder excludeSecretTypes(final String excludeSecretTypes) {
        this.excludeSecretTypes = excludeSecretTypes;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder excludeProviders(final String excludeProviders) {
        this.excludeProviders = excludeProviders;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder providers(final String providers) {
        this.providers = providers;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder resolution(final String resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder sort(final GitHubSecretScanningAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder validity(final String validity) {
        this.validity = validity;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder isPubliclyLeaked(final Boolean isPubliclyLeaked) {
        this.isPubliclyLeaked = isPubliclyLeaked;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder isMultiRepo(final Boolean isMultiRepo) {
        this.isMultiRepo = isMultiRepo;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder hideSecret(final Boolean hideSecret) {
        this.hideSecret = hideSecret;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder isBypassed(final Boolean isBypassed) {
        this.isBypassed = isBypassed;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder includedMetadata(final String includedMetadata) {
        this.includedMetadata = includedMetadata;
        return this;
    }

    public GitHubListSecretScanningAlertsFilterBuilder ownerEmailHash(final String ownerEmailHash) {
        this.ownerEmailHash = ownerEmailHash;
        return this;
    }

    public GitHubListSecretScanningAlertsFilter build() {
        return new GitHubListSecretScanningAlertsFilter(state, secretType, excludeSecretTypes, excludeProviders, providers, resolution, assignee, sort, direction, validity, isPubliclyLeaked, isMultiRepo, hideSecret, isBypassed, includedMetadata, ownerEmailHash);
    }
}
