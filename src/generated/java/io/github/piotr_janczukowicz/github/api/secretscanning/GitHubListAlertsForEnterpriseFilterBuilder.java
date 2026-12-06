package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListAlertsForEnterpriseFilterBuilder {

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

    private GitHubListAlertsForEnterpriseFilterBuilder() {}

    public static GitHubListAlertsForEnterpriseFilterBuilder builder() {
        return new GitHubListAlertsForEnterpriseFilterBuilder();
    }

    public static GitHubListAlertsForEnterpriseFilterBuilder builder(final GitHubListAlertsForEnterpriseFilter from) {
        return new GitHubListAlertsForEnterpriseFilterBuilder()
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

    public GitHubListAlertsForEnterpriseFilterBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder excludeSecretTypes(final String excludeSecretTypes) {
        this.excludeSecretTypes = excludeSecretTypes;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder excludeProviders(final String excludeProviders) {
        this.excludeProviders = excludeProviders;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder providers(final String providers) {
        this.providers = providers;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder resolution(final String resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder assignee(final String assignee) {
        this.assignee = assignee;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder sort(final GitHubSecretScanningAlertSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder validity(final String validity) {
        this.validity = validity;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder isPubliclyLeaked(final Boolean isPubliclyLeaked) {
        this.isPubliclyLeaked = isPubliclyLeaked;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder isMultiRepo(final Boolean isMultiRepo) {
        this.isMultiRepo = isMultiRepo;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder hideSecret(final Boolean hideSecret) {
        this.hideSecret = hideSecret;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder isBypassed(final Boolean isBypassed) {
        this.isBypassed = isBypassed;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder includedMetadata(final String includedMetadata) {
        this.includedMetadata = includedMetadata;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilterBuilder ownerEmailHash(final String ownerEmailHash) {
        this.ownerEmailHash = ownerEmailHash;
        return this;
    }

    public GitHubListAlertsForEnterpriseFilter build() {
        return new GitHubListAlertsForEnterpriseFilter(state, secretType, excludeSecretTypes, excludeProviders, providers, resolution, assignee, sort, direction, validity, isPubliclyLeaked, isMultiRepo, hideSecret, isBypassed, includedMetadata, ownerEmailHash);
    }
}
