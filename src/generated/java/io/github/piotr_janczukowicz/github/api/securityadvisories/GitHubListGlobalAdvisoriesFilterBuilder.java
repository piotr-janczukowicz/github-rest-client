package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import java.util.List;

@Generated
public final class GitHubListGlobalAdvisoriesFilterBuilder {

    private String ghsaId;
    private GitHubGlobalAdvisoryType type;
    private String cveId;
    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private GitHubListGlobalAdvisoriesSeverity severity;
    private List<String> cwes;
    private Boolean isWithdrawn;
    private List<String> affects;
    private String published;
    private String updated;
    private String modified;
    private String epssPercentage;
    private String epssPercentile;
    private GitHubDirection direction;
    private GitHubGlobalAdvisoriesSort sort;

    private GitHubListGlobalAdvisoriesFilterBuilder() {}

    public static GitHubListGlobalAdvisoriesFilterBuilder builder() {
        return new GitHubListGlobalAdvisoriesFilterBuilder();
    }

    public static GitHubListGlobalAdvisoriesFilterBuilder builder(final GitHubListGlobalAdvisoriesFilter from) {
        return new GitHubListGlobalAdvisoriesFilterBuilder()
                .ghsaId(from.ghsaId())
                .type(from.type())
                .cveId(from.cveId())
                .ecosystem(from.ecosystem())
                .severity(from.severity())
                .cwes(from.cwes())
                .isWithdrawn(from.isWithdrawn())
                .affects(from.affects())
                .published(from.published())
                .updated(from.updated())
                .modified(from.modified())
                .epssPercentage(from.epssPercentage())
                .epssPercentile(from.epssPercentile())
                .direction(from.direction())
                .sort(from.sort());
    }

    public GitHubListGlobalAdvisoriesFilterBuilder ghsaId(final String ghsaId) {
        this.ghsaId = ghsaId;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder type(final GitHubGlobalAdvisoryType type) {
        this.type = type;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder cveId(final String cveId) {
        this.cveId = cveId;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder severity(final GitHubListGlobalAdvisoriesSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder cwes(final List<String> cwes) {
        this.cwes = cwes;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder isWithdrawn(final Boolean isWithdrawn) {
        this.isWithdrawn = isWithdrawn;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder affects(final List<String> affects) {
        this.affects = affects;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder published(final String published) {
        this.published = published;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder updated(final String updated) {
        this.updated = updated;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder modified(final String modified) {
        this.modified = modified;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder epssPercentage(final String epssPercentage) {
        this.epssPercentage = epssPercentage;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder epssPercentile(final String epssPercentile) {
        this.epssPercentile = epssPercentile;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder direction(final GitHubDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilterBuilder sort(final GitHubGlobalAdvisoriesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitHubListGlobalAdvisoriesFilter build() {
        return new GitHubListGlobalAdvisoriesFilter(ghsaId, type, cveId, ecosystem, severity, cwes, isWithdrawn, affects, published, updated, modified, epssPercentage, epssPercentile, direction, sort);
    }
}
