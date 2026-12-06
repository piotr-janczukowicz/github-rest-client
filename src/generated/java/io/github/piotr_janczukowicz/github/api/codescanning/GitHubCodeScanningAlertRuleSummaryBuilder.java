package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningAlertRuleSummaryBuilder {

    private String id;
    private String name;
    private GitHubCodeScanningAlertRuleSummarySeverity severity;
    private GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel securitySeverityLevel;
    private String description;
    private String fullDescription;
    private List<String> tags;
    private String help;
    private String helpUri;

    private GitHubCodeScanningAlertRuleSummaryBuilder() {}

    public static GitHubCodeScanningAlertRuleSummaryBuilder builder() {
        return new GitHubCodeScanningAlertRuleSummaryBuilder();
    }

    public static GitHubCodeScanningAlertRuleSummaryBuilder builder(final GitHubCodeScanningAlertRuleSummary from) {
        return new GitHubCodeScanningAlertRuleSummaryBuilder()
                .id(from.id())
                .name(from.name())
                .severity(from.severity())
                .securitySeverityLevel(from.securitySeverityLevel())
                .description(from.description())
                .fullDescription(from.fullDescription())
                .tags(from.tags())
                .help(from.help())
                .helpUri(from.helpUri());
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder severity(final GitHubCodeScanningAlertRuleSummarySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder securitySeverityLevel(final GitHubCodeScanningAlertRuleSummarySecuritySeverityLevel securitySeverityLevel) {
        this.securitySeverityLevel = securitySeverityLevel;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder fullDescription(final String fullDescription) {
        this.fullDescription = fullDescription;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder help(final String help) {
        this.help = help;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummaryBuilder helpUri(final String helpUri) {
        this.helpUri = helpUri;
        return this;
    }

    public GitHubCodeScanningAlertRuleSummary build() {
        return new GitHubCodeScanningAlertRuleSummary(id, name, severity, securitySeverityLevel, description, fullDescription, tags, help, helpUri);
    }
}
