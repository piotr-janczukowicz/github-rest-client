package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubRepositoryRulesetBuilder {

    private long id;
    private String name;
    private GitHubRepositoryRulesetTarget target;
    private GitHubRulesetSourceType sourceType;
    private String source;
    private GitHubRepositoryRuleEnforcement enforcement;
    private List<GitHubRepositoryRulesetBypassActor> bypassActors;
    private GitHubRepositoryRulesetCurrentUserCanBypass currentUserCanBypass;
    private String nodeId;
    private GitHubRepositoryRulesetLinks links;
    private GitHubRepositoryRulesetAnyOfConditions conditions;
    private List<GitHubRepositoryRule> rules;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubRepositoryRulesetBuilder() {}

    public static GitHubRepositoryRulesetBuilder builder() {
        return new GitHubRepositoryRulesetBuilder();
    }

    public static GitHubRepositoryRulesetBuilder builder(final GitHubRepositoryRuleset from) {
        return new GitHubRepositoryRulesetBuilder()
                .id(from.id())
                .name(from.name())
                .target(from.target())
                .sourceType(from.sourceType())
                .source(from.source())
                .enforcement(from.enforcement())
                .bypassActors(from.bypassActors())
                .currentUserCanBypass(from.currentUserCanBypass())
                .nodeId(from.nodeId())
                .links(from.links())
                .conditions(from.conditions())
                .rules(from.rules())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubRepositoryRulesetBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRepositoryRulesetBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryRulesetBuilder target(final GitHubRepositoryRulesetTarget target) {
        this.target = target;
        return this;
    }

    public GitHubRepositoryRulesetBuilder sourceType(final GitHubRulesetSourceType sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitHubRepositoryRulesetBuilder source(final String source) {
        this.source = source;
        return this;
    }

    public GitHubRepositoryRulesetBuilder enforcement(final GitHubRepositoryRuleEnforcement enforcement) {
        this.enforcement = enforcement;
        return this;
    }

    public GitHubRepositoryRulesetBuilder bypassActors(final List<GitHubRepositoryRulesetBypassActor> bypassActors) {
        this.bypassActors = bypassActors;
        return this;
    }

    public GitHubRepositoryRulesetBuilder currentUserCanBypass(final GitHubRepositoryRulesetCurrentUserCanBypass currentUserCanBypass) {
        this.currentUserCanBypass = currentUserCanBypass;
        return this;
    }

    public GitHubRepositoryRulesetBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubRepositoryRulesetBuilder links(final GitHubRepositoryRulesetLinks links) {
        this.links = links;
        return this;
    }

    public GitHubRepositoryRulesetBuilder conditions(final GitHubRepositoryRulesetAnyOfConditions conditions) {
        this.conditions = conditions;
        return this;
    }

    public GitHubRepositoryRulesetBuilder rules(final List<GitHubRepositoryRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitHubRepositoryRulesetBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubRepositoryRulesetBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRepositoryRuleset build() {
        return new GitHubRepositoryRuleset(id, name, target, sourceType, source, enforcement, bypassActors, currentUserCanBypass, nodeId, links, conditions, rules, createdAt, updatedAt);
    }
}
