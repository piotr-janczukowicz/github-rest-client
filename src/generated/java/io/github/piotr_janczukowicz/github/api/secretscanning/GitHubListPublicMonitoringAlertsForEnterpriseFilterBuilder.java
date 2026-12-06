package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;

@Generated
public final class GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder {

    private GitHubDirection direction;
    private String repository;
    private String secretAuthor;
    private String secretType;
    private GitHubListPublicMonitoringAlertsForEnterpriseAttribution attribution;
    private String validity;

    private GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder() {}

    public static GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder builder() {
        return new GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder();
    }

    public static GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder builder(final GitHubListPublicMonitoringAlertsForEnterpriseFilter from) {
        return new GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder()
                .direction(from.direction())
                .repository(from.repository())
                .secretAuthor(from.secretAuthor())
                .secretType(from.secretType())
                .attribution(from.attribution())
                .validity(from.validity());
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder repository(final String repository) {
        this.repository = repository;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder secretAuthor(final String secretAuthor) {
        this.secretAuthor = secretAuthor;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder attribution(final GitHubListPublicMonitoringAlertsForEnterpriseAttribution attribution) {
        this.attribution = attribution;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilterBuilder validity(final String validity) {
        this.validity = validity;
        return this;
    }

    public GitHubListPublicMonitoringAlertsForEnterpriseFilter build() {
        return new GitHubListPublicMonitoringAlertsForEnterpriseFilter(direction, repository, secretAuthor, secretType, attribution, validity);
    }
}
