package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeQualityFindingRuleBuilder {

    private String id;
    private String title;
    private String description;
    private String help;
    private GitHubCodeQualityFindingRuleSeverity severity;
    private GitHubCodeQualityFindingRuleCategory category;

    private GitHubCodeQualityFindingRuleBuilder() {}

    public static GitHubCodeQualityFindingRuleBuilder builder() {
        return new GitHubCodeQualityFindingRuleBuilder();
    }

    public static GitHubCodeQualityFindingRuleBuilder builder(final GitHubCodeQualityFindingRule from) {
        return new GitHubCodeQualityFindingRuleBuilder()
                .id(from.id())
                .title(from.title())
                .description(from.description())
                .help(from.help())
                .severity(from.severity())
                .category(from.category());
    }

    public GitHubCodeQualityFindingRuleBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCodeQualityFindingRuleBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCodeQualityFindingRuleBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCodeQualityFindingRuleBuilder help(final String help) {
        this.help = help;
        return this;
    }

    public GitHubCodeQualityFindingRuleBuilder severity(final GitHubCodeQualityFindingRuleSeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubCodeQualityFindingRuleBuilder category(final GitHubCodeQualityFindingRuleCategory category) {
        this.category = category;
        return this;
    }

    public GitHubCodeQualityFindingRule build() {
        return new GitHubCodeQualityFindingRule(id, title, description, help, severity, category);
    }
}
