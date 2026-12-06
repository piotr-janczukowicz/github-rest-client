package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrgVariablePayloadBuilder {

    private String name;
    private String value;
    private GitHubOrgVariableVisibility visibility;
    private List<Long> selectedRepositoryIds;

    private GitHubCreateOrgVariablePayloadBuilder() {}

    public static GitHubCreateOrgVariablePayloadBuilder builder() {
        return new GitHubCreateOrgVariablePayloadBuilder();
    }

    public static GitHubCreateOrgVariablePayloadBuilder builder(final GitHubCreateOrgVariablePayload from) {
        return new GitHubCreateOrgVariablePayloadBuilder()
                .name(from.name())
                .value(from.value())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubCreateOrgVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateOrgVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubCreateOrgVariablePayloadBuilder visibility(final GitHubOrgVariableVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateOrgVariablePayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubCreateOrgVariablePayload build() {
        return new GitHubCreateOrgVariablePayload(name, value, visibility, selectedRepositoryIds);
    }
}
