package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateRepositoryUsingTemplatePayloadBuilder {

    private String owner;
    private String name;
    private String description;
    private Boolean includeAllBranches;
    private Boolean isPrivate;
    private Map<String, Object> customProperties;

    private GitHubCreateRepositoryUsingTemplatePayloadBuilder() {}

    public static GitHubCreateRepositoryUsingTemplatePayloadBuilder builder() {
        return new GitHubCreateRepositoryUsingTemplatePayloadBuilder();
    }

    public static GitHubCreateRepositoryUsingTemplatePayloadBuilder builder(final GitHubCreateRepositoryUsingTemplatePayload from) {
        return new GitHubCreateRepositoryUsingTemplatePayloadBuilder()
                .owner(from.owner())
                .name(from.name())
                .description(from.description())
                .includeAllBranches(from.includeAllBranches())
                .isPrivate(from.isPrivate())
                .customProperties(from.customProperties());
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder includeAllBranches(final Boolean includeAllBranches) {
        this.includeAllBranches = includeAllBranches;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayloadBuilder customProperties(final Map<String, Object> customProperties) {
        this.customProperties = customProperties;
        return this;
    }

    public GitHubCreateRepositoryUsingTemplatePayload build() {
        return new GitHubCreateRepositoryUsingTemplatePayload(owner, name, description, includeAllBranches, isPrivate, customProperties);
    }
}
