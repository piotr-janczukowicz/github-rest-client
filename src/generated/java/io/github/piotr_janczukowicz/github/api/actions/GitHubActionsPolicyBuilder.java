package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleEnforcement;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubActionsPolicyBuilder {

    private long id;
    private String name;
    private GitHubActionsPolicyTarget target;
    private GitHubActionsPolicySourceType sourceType;
    private String source;
    private GitHubRepositoryRuleEnforcement enforcement;
    private GitHubActionsPolicyConditions conditions;
    private List<GitHubActionsRule> rules;
    private String nodeId;
    private GitHubActionsPolicyLinks links;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubActionsPolicyBuilder() {}

    public static GitHubActionsPolicyBuilder builder() {
        return new GitHubActionsPolicyBuilder();
    }

    public static GitHubActionsPolicyBuilder builder(final GitHubActionsPolicy from) {
        return new GitHubActionsPolicyBuilder()
                .id(from.id())
                .name(from.name())
                .target(from.target())
                .sourceType(from.sourceType())
                .source(from.source())
                .enforcement(from.enforcement())
                .conditions(from.conditions())
                .rules(from.rules())
                .nodeId(from.nodeId())
                .links(from.links())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubActionsPolicyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsPolicyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubActionsPolicyBuilder target(final GitHubActionsPolicyTarget target) {
        this.target = target;
        return this;
    }

    public GitHubActionsPolicyBuilder sourceType(final GitHubActionsPolicySourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubActionsPolicyBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubActionsPolicyBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubActionsPolicyBuilder conditions(final GitHubActionsPolicyConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubActionsPolicyBuilder rules(final List<GitHubActionsRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubActionsPolicyBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubActionsPolicyBuilder links(final GitHubActionsPolicyLinks links) {
        this.links = links;
        return this;
    }

    public GitHubActionsPolicyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubActionsPolicyBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubActionsPolicy build() {
        return new GitHubActionsPolicy(id, name, target, sourceType, source, enforcement, conditions, rules, nodeId, links, createdAt, updatedAt);
    }
}
