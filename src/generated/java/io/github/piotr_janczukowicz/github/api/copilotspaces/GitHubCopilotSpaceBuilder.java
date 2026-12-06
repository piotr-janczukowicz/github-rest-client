package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotSpaceOwner;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCopilotSpaceBuilder {

    private long id;
    private int number;
    private String name;
    private String description;
    private String generalInstructions;
    private GitHubCopilotSpaceBaseRole baseRole;
    private GitHubCopilotSpaceOwner owner;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private String htmlUrl;
    private String apiUrl;
    private List<GitHubCopilotSpaceResourceAttribute> resourcesAttributes;

    private GitHubCopilotSpaceBuilder() {}

    public static GitHubCopilotSpaceBuilder builder() {
        return new GitHubCopilotSpaceBuilder();
    }

    public static GitHubCopilotSpaceBuilder builder(final GitHubCopilotSpace from) {
        return new GitHubCopilotSpaceBuilder()
                .id(from.id())
                .number(from.number())
                .name(from.name())
                .description(from.description())
                .generalInstructions(from.generalInstructions())
                .baseRole(from.baseRole())
                .owner(from.owner())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .htmlUrl(from.htmlUrl())
                .apiUrl(from.apiUrl())
                .resourcesAttributes(from.resourcesAttributes());
    }

    public GitHubCopilotSpaceBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCopilotSpaceBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCopilotSpaceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotSpaceBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCopilotSpaceBuilder generalInstructions(final String generalInstructions) {
        this.generalInstructions = generalInstructions;
        return this;
    }

    public GitHubCopilotSpaceBuilder baseRole(final GitHubCopilotSpaceBaseRole baseRole) {
        this.baseRole = baseRole;
        return this;
    }

    public GitHubCopilotSpaceBuilder owner(final GitHubCopilotSpaceOwner owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCopilotSpaceBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubCopilotSpaceBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCopilotSpaceBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCopilotSpaceBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCopilotSpaceBuilder apiUrl(final String apiUrl) {
        this.apiUrl = apiUrl;
        return this;
    }

    public GitHubCopilotSpaceBuilder resourcesAttributes(final List<GitHubCopilotSpaceResourceAttribute> resourcesAttributes) {
        this.resourcesAttributes = resourcesAttributes;
        return this;
    }

    public GitHubCopilotSpace build() {
        return new GitHubCopilotSpace(id, number, name, description, generalInstructions, baseRole, owner, creator, createdAt, updatedAt, htmlUrl, apiUrl, resourcesAttributes);
    }
}
