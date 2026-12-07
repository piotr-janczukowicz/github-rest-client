package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubAutomationTagBuilder {

    private String id;
    private String name;
    private String description;
    private String version;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubAutomationTagBuilder() {}

    public static GitHubAutomationTagBuilder builder() {
        return new GitHubAutomationTagBuilder();
    }

    public static GitHubAutomationTagBuilder builder(final GitHubAutomationTag from) {
        return new GitHubAutomationTagBuilder()
                .id(from.id())
                .name(from.name())
                .description(from.description())
                .version(from.version())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubAutomationTagBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubAutomationTagBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAutomationTagBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubAutomationTagBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubAutomationTagBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubAutomationTagBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubAutomationTag build() {
        return new GitHubAutomationTag(id, name, description, version, createdAt, updatedAt);
    }
}
