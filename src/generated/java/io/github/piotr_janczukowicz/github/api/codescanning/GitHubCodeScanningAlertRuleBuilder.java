package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodeScanningAlertRuleBuilder {

    private String id;
    private String name;
    private GitHubCodeScanningAlertRuleSeverity severity;
    private GitHubCodeScanningAlertRuleSecuritySeverityLevel securitySeverityLevel;
    private String description;
    private String fullDescription;
    private List<String> tags;
    private String help;
    private String helpUri;

    private GitHubCodeScanningAlertRuleBuilder() {}

    public static GitHubCodeScanningAlertRuleBuilder builder() {
        return new GitHubCodeScanningAlertRuleBuilder();
    }

    public static GitHubCodeScanningAlertRuleBuilder builder(final GitHubCodeScanningAlertRule from) {
        return new GitHubCodeScanningAlertRuleBuilder()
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

    public GitHubCodeScanningAlertRuleBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder severity(final GitHubCodeScanningAlertRuleSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder securitySeverityLevel(final GitHubCodeScanningAlertRuleSecuritySeverityLevel securitySeverityLevel) {
        this.securitySeverityLevel = securitySeverityLevel;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder fullDescription(final String fullDescription) {
        this.fullDescription = fullDescription;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder tags(final List<String> tags) {
        this.tags = tags;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder help(final String help) {
        this.help = help;
        return this;
    }

    public GitHubCodeScanningAlertRuleBuilder helpUri(final String helpUri) {
        this.helpUri = helpUri;
        return this;
    }

    public GitHubCodeScanningAlertRule build() {
        return new GitHubCodeScanningAlertRule(id, name, severity, securitySeverityLevel, description, fullDescription, tags, help, helpUri);
    }
}
